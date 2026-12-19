package com.menhera.widget.widget

import android.app.AlarmManager
import android.app.PendingIntent
import android.appwidget.AppWidgetManager
import android.appwidget.AppWidgetProvider
import android.content.BroadcastReceiver
import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.os.Build
import android.os.Bundle
import android.util.TypedValue
import android.widget.RemoteViews
import com.menhera.widget.R
import com.menhera.widget.data.CustomExpressionStore
import com.menhera.widget.data.Expressions
import com.menhera.widget.data.WidgetPreferencesRepository
import com.menhera.widget.ui.ConfigActivity
import kotlinx.coroutines.runBlocking

/**
 * 抽象基类:复刻原 smali 工程 MenheraBaseWidgetProvider 的全部逻辑。
 *
 * - 走时:布局内 TextClock 系统自走时 + AlarmManager 每分钟 TICK 重绑 RemoteViews
 * - 轮播:CYCLE 闹钟按间隔切换表情;TICK 内含"被 ROM 杀闹钟后自动补播"的兜底
 * - 自适应:根据 AppWidgetOptions 宽高实时缩放时间/日期字号
 * - 精确闹钟:Android 12+ 无权限时降级 setWindow,12 以下 setExactAndAllowWhileIdle
 */
abstract class MenheraBaseWidgetProvider : AppWidgetProvider() {

    /** 小组件布局 id。 */
    abstract fun getLayoutId(): Int

    /** 是否带时间行(Time=true,Plain=false)。 */
    abstract fun showTime(): Boolean

    // ==================== 生命周期 ====================

    override fun onUpdate(context: Context, appWidgetManager: AppWidgetManager, appWidgetIds: IntArray) {
        for (appWidgetId in appWidgetIds) {
            render(context, appWidgetManager, appWidgetId)
        }
        startTickAlarm(context)
    }

    override fun onAppWidgetOptionsChanged(
        context: Context, appWidgetManager: AppWidgetManager, appWidgetId: Int, newOptions: Bundle
    ) {
        super.onAppWidgetOptionsChanged(context, appWidgetManager, appWidgetId, newOptions)
        render(context, appWidgetManager, appWidgetId)
        startTickAlarm(context)
    }

    override fun onEnabled(context: Context) {
        super.onEnabled(context)
        startTickAlarm(context)
        val cycleEnabled = runBlocking { WidgetPreferencesRepository(context).isCycleEnabled() }
        if (cycleEnabled) startCycleAlarm(context)
    }

    override fun onDisabled(context: Context) {
        super.onDisabled(context)
        maybeStopAlarms(context)
    }

    // ==================== 广播分发(复刻 onReceive) ====================

    override fun onReceive(context: Context, intent: Intent) {
        super.onReceive(context, intent)

        val action = intent.action
        val appWidgetManager = AppWidgetManager.getInstance(context)

        when (action) {
            // ---- 点击时间区:12/24 小时制切换 ----
            ACTION_FORMAT -> {
                val repo = WidgetPreferencesRepository(context)
                runBlocking {
                    repo.set24Hour(!repo.is24Hour())
                }
                // 12/24 是全局键,三类小组件都要立即重绘
                forceRefreshAll(context)
                return
            }

            // ---- 每分钟走时 + 轮播兜底 ----
            ACTION_TICK -> {
                val timeIds = appWidgetManager.getAppWidgetIds(
                    ComponentName(context, TimeWidgetProvider::class.java)
                )
                for (id in timeIds) render(context, appWidgetManager, id)
                // 横置(时间+表情)同样需要每分钟走时重绘
                val horizontalProvider = HorizontalWidgetProvider()
                val horizontalIds = appWidgetManager.getAppWidgetIds(
                    ComponentName(context, HorizontalWidgetProvider::class.java)
                )
                for (id in horizontalIds) horizontalProvider.render(context, appWidgetManager, id)

                // 轮播兜底:若 CYCLE 闹钟被激进省电 ROM 杀掉,由 TICK 依时间戳补播
                val repo = WidgetPreferencesRepository(context)
                runBlocking {
                    if (repo.isCycleEnabled()) {
                        val now = System.currentTimeMillis()
                        val intervalMin = repo.getCycleIntervalMin().coerceAtLeast(1)
                        if (now - repo.getLastCycleAt() >= intervalMin * 60_000L) {
                            for (id in timeIds) {
                                advance(context, id)
                                render(context, appWidgetManager, id)
                            }
                            for (id in horizontalIds) {
                                advance(context, id)
                                horizontalProvider.render(context, appWidgetManager, id)
                            }
                            val plainIds = appWidgetManager.getAppWidgetIds(
                                ComponentName(context, PlainWidgetProvider::class.java)
                            )
                            for (id in plainIds) {
                                advance(context, id)
                                PlainWidgetProvider().render(context, appWidgetManager, id)
                            }
                            repo.setLastCycleAt(now)
                        }
                    }
                }
                scheduleNextTick(context)
                return
            }

            // ---- 定时轮播 ----
            ACTION_CYCLE -> {
                val repo = WidgetPreferencesRepository(context)
                val cycleEnabled = runBlocking { repo.isCycleEnabled() }
                if (cycleEnabled) {
                    for (id in appWidgetManager.getAppWidgetIds(
                        ComponentName(context, TimeWidgetProvider::class.java)
                    )) {
                        advance(context, id)
                        render(context, appWidgetManager, id)
                    }
                    // 横置(时间+表情)走独立布局,必须用 HorizontalProvider 渲染
                    val horizontalProvider = HorizontalWidgetProvider()
                    for (id in appWidgetManager.getAppWidgetIds(
                        ComponentName(context, HorizontalWidgetProvider::class.java)
                    )) {
                        advance(context, id)
                        horizontalProvider.render(context, appWidgetManager, id)
                    }
                    // 纯图小组件必须用 PlainProvider 渲染,
                    // 否则会被时间布局覆盖成"带字"样式(原版注释强调过这个修复)
                    val plainProvider = PlainWidgetProvider()
                    for (id in appWidgetManager.getAppWidgetIds(
                        ComponentName(context, PlainWidgetProvider::class.java)
                    )) {
                        advance(context, id)
                        plainProvider.render(context, appWidgetManager, id)
                    }
                    scheduleNextCycle(context)
                } else {
                    stopCycleAlarm(context)
                }
                return
            }

            // ---- 点击表情:切一张 ----
            ACTION_NEXT -> {
                val appWidgetId = intent.getIntExtra(EXTRA_WIDGET_ID, 0)
                if (appWidgetId != 0) {
                    advance(context, appWidgetId)
                    render(context, appWidgetManager, appWidgetId)
                }
                // 与原版一致:NEXT 之后仍落到兜底全量刷新(重启 TICK 链)
            }
        }

        // 兜底:其余任意广播(含 BOOT_COMPLETED 等)都全量刷新一次
        refreshAll(context, appWidgetManager)
    }

    // ==================== 表情切换 ====================

    /** 表情总数 = 内置 31 张 + 用户自定义张数。 */
    protected fun expressionCount(context: Context): Int {
        val customCount = runBlocking {
            CustomExpressionStore(context).list().size
        }
        return Expressions.ALL.size + customCount
    }

    /** 顺序+1 取模;随机模式下保证与当前不同(复刻 advance)。 */
    private fun advance(context: Context, appWidgetId: Int) {
        val repo = WidgetPreferencesRepository(context)
        val count = expressionCount(context)
        runBlocking {
            val current = repo.getIndex(appWidgetId, count)
            val next = if (repo.isRandom() && count > 1) {
                var candidate: Int
                do {
                    candidate = (Math.random() * count).toInt()
                } while (candidate == current)
                candidate
            } else {
                (current + 1) % count
            }
            repo.setIndex(appWidgetId, next)
        }
    }

    // ==================== 渲染(复刻 render) ====================

    /**
     * 设置 TextView 字号(sp),兼容 API 21+:
     * RemoteViews.setTextViewTextSize 为 API 26+;低版本经 setFloat 反射
     * 调用 TextView.setTextSize(float)(单位即 sp),与原版 smali 行为一致。
     */
    private fun applyTextSize(views: RemoteViews, viewId: Int, sizeSp: Int) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            views.setTextViewTextSize(viewId, TypedValue.COMPLEX_UNIT_SP, sizeSp.toFloat())
        } else {
            views.setFloat(viewId, "setTextSize", sizeSp.toFloat())
        }
    }

    protected fun render(context: Context, appWidgetManager: AppWidgetManager, appWidgetId: Int) {
        val repo = WidgetPreferencesRepository(context)
        val views = RemoteViews(context.packageName, getLayoutId())

        // 1. 表情图:index < 内置数用资源 id,>= 则为用户自定义(Bitmap)
        val builtInCount = Expressions.ALL.size
        val index = runBlocking { repo.getIndex(appWidgetId, expressionCount(context)) }
        if (index < builtInCount) {
            views.setImageViewResource(R.id.iv_character, Expressions.ALL[index])
        } else {
            val customNames = runBlocking { CustomExpressionStore(context).list() }
            val customIndex = index - builtInCount
            val bitmap = customNames.getOrNull(customIndex)?.let { name ->
                runBlocking { CustomExpressionStore(context).loadBitmap(name) }
            }
            if (bitmap != null) {
                views.setImageViewBitmap(R.id.iv_character, bitmap)
            } else {
                // 自定义图缺失(被删除/损坏)兜底回第一张内置,绝不留空
                views.setImageViewResource(R.id.iv_character, Expressions.ALL[0])
            }
        }

        if (showTime()) {
            val showTimeRow = runBlocking { repo.getShowTime(appWidgetId, true) }
            if (showTimeRow) {
                val is24 = runBlocking { repo.is24Hour() }
                val timePattern = if (is24) "HH:mm" else "h:mm"

                // 防闪烁:先手动填一次当前时间,再交由 TextClock 自走时
                val initial = java.text.SimpleDateFormat(timePattern, java.util.Locale.getDefault())
                    .format(java.util.Date())
                views.setTextViewText(R.id.tv_time, initial)
                views.setViewVisibility(R.id.box_time, android.view.View.VISIBLE)
                views.setCharSequence(R.id.tv_time, "setFormat12Hour", timePattern)
                views.setCharSequence(R.id.tv_time, "setFormat24Hour", timePattern)
                views.setCharSequence(R.id.tv_date, "setFormat12Hour", "yy 年 MM 月 dd 日")
                views.setCharSequence(R.id.tv_date, "setFormat24Hour", "yy 年 MM 月 dd 日")

                // 2. 字号自适应:取 min/max 宽高取大者,时间 = min(w*24%, h*30%) 限 [15,64]
                val options = appWidgetManager.getAppWidgetOptions(appWidgetId)
                var w = if (options != null) options.getInt(OPTION_MIN_WIDTH, 110) else 110
                var h = if (options != null) options.getInt(OPTION_MIN_HEIGHT, 110) else 110
                if (options != null) {
                    val maxW = options.getInt(OPTION_MAX_WIDTH, w)
                    if (maxW > w) w = maxW
                    val maxH = options.getInt(OPTION_MAX_HEIGHT, h)
                    if (maxH > h) h = maxH
                }

                var timeSize = w * 24 / 100
                val byHeight = h * 30 / 100
                if (byHeight < timeSize) timeSize = byHeight
                timeSize = timeSize.coerceIn(15, 64)
                applyTextSize(views, R.id.tv_time, timeSize)

                // 日期行:跟随时间字号(34%),但不超过宽度限制(7%),限 [8,18]
                var dateSize = timeSize * 34 / 100
                val byWidth = w * 7 / 100
                if (byWidth < dateSize) dateSize = byWidth
                dateSize = dateSize.coerceIn(8, 18)
                applyTextSize(views, R.id.tv_date, dateSize)

                // 3. 点击时间区切换 12/24
                val formatPi = PendingIntent.getBroadcast(
                    context, REQ_FORMAT,
                    Intent(context, TimeWidgetProvider::class.java).setAction(ACTION_FORMAT),
                    pendingIntentFlags()
                )
                views.setOnClickPendingIntent(R.id.box_time, formatPi)
                views.setOnClickPendingIntent(R.id.tv_time, formatPi)
                views.setOnClickPendingIntent(R.id.tv_date, formatPi)

                // 4. 文字颜色:白(#FFF)/黑(#000),均带阴影
                val color = runBlocking { repo.getTimeColor(appWidgetId) }
                views.setTextColor(
                    R.id.tv_time,
                    if (color == WidgetPreferencesRepository.COLOR_BLACK) 0xFF000000.toInt() else 0xFFFFFFFF.toInt()
                )
            } else {
                views.setViewVisibility(R.id.box_time, android.view.View.GONE)
            }
        }

        // 4.5 配置页全局项:小组件背景色(保存后经广播刷新生效)
        val bgColor = runBlocking { repo.getBackgroundColor() }
        views.setInt(R.id.widget_root, "setBackgroundColor", bgColor)

        // 5. 齿轮按钮:默认隐藏,配置页可开启
        val editOn = runBlocking { repo.isEditButtonEnabled() }
        views.setViewVisibility(R.id.btn_edit, if (editOn) android.view.View.VISIBLE else android.view.View.GONE)
        views.setOnClickPendingIntent(R.id.btn_edit, getEditPi(context, appWidgetId))

        // 6. 点击表情 -> NEXT
        val nextPi = PendingIntent.getBroadcast(
            context, appWidgetId,
            Intent(context, this::class.java)
                .setAction(ACTION_NEXT)
                .putExtra(EXTRA_WIDGET_ID, appWidgetId),
            pendingIntentFlags()
        )
        views.setOnClickPendingIntent(R.id.iv_character, nextPi)

        appWidgetManager.updateAppWidget(appWidgetId, views)
    }

    /** 全量刷新本 Provider 的全部实例,存在实例则确保 TICK 链活着。 */
    private fun refreshAll(context: Context, appWidgetManager: AppWidgetManager) {
        val ids = appWidgetManager.getAppWidgetIds(ComponentName(context, this::class.java))
        for (id in ids) render(context, appWidgetManager, id)
        if (ids.isNotEmpty()) startTickAlarm(context)
    }

    // ==================== PendingIntent 工厂(复刻 getEditPi 等) ====================

    /** 齿轮 -> 打开配置页(带 appWidgetId)。 */
    private fun getEditPi(context: Context, appWidgetId: Int): PendingIntent {
        val intent = Intent(context, ConfigActivity::class.java)
            .setAction(ConfigActivity.ACTION_EDIT_CONFIG)
            .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            .putExtra(EXTRA_WIDGET_ID, appWidgetId)
        return PendingIntent.getActivity(context, appWidgetId, intent, pendingIntentFlags())
    }

    private fun tickPi(context: Context): PendingIntent = PendingIntent.getBroadcast(
        context, REQ_TICK,
        Intent(context, TimeWidgetProvider::class.java).setAction(ACTION_TICK),
        pendingIntentFlags()
    )

    private fun cyclePi(context: Context): PendingIntent = PendingIntent.getBroadcast(
        context, REQ_CYCLE,
        Intent(context, TimeWidgetProvider::class.java).setAction(ACTION_CYCLE),
        pendingIntentFlags()
    )

    // ==================== 闹钟管理(复刻 scheduleExact 等) ====================

    /** Android 12+ 无精确闹钟权限时降级为 2 秒窗口,其余按 SDK 分层。 */
    private fun scheduleExact(alarmManager: AlarmManager, triggerAtMillis: Long, pi: PendingIntent) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S &&
            !alarmManager.canScheduleExactAlarms()
        ) {
            alarmManager.setWindow(AlarmManager.RTC, triggerAtMillis, 2_000L, pi)
        } else if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
            alarmManager.setExactAndAllowWhileIdle(AlarmManager.RTC, triggerAtMillis, pi)
        } else {
            alarmManager.setExact(AlarmManager.RTC, triggerAtMillis, pi)
        }
    }

    private fun nextMinuteBoundary(): Long =
        (System.currentTimeMillis() / 60_000L + 1) * 60_000L

    private fun scheduleNextTick(context: Context) {
        val am = context.getSystemService(Context.ALARM_SERVICE) as AlarmManager
        scheduleExact(am, nextMinuteBoundary(), tickPi(context))
    }

    private fun scheduleNextCycle(context: Context) {
        val repo = WidgetPreferencesRepository(context)
        val now = System.currentTimeMillis()
        runBlocking {
            // 记录时间戳:TICK 兜底据此恢复轮播(若本闹钟被系统杀死)
            repo.setLastCycleAt(now)
        }
        val intervalMin = runBlocking { repo.getCycleIntervalMin() }.coerceAtLeast(1)
        val am = context.getSystemService(Context.ALARM_SERVICE) as AlarmManager
        scheduleExact(am, now + intervalMin * 60_000L, cyclePi(context))
    }

    fun startTickAlarm(context: Context) = scheduleNextTick(context)

    fun startCycleAlarm(context: Context) = scheduleNextCycle(context)

    fun stopTickAlarm(context: Context) {
        val am = context.getSystemService(Context.ALARM_SERVICE) as AlarmManager
        val pi = tickPi(context)
        am.cancel(pi)
        pi.cancel()
    }

    fun stopCycleAlarm(context: Context) {
        val am = context.getSystemService(Context.ALARM_SERVICE) as AlarmManager
        val pi = cyclePi(context)
        am.cancel(pi)
        pi.cancel()
    }

    /** 三类小组件都无实例时,取消全部闹钟(复刻 maybeStopAlarms)。 */
    fun maybeStopAlarms(context: Context) {
        val awm = AppWidgetManager.getInstance(context)
        val timeCount = awm.getAppWidgetIds(
            ComponentName(context, TimeWidgetProvider::class.java)
        ).size
        val plainCount = awm.getAppWidgetIds(
            ComponentName(context, PlainWidgetProvider::class.java)
        ).size
        val horizontalCount = awm.getAppWidgetIds(
            ComponentName(context, HorizontalWidgetProvider::class.java)
        ).size
        if (timeCount == 0 && plainCount == 0 && horizontalCount == 0) {
            stopTickAlarm(context)
            stopCycleAlarm(context)
        }
    }

    /** 配置页保存后调用:三类小组件全部立即重绘(复刻 forceRefreshAll)。 */
    fun forceRefreshAll(context: Context) {
        val awm = AppWidgetManager.getInstance(context)
        val timeProvider = TimeWidgetProvider()
        for (id in awm.getAppWidgetIds(ComponentName(context, TimeWidgetProvider::class.java))) {
            timeProvider.render(context, awm, id)
        }
        val horizontalProvider = HorizontalWidgetProvider()
        for (id in awm.getAppWidgetIds(ComponentName(context, HorizontalWidgetProvider::class.java))) {
            horizontalProvider.render(context, awm, id)
        }
        val plainProvider = PlainWidgetProvider()
        for (id in awm.getAppWidgetIds(ComponentName(context, PlainWidgetProvider::class.java))) {
            plainProvider.render(context, awm, id)
        }
    }

    companion object {
        const val ACTION_NEXT = "com.menhera.widget.NEXT"
        const val ACTION_TICK = "com.menhera.widget.TICK"
        const val ACTION_CYCLE = "com.menhera.widget.CYCLE"
        const val ACTION_FORMAT = "com.menhera.widget.FORMAT"
        const val EXTRA_WIDGET_ID = "appWidgetId"

        // requestCode 分配,与原版一致
        private const val REQ_TICK = 0
        private const val REQ_CYCLE = 1
        private const val REQ_FORMAT = 2

        private const val OPTION_MIN_WIDTH = "appWidgetMinWidth"
        private const val OPTION_MIN_HEIGHT = "appWidgetMinHeight"
        private const val OPTION_MAX_WIDTH = "appWidgetMaxWidth"
        private const val OPTION_MAX_HEIGHT = "appWidgetMaxHeight"

        /** API 23+ 必须带 FLAG_IMMUTABLE(Android 12 缺失即崩),以下版本仅 UPDATE_CURRENT。 */
        fun pendingIntentFlags(): Int =
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
            } else {
                PendingIntent.FLAG_UPDATE_CURRENT
            }
    }
}
