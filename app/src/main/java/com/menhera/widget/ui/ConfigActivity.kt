package com.menhera.widget.ui

import android.app.Activity
import android.appwidget.AppWidgetManager
import android.content.ComponentName
import android.content.Intent
import android.content.res.Configuration
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.Orientation
import androidx.compose.foundation.gestures.draggable
import androidx.compose.foundation.gestures.rememberDraggableState
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.itemsIndexed
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.windowsizeclass.ExperimentalMaterial3WindowSizeClassApi
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import androidx.compose.material3.windowsizeclass.calculateWindowSizeClass
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.view.WindowCompat
import com.menhera.widget.data.CustomExpressionStore
import com.menhera.widget.data.Expressions
import com.menhera.widget.data.WidgetPreferencesRepository
import com.menhera.widget.widget.HorizontalWidgetProvider
import com.menhera.widget.widget.PlainWidgetProvider
import com.menhera.widget.widget.TimeWidgetProvider
import com.menhera.widget.ui.theme.rememberMiSansTypography
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlin.math.roundToInt

// ==================== 液态玻璃风格常量(胡桃粉) ====================
// 需求:背景不用纯白,用带透明度的白色 Color(0xCCFFFFFF) + 圆角;
// 极简毛玻璃 = 粉白半透明渐变 + 高光描边 + 粉色投影(不依赖 RenderEffect,API 21+ 全兼容)。
private val ScrimColor = Color(0xB30A0509)
private val GlassHighlight = Color(0x99FFFFFF)

/** 主色:与原版一致的胡桃粉 */
private val MenheraPink = Color(0xFFFF6FA5)
private val MenheraPinkDeep = Color(0xFFE0548A)
private val MenheraPinkText = Color(0xFFB07E92)

/** 液态玻璃:粉白渐变(不是纯白),叠在桌面遮罩上呈现柔和粉调 */
private val GlassBrush = Brush.verticalGradient(
    listOf(
        Color(0xF7FFF3F8),
        Color(0xF2FFEAF3),
        Color(0xEBFFE1EC)
    )
)
private val GlassSheetShape = RoundedCornerShape(topStart = 28.dp, topEnd = 28.dp)
private val GlassSideShape = RoundedCornerShape(topEnd = 28.dp, bottomEnd = 28.dp)

/** 小组件背景色板:ARGB 存入 DataStore(background_color),0x00000000 = 透明。 */
private data class BgSwatch(val label: String, val argb: Int) {
    val color: Color get() = Color(argb)
}

private val BG_SWATCHES = listOf(
    BgSwatch("透明", 0x00000000),
    BgSwatch("玻璃白", 0xB3FFFFFF.toInt()),
    BgSwatch("暗夜", 0xB3000000.toInt()),
    BgSwatch("樱粉", 0xE6FFC7DC.toInt()),
    BgSwatch("天蓝", 0xE6BBDEFB.toInt()),
    BgSwatch("奶黄", 0xE6FFF3B0.toInt()),
    BgSwatch("薄荷", 0xE6C8E6C9.toInt()),
    BgSwatch("淡紫", 0xE6E1BEE7.toInt())
)

/** 极简玻璃面板:粉色投影 + 粉白渐变 + 圆角裁剪 + 高光描边。 */
private fun Modifier.glassPanel(shape: RoundedCornerShape): Modifier =
    this.shadow(
        elevation = 22.dp,
        shape = shape,
        clip = false,
        ambientColor = MenheraPink,
        spotColor = MenheraPink
    )
        .clip(shape)
        .background(GlassBrush, shape)
        .border(1.dp, GlassHighlight, shape)
        .border(1.dp, Color(0x33FF6FA5), shape)

/**
 * 小组件配置抽屉(Jetpack Compose + WindowSizeClass 响应式)。
 *
 * 两种进入方式:
 *  1. 首次添加:系统按 appwidget_info 的 android:configure 拉起
 *     [TimeConfigActivity]/[PlainConfigActivity],保存后小组件才真正落到桌面;
 *  2. 再次编辑:点小组件齿轮,或从桌面图标进入(自动取第一个已放置实例)。
 *
 * 视觉与兼容性关键:
 *  - 配置页使用半透明窗口主题,抽屉浮在桌面之上(能透出壁纸),且 Activity
 *    转场动画全部置空,看起来只有抽屉升起,不是页面跳转;
 *  - 抽屉**全部在当前 Activity 窗口内自绘**(遮罩 + 玻璃面板),不使用
 *    ModalBottomSheet(Dialog 子窗口)。旧版在澎湃OS 3 上因"透明 Activity +
 *    Dialog 层级"导致整屏透明、看不到抽屉,现方案不存在跨窗口层级问题;
 *  - Compact(手机竖屏):底部抽屉(支持下滑关闭);
 *  - Medium/Expanded(平板/横屏):左侧固定侧边栏(320dp / 400dp);
 *  - 点击遮罩、右上角关闭、返回键均可退出(首配时=取消添加)。
 */
open class ConfigActivity : ComponentActivity() {

    companion object {
        const val ACTION_EDIT_CONFIG = "com.menhera.widget.EDIT_CONFIG"
    }

    /**
     * 子类可强制指定当前配置的是"时间版"还是"纯图版"。
     * 首次添加小组件时系统会拉起 [TimeConfigActivity]/[PlainConfigActivity],
     * 此刻实例可能尚未绑定、查不到 provider,靠子类兜底;返回 null 表示按已绑定信息推断。
     */
    protected open fun forcedIsTime(): Boolean? = null

    @OptIn(ExperimentalMaterial3WindowSizeClassApi::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // 全屏沉浸:遮罩需覆盖状态栏/导航栏,抽屉才像"浮在桌面上"
        WindowCompat.setDecorFitsSystemWindows(window, false)

        // 首次添加:系统走 android:configure 流程,action 为 APPWIDGET_CONFIGURE 并携带 id
        val isFirstConfigure = intent?.action == AppWidgetManager.ACTION_APPWIDGET_CONFIGURE
        val requestedId = intent?.getIntExtra(AppWidgetManager.EXTRA_APPWIDGET_ID, 0) ?: 0
        val appWidgetId = when {
            requestedId != 0 -> requestedId
            isFirstConfigure -> 0            // 首配必须用系统给的 id,绝不顶替成别的实例
            else -> firstPlacedWidgetId()    // 桌面图标进入:自动编辑第一个已放置实例
        }

        // 首配却拿不到 id,说明系统流程异常,直接取消,避免小组件被挂起
        if (isFirstConfigure && appWidgetId == 0) {
            setResult(RESULT_CANCELED)
            finish()
            return
        }

        val isTime = forcedIsTime() ?: if (appWidgetId == 0) {
            true
        } else {
            try {
                // 只有纯图版(Plain)不带时间;其余(Time/Horizontal)都带时间
                !(AppWidgetManager.getInstance(this)
                    .getAppWidgetInfo(appWidgetId)
                    ?.provider?.className?.contains("Plain") ?: false)
            } catch (e: Exception) {
                true
            }
        }

        setContent {
            MaterialTheme(typography = rememberMiSansTypography()) {
                val widthClass = calculateWindowSizeClass(this@ConfigActivity).widthSizeClass
                if (appWidgetId == 0) {
                    GuideScreen()
                } else {
                    ConfigRoot(
                        widthClass = widthClass,
                        repository = WidgetPreferencesRepository(applicationContext),
                        appWidgetId = appWidgetId,
                        isTime = isTime,
                        // 取消:首配必须回 CANCELED,系统才不会把小组件添到桌面
                        onDismiss = {
                            if (isFirstConfigure) setResult(RESULT_CANCELED)
                            finish()
                        },
                        // 保存:result 已在保存逻辑里设为 RESULT_OK + appWidgetId
                        onSaved = { finish() }
                    )
                }
            }
        }
    }

    /** 查询已放置的小组件实例,返回第一个 id;没有则 0。 */
    private fun firstPlacedWidgetId(): Int {
        return try {
            val mgr = AppWidgetManager.getInstance(this)
            val ids = mgr.getAppWidgetIds(ComponentName(this, TimeWidgetProvider::class.java)) +
                mgr.getAppWidgetIds(ComponentName(this, HorizontalWidgetProvider::class.java)) +
                mgr.getAppWidgetIds(ComponentName(this, PlainWidgetProvider::class.java))
            ids.firstOrNull() ?: 0
        } catch (e: Exception) {
            0
        }
    }
}

/** 未从小组件齿轮进入且桌面没有实例时的引导页(玻璃卡片)。 */
@Composable
private fun GuideScreen() {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Brush.verticalGradient(listOf(Color(0xFFFDF7FB), Color(0xFFF1EEF7))))
            .padding(32.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .glassPanel(RoundedCornerShape(28.dp))
                .padding(28.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "桌上胡桃",
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF3A3A4A)
            )
            Spacer(Modifier.height(16.dp))
            Text(
                text = "在桌面长按空白处 → 添加小组件 → 选择「胡桃时间版」「横置小胡桃」或「胡桃纯表情」;放置后点击小组件上的齿轮图标进入配置。",
                fontSize = 15.sp,
                lineHeight = 22.sp,
                color = Color(0xFF555555)
            )
        }
    }
}

/** 响应式分发:Compact -> 底部抽屉;Medium/Expanded -> 左侧固定侧边栏。 */
@Composable
private fun ConfigRoot(
    widthClass: WindowWidthSizeClass,
    repository: WidgetPreferencesRepository,
    appWidgetId: Int,
    isTime: Boolean,
    onDismiss: () -> Unit,
    onSaved: () -> Unit
) {
    val scope = rememberCoroutineScope()

    // 入场动画开关;关闭时先播退出动画,动画结束再回调(首配取消会回 CANCELED)
    var visible by remember { mutableStateOf(false) }
    LaunchedEffect(Unit) { visible = true }

    val close: () -> Unit = {
        if (visible) {
            visible = false
            scope.launch {
                delay(240)
                onDismiss()
            }
        }
    }

    // 保存成功:同样先收抽屉再 finish(result 已由保存逻辑写好)
    val finishAfterSave: () -> Unit = {
        if (visible) {
            visible = false
            scope.launch {
                delay(240)
                onSaved()
            }
        }
    }

    // 系统返回键 = 取消(首配不会把小组件加到桌面)
    BackHandler(enabled = visible) { close() }

    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        // 平板侧边栏形态:仅「横屏 且 宽度≥600dp」时启用;
        // 竖屏(手机/平板竖屏)一律走底部抽屉,与原先手机行为一致。
        val configuration = LocalConfiguration.current
        val isLandscape = configuration.orientation == Configuration.ORIENTATION_LANDSCAPE
        val useSideBar = isLandscape && maxWidth >= 600.dp
        val density = LocalDensity.current

        // ---- 遮罩:点击关闭 ----
        AnimatedVisibility(
            visible = visible,
            enter = fadeIn(tween(220)),
            exit = fadeOut(tween(180))
        ) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(ScrimColor)
                    .clickable(
                        interactionSource = remember { MutableInteractionSource() },
                        indication = null
                    ) { close() }
            )
        }

        if (useSideBar) {
            // ==================== 平板/横屏:左侧固定侧边栏 ====================
            val panelWidth = if (widthClass == WindowWidthSizeClass.Expanded) 400.dp else 320.dp
            AnimatedVisibility(
                visible = visible,
                modifier = Modifier.align(Alignment.CenterStart),
                enter = slideInHorizontally(tween(280)) { -it },
                exit = slideOutHorizontally(tween(220)) { -it }
            ) {
                Column(
                    modifier = Modifier
                        .width(panelWidth)
                        .fillMaxHeight()
                        .glassPanel(GlassSideShape)
                        .statusBarsPadding()
                        .navigationBarsPadding()
                ) {
                    ConfigBody(
                        repository = repository,
                        appWidgetId = appWidgetId,
                        isTime = isTime,
                        compact = false,
                        handleModifier = Modifier,
                        onClose = close,
                        onSaved = finishAfterSave
                    )
                }
            }
        } else {
            // ==================== 手机:底部抽屉(拖把手自由调节高度) ====================
            // 高度比例 0.42~0.94,初始 0.72;拖动把手实时改变,松手保持当前高度。
            // 不再用"下拉超过阈值就关闭"——关闭只走遮罩/取消/✕/返回键。
            var heightFraction by remember { mutableFloatStateOf(0.72f) }
            val screenHeightPx = with(density) { maxHeight.toPx() }.coerceAtLeast(1f)

            AnimatedVisibility(
                visible = visible,
                modifier = Modifier.align(Alignment.BottomCenter),
                enter = slideInVertically(tween(300)) { it },
                exit = slideOutVertically(tween(240)) { it }
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .fillMaxHeight(heightFraction)
                        .imePadding()
                        .glassPanel(GlassSheetShape)
                        .navigationBarsPadding()
                ) {
                    ConfigBody(
                        repository = repository,
                        appWidgetId = appWidgetId,
                        isTime = isTime,
                        compact = true,
                        handleModifier = Modifier.draggable(
                            orientation = Orientation.Vertical,
                            state = rememberDraggableState { delta ->
                                // 向下拖(delta>0)变矮,向上拖变高
                                heightFraction = (heightFraction - delta / screenHeightPx)
                                    .coerceIn(0.42f, 0.94f)
                            }
                        ),
                        onClose = close,
                        onSaved = finishAfterSave
                    )
                }
            }
        }
    }
}

/**
 * 配置内容主体(两种形态共用):
 * 把手 -> 标题/关闭 -> 自定义文案 -> 表情网格(3 列) -> 背景色板 -> 更多设置 -> 保存。
 */
@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun ConfigBody(
    repository: WidgetPreferencesRepository,
    appWidgetId: Int,
    isTime: Boolean,
    compact: Boolean,
    handleModifier: Modifier,
    onClose: () -> Unit,
    onSaved: () -> Unit
) {
    val context = LocalContext.current
    val activity = context as? Activity
    val scope = rememberCoroutineScope()

    // ---- 自定义表情:文件名 + 位图(异步加载,与 names 一一对应保证 index 对齐) ----
    var customNames by remember { mutableStateOf<List<String>>(emptyList()) }
    var customBitmaps by remember { mutableStateOf<List<android.graphics.Bitmap?>>(emptyList()) }
    LaunchedEffect(Unit) {
        val store = CustomExpressionStore(context)
        val names = store.list()
        customNames = names
        // 不用 mapNotNull:加载失败也保留 null 占位,否则 index 与 Provider 错位
        customBitmaps = names.map { store.loadBitmap(it) }
    }

    // ---- 全局配置键 ----
    var selectedEmoji by remember { mutableIntStateOf(0) }
    var selectedBg by remember { mutableIntStateOf(0) }

    // ---- 复刻原版的设置项 ----
    var showTimeRow by remember { mutableStateOf(true) }
    var timeBlack by remember { mutableStateOf(false) }
    var randomClick by remember { mutableStateOf(false) }
    var cycleOn by remember { mutableStateOf(false) }
    var intervalText by remember { mutableStateOf("30") }
    var hour24 by remember { mutableStateOf(true) }
    var editButtonOn by remember { mutableStateOf(false) }

    // 选中表情 clamp:自定义列表加载完成后再校正上界,避免指向已删除的自定义项
    LaunchedEffect(customBitmaps.size) {
        val saved = repository.getSelectedEmojiId()
        val max = Expressions.ALL.size + customBitmaps.size - 1
        selectedEmoji = saved.coerceIn(0, max.coerceAtLeast(0))
    }

    // DataStore 异步读取初值(不阻塞主线程)
    LaunchedEffect(appWidgetId) {
        selectedBg = repository.getBackgroundColor()
        showTimeRow = repository.getShowTime(appWidgetId, true)
        timeBlack = repository.getTimeColor(appWidgetId) == WidgetPreferencesRepository.COLOR_BLACK
        randomClick = repository.isRandom()
        cycleOn = repository.isCycleEnabled()
        intervalText = repository.getCycleIntervalMin().toString()
        hour24 = repository.is24Hour()
        editButtonOn = repository.isEditButtonEnabled()
    }

    Column(modifier = Modifier.fillMaxSize()) {
        // ---- 顶部:拖拽把手(仅手机抽屉,上下拖动改变窗口高度) ----
        if (compact) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(34.dp)
                    .then(handleModifier),
                contentAlignment = Alignment.Center
            ) {
                Box(
                    modifier = Modifier
                        .width(48.dp)
                        .height(4.dp)
                        .clip(CircleShape)
                        .background(MenheraPink.copy(alpha = 0.85f))
                )
            }
        } else {
            Spacer(Modifier.height(12.dp))
        }

        // ---- 标题(粉色圆点);关闭统一走遮罩 / 返回键 / 底部取消,不再重复放 X ----
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 20.dp, end = 10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(9.dp)
                    .clip(CircleShape)
                    .background(MenheraPink)
            )
            Spacer(Modifier.width(10.dp))
            Text(
                text = "配置胡桃小组件",
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF3A3A4A)
            )
        }

        // ---- 操作提示 ----
        if (compact) {
            Text(
                text = "按住顶部横条可上下调节窗口大小",
                fontSize = 12.sp,
                color = MenheraPinkText,
                modifier = Modifier.padding(start = 39.dp, top = 2.dp)
            )
        }

        // ---- 可滚动表单区 ----
        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp)
        ) {
            // ==================== 功能分区:每块功能一个独立的彩色圆角区块 ====================

            // ① 表情选择(白色区块)
            SectionCard(
                title = "选择表情",
                accent = MenheraPink,
                container = Color.White
            ) {
                LazyVerticalGrid(
                    columns = GridCells.Fixed(3),
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(max = 288.dp),
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    // 内置 31 张(index 0..30)
                    itemsIndexed(Expressions.ALL) { index, resId ->
                        EmojiTile(
                            selected = index == selectedEmoji,
                            label = "表情 ${index + 1}",
                            onClick = { selectedEmoji = index }
                        ) {
                            Image(
                                painter = painterResource(resId),
                                contentDescription = "表情 ${index + 1}",
                                contentScale = ContentScale.Fit,
                                modifier = Modifier.fillMaxSize()
                            )
                        }
                    }
                    // 用户自定义(index 31..,与 Provider/轮播编码一致)
                    itemsIndexed(customBitmaps) { i, bitmap ->
                        val index = Expressions.ALL.size + i
                        EmojiTile(
                            selected = index == selectedEmoji,
                            label = "自定义表情 ${i + 1}",
                            onClick = { selectedEmoji = index }
                        ) {
                            if (bitmap != null) {
                                Image(
                                    bitmap = bitmap.asImageBitmap(),
                                    contentDescription = "自定义表情 ${i + 1}",
                                    contentScale = ContentScale.Crop,
                                    modifier = Modifier.fillMaxSize()
                                )
                            } else {
                                Box(
                                    modifier = Modifier.fillMaxSize().background(Color(0xFFEEEEEE)),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text("?", color = Color(0xFF999999), fontSize = 20.sp)
                                }
                            }
                        }
                    }
                }
                if (customBitmaps.isNotEmpty()) {
                    Text(
                        text = "自定义表情在列表末尾,可在 App「配置 → 自定义表情」中上传/删除",
                        fontSize = 11.sp,
                        color = MenheraPinkText,
                        modifier = Modifier.padding(top = 8.dp)
                    )
                }
            }

            // ② 小组件背景(粉色区块)
            SectionCard(
                title = "小组件背景",
                accent = MenheraPinkDeep,
                container = Color(0xFFFFE9F2)
            ) {
                FlowRow(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    BG_SWATCHES.forEach { swatch ->
                        val isSelected = selectedBg == swatch.argb
                        Box(
                            modifier = Modifier
                                .size(30.dp)
                                .clip(CircleShape)
                                .background(
                                    // 透明色块给一层浅灰底,保证可辨识
                                    if (swatch.argb == 0) Color(0x22000000) else swatch.color,
                                    CircleShape
                                )
                                .border(
                                    width = if (isSelected) 2.dp else 1.dp,
                                    color = if (isSelected) MenheraPinkDeep else Color(0x33000000),
                                    shape = CircleShape
                                )
                                .clickable { selectedBg = swatch.argb }
                        )
                    }
                }
            }

            // ③ 时间与文字(蓝色区块,纯图小组件无此项)
            if (isTime) {
                SectionCard(
                    title = "时间与文字",
                    accent = Color(0xFF5B9BFF),
                    container = Color(0xFFEAF2FF)
                ) {
                    SettingRow(
                        title = "显示时间",
                        checked = showTimeRow,
                        onChecked = { showTimeRow = it }
                    )
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(text = "文字颜色", style = MaterialTheme.typography.titleMedium)
                        Spacer(Modifier.width(16.dp))
                        FilterChip(
                            selected = !timeBlack,
                            onClick = { timeBlack = false },
                            label = { Text("白字") }
                        )
                        Spacer(Modifier.width(8.dp))
                        FilterChip(
                            selected = timeBlack,
                            onClick = { timeBlack = true },
                            label = { Text("黑字") }
                        )
                    }
                }
            }

            // ④ 表情切换(绿色区块)
            SectionCard(
                title = "表情切换",
                accent = Color(0xFF34B369),
                container = Color(0xFFE9F7EF)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(text = "点击行为", style = MaterialTheme.typography.titleMedium)
                    Spacer(Modifier.width(16.dp))
                    FilterChip(
                        selected = !randomClick,
                        onClick = { randomClick = false },
                        label = { Text("顺序切换") }
                    )
                    Spacer(Modifier.width(8.dp))
                    FilterChip(
                        selected = randomClick,
                        onClick = { randomClick = true },
                        label = { Text("随机切换") }
                    )
                }
                Spacer(Modifier.height(12.dp))
                SettingRow(
                    title = "自动轮播表情",
                    checked = cycleOn,
                    onChecked = { cycleOn = it }
                )
                if (cycleOn) {
                    OutlinedTextField(
                        value = intervalText,
                        onValueChange = { input -> intervalText = input.filter { it.isDigit() } },
                        label = { Text("轮播间隔(分钟,1~1440)") },
                        singleLine = true,
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }

            // ⑤ 通用(橙色区块)
            SectionCard(
                title = "通用",
                accent = Color(0xFFFFA726),
                container = Color(0xFFFFF3E2)
            ) {
                // 时间格式:与「点击行为」同款 FilterChip 双按钮(true→24小时,false→12小时)
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(text = "时间格式", style = MaterialTheme.typography.titleMedium)
                    Spacer(Modifier.width(16.dp))
                    FilterChip(
                        selected = hour24,
                        onClick = { hour24 = true },
                        label = { Text("24小时") }
                    )
                    Spacer(Modifier.width(8.dp))
                    FilterChip(
                        selected = !hour24,
                        onClick = { hour24 = false },
                        label = { Text("12小时") }
                    )
                }
                Spacer(Modifier.height(12.dp))
                SettingRow(
                    title = "显示编辑按钮",
                    checked = editButtonOn,
                    onChecked = { editButtonOn = it }
                )
            }

            Spacer(Modifier.height(12.dp))
        }

        // ---- 底部固定按钮:取消 + 保存 ----
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp, vertical = 14.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            OutlinedButton(
                onClick = onClose,
                modifier = Modifier
                    .weight(1f)
                    .height(52.dp),
                shape = RoundedCornerShape(16.dp),
                border = BorderStroke(1.dp, Color(0x66FF6FA5)),
                colors = ButtonDefaults.outlinedButtonColors(
                    containerColor = Color(0xB3FFFFFF),
                    contentColor = MenheraPinkDeep
                )
            ) {
                Text("取消", fontSize = 16.sp, fontWeight = FontWeight.Bold)
            }

            Button(
                onClick = {
                    val ctx = activity ?: return@Button
                    scope.launch {
                        // 间隔校验,与原版 save 一致:解析失败/非法回退 30,超上限截断
                        val parsed = intervalText.trim().toIntOrNull()
                        val interval = when {
                            parsed == null -> WidgetPreferencesRepository.DEFAULT_CYCLE_MIN
                            parsed <= 0 -> WidgetPreferencesRepository.DEFAULT_CYCLE_MIN
                            parsed > WidgetPreferencesRepository.MAX_CYCLE_MIN ->
                                WidgetPreferencesRepository.MAX_CYCLE_MIN
                            else -> parsed
                        }

                        // 1. 全局配置:selected_emoji_id / background_color
                        repository.setSelectedEmojiId(selectedEmoji)
                        repository.setBackgroundColor(selectedBg)

                        // 2. 复刻原版按实例配置(网格选择同步为当前实例表情)
                        repository.setIndex(appWidgetId, selectedEmoji)
                        repository.setConfigured(appWidgetId, true)
                        if (isTime) {
                            repository.setShowTime(appWidgetId, showTimeRow)
                            repository.setTimeColor(
                                appWidgetId,
                                if (timeBlack) WidgetPreferencesRepository.COLOR_BLACK
                                else WidgetPreferencesRepository.COLOR_WHITE
                            )
                        }
                        repository.setRandom(randomClick)
                        repository.set24Hour(hour24)
                        repository.setEditButtonEnabled(editButtonOn)
                        repository.setCycleEnabled(cycleOn)
                        repository.setCycleIntervalMin(interval)

                        // 3. 广播刷新全部小组件 + 维护闹钟链(复刻 save 尾部)
                        val provider = TimeWidgetProvider()
                        provider.forceRefreshAll(ctx)
                        if (cycleOn) provider.startCycleAlarm(ctx) else provider.stopCycleAlarm(ctx)
                        provider.startTickAlarm(ctx)

                        // 4. 回传结果并关闭
                        activity?.setResult(
                            Activity.RESULT_OK,
                            Intent().putExtra(AppWidgetManager.EXTRA_APPWIDGET_ID, appWidgetId)
                        )
                        onSaved()
                    }
                },
                modifier = Modifier
                    .weight(1.45f)
                    .height(52.dp),
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(containerColor = MenheraPink)
            ) {
                Text("保存", fontSize = 16.sp, fontWeight = FontWeight.Bold, color = Color.White)
            }
        }
    }
}

/** 单个表情格:统一选中边框、圆角、点击态;内容由 content 提供(内置资源或自定义 Bitmap)。 */
@Composable
private fun EmojiTile(
    selected: Boolean,
    label: String,
    onClick: () -> Unit,
    content: @Composable androidx.compose.foundation.layout.BoxScope.() -> Unit
) {
    Box(
        modifier = Modifier
            .size(84.dp)
            .clip(RoundedCornerShape(16.dp))
            .border(
                width = if (selected) 3.dp else 1.dp,
                color = if (selected) MenheraPink else Color(0x22000000),
                shape = RoundedCornerShape(16.dp)
            )
            .clickable(onClick = onClick),
        content = content
    )
}

/** 通用设置行:标题 + 开关。 */
@Composable
private fun SettingRow(title: String, checked: Boolean, onChecked: (Boolean) -> Unit) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(text = title, style = MaterialTheme.typography.titleMedium)
        Switch(checked = checked, onCheckedChange = onChecked)
    }
    Spacer(Modifier.height(12.dp))
}

/**
 * 功能分区卡片:每个功能区域一个独立的彩色圆角方块,不同区域用不同底色区分。
 * accent 决定标题圆点与描边颜色,container 为该区块的底色(如白色/淡粉/淡蓝)。
 */
@Composable
private fun SectionCard(
    title: String,
    accent: Color,
    container: Color,
    content: @Composable ColumnScope.() -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(22.dp))
            .background(container)
            .border(1.dp, accent.copy(alpha = 0.30f), RoundedCornerShape(22.dp))
            .padding(16.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
                modifier = Modifier
                    .size(10.dp)
                    .clip(CircleShape)
                    .background(accent)
            )
            Spacer(Modifier.width(8.dp))
            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF3A3A4A)
            )
        }
        Spacer(Modifier.height(12.dp))
        content()
    }
}
