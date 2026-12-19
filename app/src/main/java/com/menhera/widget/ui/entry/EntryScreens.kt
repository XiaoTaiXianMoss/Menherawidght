package com.menhera.widget.ui.entry

import android.appwidget.AppWidgetManager
import android.content.ComponentName
import android.content.Context
import android.content.pm.PackageManager
import android.graphics.Bitmap
import android.net.Uri
import android.os.Build
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Slider
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.menhera.widget.R
import com.menhera.widget.data.CustomExpressionStore
import com.menhera.widget.widget.HorizontalWidgetProvider
import com.menhera.widget.widget.PlainWidgetProvider
import com.menhera.widget.widget.TimeWidgetProvider
import kotlin.math.roundToInt
import kotlinx.coroutines.launch

// ==================== 入口页配色(浅色 / 深色) ====================
// 页面背景禁止纯白(规格):浅色 #F5F6F8,深色 #12141A,内容从玻璃胶囊下方穿过。
private val PageBgLight = Color(0xFFF5F6F8)
private val PageBgDark = Color(0xFF12141A)
private val CardBgLight = Color(0xFFFFFFFF)
private val CardBgDark = Color(0xFF1B1E26)
private val TextMainLight = Color(0xFF1C1C22)
private val TextMainDark = Color(0xFFECECF1)
private val TextSubLight = Color(0xFF6B7280)
private val TextSubDark = Color(0xFF9AA1AC)
private val AccentLight = Color(0xFFFF6FA5)
private val AccentDark = Color(0xFFFF8FBC)
private val CardShape = RoundedCornerShape(20.dp)

internal fun pageBackground(dark: Boolean): Color = if (dark) PageBgDark else PageBgLight

@Composable
private fun textMain(dark: Boolean): Color = if (dark) TextMainDark else TextMainLight

@Composable
private fun textSub(dark: Boolean): Color = if (dark) TextSubDark else TextSubLight

@Composable
private fun accent(dark: Boolean): Color = if (dark) AccentDark else AccentLight

/** 统一内容卡片(圆角区块),与玻璃胶囊的层次呼应。 */
@Composable
private fun EntryCard(
    dark: Boolean,
    title: String,
    headerTrailing: (@Composable RowScope.() -> Unit)? = null,
    content: @Composable ColumnScope.() -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(CardShape)
            .background(if (dark) CardBgDark else CardBgLight)
            .padding(16.dp)
    ) {
        if (headerTrailing != null) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = title,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = textMain(dark),
                    modifier = Modifier.weight(1f)
                )
                headerTrailing()
            }
        } else {
            Text(
                text = title,
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = textMain(dark)
            )
        }
        Spacer(modifier = Modifier.height(10.dp))
        content()
    }
}

/** 读取当前已放置的小组件(真实数据,来自 AppWidgetManager)。 */
private fun loadPlacedWidgets(context: Context): List<Pair<Int, String>> {
    val mgr = AppWidgetManager.getInstance(context)
    val result = mutableListOf<Pair<Int, String>>()
    runCatching {
        mgr.getAppWidgetIds(ComponentName(context, TimeWidgetProvider::class.java))
            .forEach { result += it to "胡桃时间版" }
    }
    runCatching {
        mgr.getAppWidgetIds(ComponentName(context, HorizontalWidgetProvider::class.java))
            .forEach { result += it to "横置小胡桃" }
    }
    runCatching {
        mgr.getAppWidgetIds(ComponentName(context, PlainWidgetProvider::class.java))
            .forEach { result += it to "胡桃纯表情" }
    }
    return result
}

// ==================== 主页(控制台) ====================
@Composable
fun HomeScreen(
    dark: Boolean,
    bottomPadding: Dp
) {
    val context = LocalContext.current
    val placed = remember(context) { loadPlacedWidgets(context) }
    val timeCount = placed.count { it.second == "胡桃时间版" }
    val horizontalCount = placed.count { it.second == "横置小胡桃" }
    val plainCount = placed.count { it.second == "胡桃纯表情" }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(bottom = bottomPadding),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // 封面:渐变色块,高 240dp(规格 ≥220dp);状态栏避让已由外层统一处理
        item {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(240.dp)
                    .background(
                        Brush.verticalGradient(
                            if (dark) {
                                listOf(Color(0xFF2B2442), Color(0xFF1E1B33))
                            } else {
                                listOf(Color(0xFFFFD3E8), Color(0xFFF6B8E2), Color(0xFFE3C4FF))
                            }
                        )
                    )
            ) {
                Column(
                    modifier = Modifier
                        .align(Alignment.CenterStart)
                        .padding(horizontal = 24.dp)
                ) {
                    Text(
                        text = "桌上胡桃",
                        fontSize = 26.sp,
                        fontWeight = FontWeight.Bold,
                        color = if (dark) Color(0xFFF4EAF7) else Color(0xFF7A3B63)
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "Menhera Widget · 桌面小组件控制台",
                        fontSize = 13.sp,
                        color = if (dark) Color(0xFFCFC6DE) else Color(0xFF8A5C77)
                    )
                }
                Image(
                    painter = painterResource(R.drawable.express_01),
                    contentDescription = "胡桃角色图",
                    contentScale = ContentScale.Fit,
                    modifier = Modifier
                        .align(Alignment.BottomEnd)
                        .size(168.dp)
                        .padding(end = 8.dp)
                )
            }
        }

        // 状态卡片(真实数据)
        item {
            EntryCard(dark, "小组件状态") {
                Text(
                    text = if (placed.isEmpty()) "尚未添加桌面小组件" else "已添加 ${placed.size} 个桌面小组件",
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Medium,
                    color = textMain(dark)
                )
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = "胡桃时间版 ×$timeCount · 横置小胡桃 ×$horizontalCount · 胡桃纯表情 ×$plainCount",
                    fontSize = 13.sp,
                    color = textSub(dark)
                )
            }
        }

        // 使用技巧(真实功能说明)
        item {
            EntryCard(dark, "使用技巧") {
                Text(
                    text = "· 点击小组件上的表情可切换表情\n" +
                        "· 点击时间 / 日期区域切换 12 / 24 小时制\n" +
                        "· 配置抽屉里开启「显示编辑按钮」后,小组件右上角出现齿轮,可再次打开配置\n" +
                        "· 自动轮播开启后,表情按设定间隔自动切换(默认 30 分钟)",
                    fontSize = 13.sp,
                    lineHeight = 20.sp,
                    color = textSub(dark)
                )
            }
        }
    }
}

// ==================== 配置 ====================
@Composable
fun ConfigScreen(
    dark: Boolean,
    bottomPadding: Dp,
    onEditWidget: (Int) -> Unit
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    var placed by remember(context) { mutableStateOf(loadPlacedWidgets(context)) }
    // 每次进入配置页刷新真实放置状态
    LaunchedEffect(Unit) { placed = loadPlacedWidgets(context) }

    // ---- 自定义表情:异步加载列表与位图 ----
    val store = remember(context) { CustomExpressionStore(context) }
    var customNames by remember { mutableStateOf<List<String>>(emptyList()) }
    var customBitmaps by remember { mutableStateOf<List<Bitmap?>>(emptyList()) }
    fun reloadCustom() {
        scope.launch {
            val names = store.list()
            customNames = names
            customBitmaps = names.map { store.loadBitmap(it) }
        }
    }
    LaunchedEffect(Unit) { reloadCustom() }

    // 系统图库选图:选中后导入到 app 私有目录
    val pickImage = rememberLauncherForActivityResult(
        ActivityResultContracts.GetContent()
    ) { uri: Uri? ->
        if (uri != null) {
            scope.launch {
                val added = store.add(uri)
                if (added != null) {
                    reloadCustom()
                    // 新增表情后刷新小组件(若当前选中的自定义项索引变化,渲染自动跟随)
                    TimeWidgetProvider().forceRefreshAll(context)
                }
            }
        }
    }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(top = 16.dp, bottom = bottomPadding),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            EntryCard(dark, "已添加的小组件") {
                if (placed.isEmpty()) {
                    Text(
                        text = "暂无。先从桌面添加小组件,再回到这里编辑。",
                        fontSize = 13.sp,
                        color = textSub(dark)
                    )
                } else {
                    placed.forEach { (id, label) ->
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = label,
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Medium,
                                color = textMain(dark)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(text = "#$id", fontSize = 12.sp, color = textSub(dark))
                            Spacer(modifier = Modifier.weight(1f))
                            Button(
                                onClick = { onEditWidget(id) },
                                shape = RoundedCornerShape(12.dp),
                                colors = ButtonDefaults.buttonColors(containerColor = accent(dark))
                            ) {
                                Text("编辑", color = Color.White, fontSize = 13.sp)
                            }
                        }
                        Spacer(modifier = Modifier.height(8.dp))
                    }
                }
            }
        }

        item {
            EntryCard(dark, "添加小组件") {
                if (Build.VERSION.SDK_INT >= 26) {
                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        Button(
                            onClick = {
                                AppWidgetManager.getInstance(context).requestPinAppWidget(
                                    ComponentName(context, TimeWidgetProvider::class.java),
                                    null,
                                    null
                                )
                            },
                            shape = RoundedCornerShape(12.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = accent(dark))
                        ) {
                            Text("胡桃时间版", color = Color.White, fontSize = 11.sp)
                        }
                        Button(
                            onClick = {
                                AppWidgetManager.getInstance(context).requestPinAppWidget(
                                    ComponentName(context, HorizontalWidgetProvider::class.java),
                                    null,
                                    null
                                )
                            },
                            shape = RoundedCornerShape(12.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = accent(dark))
                        ) {
                            Text("横置小胡桃", color = Color.White, fontSize = 11.sp)
                        }
                        Button(
                            onClick = {
                                AppWidgetManager.getInstance(context).requestPinAppWidget(
                                    ComponentName(context, PlainWidgetProvider::class.java),
                                    null,
                                    null
                                )
                            },
                            shape = RoundedCornerShape(12.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = accent(dark))
                        ) {
                            Text("胡桃纯表情", color = Color.White, fontSize = 11.sp)
                        }
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "若系统未弹出确认,可长按桌面空白处 → 小部件 → 桌上胡桃。",
                        fontSize = 12.sp,
                        color = textSub(dark)
                    )
                } else {
                    Text(
                        text = "长按桌面空白处 → 小部件 / 小组件 → 桌上胡桃 → 拖入「胡桃时间版」「横置小胡桃」或「胡桃纯表情」。",
                        fontSize = 13.sp,
                        color = textSub(dark)
                    )
                }
            }
        }

        item {
            EntryCard(dark, "自定义表情") {
                Text(
                    text = "上传自己的图片,放置小组件后在配置抽屉的「选择表情」末尾选用。图片会裁剪压缩后存在本机,不联网。",
                    fontSize = 13.sp,
                    lineHeight = 20.sp,
                    color = textSub(dark)
                )
                Spacer(modifier = Modifier.height(12.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    Button(
                        onClick = { pickImage.launch("image/*") },
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = accent(dark))
                    ) {
                        Text("上传表情图片", color = Color.White, fontSize = 13.sp)
                    }
                }
                if (customNames.isNotEmpty()) {
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        text = "已上传 ${customNames.size} 张(点击删除):",
                        fontSize = 12.sp,
                        color = textSub(dark)
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    // 网格展示已上传图片,点击即删除
                    customNames.forEachIndexed { i, name ->
                        val bitmap = customBitmaps.getOrNull(i)
                        Box(
                            modifier = Modifier
                                .size(72.dp)
                                .clip(RoundedCornerShape(12.dp))
                                .border(1.dp, Color(0x22000000), RoundedCornerShape(12.dp))
                                .clickable {
                                    scope.launch {
                                        store.remove(name)
                                        reloadCustom()
                                        TimeWidgetProvider().forceRefreshAll(context)
                                    }
                                },
                            contentAlignment = Alignment.Center
                        ) {
                            if (bitmap != null) {
                                Image(
                                    bitmap = bitmap.asImageBitmap(),
                                    contentDescription = "自定义表情 ${i + 1},点击删除",
                                    contentScale = ContentScale.Crop,
                                    modifier = Modifier.fillMaxSize()
                                )
                            } else {
                                Text("图 $i", fontSize = 11.sp, color = textSub(dark))
                            }
                        }
                        Spacer(modifier = Modifier.height(6.dp))
                    }
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "注:删除后,已选用该图的小组件会回退到默认表情。",
                        fontSize = 11.sp,
                        color = textSub(dark)
                    )
                }
            }
        }

        item {
            EntryCard(dark, "编辑说明") {
                Text(
                    text = "· 此处「编辑」与小组件右上角齿轮等效,都会打开配置抽屉\n" +
                        "· 首次添加小组件时系统会自动弹出同一配置抽屉\n" +
                        "· 表情、背景色、轮播等全局项保存后对所有小组件生效",
                    fontSize = 13.sp,
                    lineHeight = 20.sp,
                    color = textSub(dark)
                )
            }
        }
    }
}

// ==================== 设置 ====================
@Composable
fun SettingsScreen(
    dark: Boolean,
    themeMode: Int,
    onThemeModeChange: (Int) -> Unit,
    navStyle: NavBarStyle,
    onNavStyleChange: (NavBarStyle) -> Unit,
    bottomPadding: Dp
) {
    // 调节中间态:滑块/输入框/±1 都先改本地 state,实时预览即时跟随;松手/输入后持久化
    var draft by remember(navStyle) { mutableStateOf(navStyle) }
    fun commit(next: NavBarStyle) {
        draft = next
        onNavStyleChange(next)
    }
    val previewVertical = rememberTabletLandscape()
    // 液态玻璃调节抽屉:默认展开,标题右侧 ⅴ 按钮可折叠/展开(折叠时旋转)
    var glassExpanded by remember { mutableStateOf(true) }
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(top = 16.dp, bottom = bottomPadding),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            EntryCard(dark, "外观") {
                Text(text = "深色模式", fontSize = 14.sp, color = textMain(dark))
                Spacer(modifier = Modifier.height(10.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    FilterChip(
                        selected = themeMode == EntryPreferences.THEME_FOLLOW_SYSTEM,
                        onClick = { onThemeModeChange(EntryPreferences.THEME_FOLLOW_SYSTEM) },
                        label = { Text("跟随系统") }
                    )
                    FilterChip(
                        selected = themeMode == EntryPreferences.THEME_LIGHT,
                        onClick = { onThemeModeChange(EntryPreferences.THEME_LIGHT) },
                        label = { Text("浅色") }
                    )
                    FilterChip(
                        selected = themeMode == EntryPreferences.THEME_DARK,
                        onClick = { onThemeModeChange(EntryPreferences.THEME_DARK) },
                        label = { Text("深色") }
                    )
                }
            }
        }

        item {
            EntryCard(
                dark,
                "导航栏 · 液态玻璃调节",
                headerTrailing = {
                    Text(
                        text = "ⅴ",
                        fontSize = 20.sp,
                        color = textMain(dark),
                        modifier = Modifier
                            .graphicsLayer { rotationZ = if (glassExpanded) 180f else 0f }
                            .clickable { glassExpanded = !glassExpanded }
                            .padding(horizontal = 10.dp)
                    )
                }
            ) {
                if (glassExpanded) {
                // ---- 实时预览:按当前形态(横栏/竖栏)显示,调节即时生效 ----
                Text(text = "实时预览", fontSize = 13.sp, color = textSub(dark))
                Spacer(modifier = Modifier.height(6.dp))
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(if (previewVertical) 260.dp else 120.dp)
                        .clip(RoundedCornerShape(16.dp))
                        .background(if (dark) Color(0xFF2A2E38) else Color(0xFFEDEFF4)),
                    contentAlignment = Alignment.Center
                ) {
                    NavBarPreview(style = draft, vertical = previewVertical, dark = dark)
                }
                Spacer(modifier = Modifier.height(14.dp))

                // ---- 百分比调节:滑块 + ±1 按钮 ----
                PercentRow("长度", draft.lengthPct, dark) { commit(draft.copy(lengthPct = it)) }
                PercentRow("高度", draft.widthPct, dark) { commit(draft.copy(widthPct = it)) }
                PercentRow("内胶囊大小", draft.heightPct, dark) { commit(draft.copy(heightPct = it)) }
                PercentRow("大小", draft.sizePct, dark) { commit(draft.copy(sizePct = it)) }
                PercentRow(
                    "透明度", draft.alphaPct, dark, min = NavBarStyle.MIN_ALPHA_PCT, max = NavBarStyle.MAX_ALPHA_PCT
                ) { commit(draft.copy(alphaPct = it)) }

                Spacer(modifier = Modifier.height(4.dp))
                // ---- 两个开关 ----
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(text = "按钮文字", fontSize = 14.sp, color = textMain(dark))
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(text = "关闭后仅显示图标", fontSize = 12.sp, color = textSub(dark))
                    }
                    Switch(
                        checked = draft.showLabel,
                        onCheckedChange = { commit(draft.copy(showLabel = it)) }
                    )
                }
                Spacer(modifier = Modifier.height(8.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(text = "尺寸随屏缩放", fontSize = 14.sp, color = textMain(dark))
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            text = "开启后长度按屏幕比例自适应,关闭用固定尺寸",
                            fontSize = 12.sp, color = textSub(dark)
                        )
                    }
                    Switch(
                        checked = draft.autoScale,
                        onCheckedChange = { commit(draft.copy(autoScale = it)) }
                    )
                }
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = "尺寸项范围 ${NavBarStyle.MIN_PCT}%~${NavBarStyle.MAX_PCT}%,透明度 ${NavBarStyle.MIN_ALPHA_PCT}%~${NavBarStyle.MAX_ALPHA_PCT}%,100% 为默认。",
                    fontSize = 11.sp, color = textSub(dark)
                )
                } else {
                    Text(text = "点右侧 ⅴ 展开调节项", fontSize = 12.sp, color = textSub(dark))
                }
            }
        }
    }
}

/**
 * 单条百分比调节:标题 + ±1 按钮 + 滑块 + 可输入数字框。
 * 三者共用同一 [value],任一改动都回调 [onChange],实时预览即时跟随。
 */
@Composable
private fun PercentRow(
    label: String,
    value: Int,
    dark: Boolean,
    min: Int = NavBarStyle.MIN_PCT,
    max: Int = NavBarStyle.MAX_PCT,
    onChange: (Int) -> Unit
) {
    fun apply(v: Int) {
        onChange(v.coerceIn(min, max))
    }
    Column(modifier = Modifier.fillMaxWidth()) {
        Text(text = "$label  $value%", fontSize = 13.sp, color = textMain(dark))
        Spacer(modifier = Modifier.height(4.dp))
        Row(verticalAlignment = Alignment.CenterVertically) {
            Button(
                onClick = { apply(value - 1) },
                shape = RoundedCornerShape(10.dp),
                modifier = Modifier.height(40.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFF0F1F5))
            ) {
                Text("−", color = Color(0xFF1C1C22), fontSize = 18.sp)
            }
            Spacer(modifier = Modifier.width(8.dp))
            Slider(
                value = value.toFloat(),
                onValueChange = { apply(it.roundToInt()) },
                valueRange = min.toFloat()..max.toFloat(),
                modifier = Modifier.weight(1f)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Button(
                onClick = { apply(value + 1) },
                shape = RoundedCornerShape(10.dp),
                modifier = Modifier.height(40.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFF0F1F5))
            ) {
                Text("+", color = Color(0xFF1C1C22), fontSize = 18.sp)
            }
        }
        Spacer(modifier = Modifier.height(12.dp))
    }
}

// ==================== 关于 ====================
@Composable
fun AboutScreen(dark: Boolean, bottomPadding: Dp) {
    val context = LocalContext.current
    val versionText = remember(context) {
        val pm = context.packageManager
        val pi = if (Build.VERSION.SDK_INT >= 33) {
            pm.getPackageInfo(context.packageName, PackageManager.PackageInfoFlags.of(0))
        } else {
            @Suppress("DEPRECATION") pm.getPackageInfo(context.packageName, 0)
        }
        val vName = pi.versionName ?: "1.0"
        val vCode = if (Build.VERSION.SDK_INT >= 28) {
            pi.longVersionCode
        } else {
            @Suppress("DEPRECATION") pi.versionCode.toLong()
        }
        "$vName ($vCode)"
    }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(top = 16.dp, bottom = bottomPadding),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            EntryCard(dark, "应用信息") {
                Text(text = "桌上胡桃 (Menhera Widget)", fontSize = 15.sp, color = textMain(dark))
                Spacer(modifier = Modifier.height(6.dp))
                Text(text = "版本:$versionText", fontSize = 13.sp, color = textSub(dark))
                Text(text = "包名:${context.packageName}", fontSize = 13.sp, color = textSub(dark))
            }
        }

        item {
            EntryCard(dark, "导航图标来源") {
                Text(
                    text = "图标集:Material Design Icons(统一 filled 风格,24×24 viewBox)\n" +
                        "许可证:Apache License 2.0(可商用)",
                    fontSize = 13.sp,
                    lineHeight = 20.sp,
                    color = textSub(dark)
                )
                Spacer(modifier = Modifier.height(8.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Image(
                        painter = painterResource(R.drawable.ic_nav_config),
                        contentDescription = null,
                        modifier = Modifier.size(18.dp),
                        alpha = 0.9f
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "配置 tune · https://pictogrammers.com/library/mdi/icon/tune/",
                        fontSize = 11.sp,
                        color = textSub(dark)
                    )
                }
                Spacer(modifier = Modifier.height(6.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Image(
                        painter = painterResource(R.drawable.ic_nav_home),
                        contentDescription = null,
                        modifier = Modifier.size(18.dp),
                        alpha = 0.9f
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "主页 home · https://pictogrammers.com/library/mdi/icon/home/",
                        fontSize = 11.sp,
                        color = textSub(dark)
                    )
                }
                Spacer(modifier = Modifier.height(6.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Image(
                        painter = painterResource(R.drawable.ic_nav_settings),
                        contentDescription = null,
                        modifier = Modifier.size(18.dp),
                        alpha = 0.9f
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "设置 cog · https://pictogrammers.com/library/mdi/icon/cog/",
                        fontSize = 11.sp,
                        color = textSub(dark)
                    )
                }
                Spacer(modifier = Modifier.height(6.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Image(
                        painter = painterResource(R.drawable.ic_nav_about),
                        contentDescription = null,
                        modifier = Modifier.size(18.dp),
                        alpha = 0.9f
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "关于 information · https://pictogrammers.com/library/mdi/icon/information/",
                        fontSize = 11.sp,
                        color = textSub(dark)
                    )
                }
            }
        }

        item {
            EntryCard(dark, "技术栈") {
                Text(
                    text = "Kotlin · Jetpack Compose(Material 3)\n" +
                        "DataStore Preferences(入口页偏好与小组件配置存储相互独立)\n" +
                        "桌面小组件:AppWidgetProvider + RemoteViews(TextClock 走时)",
                    fontSize = 13.sp,
                    lineHeight = 20.sp,
                    color = textSub(dark)
                )
            }
        }

        item {
            EntryCard(dark, "声明") {
                Text(
                    text = "本应用为七濑胡桃(Menhera)非官方粉丝二次创作作品,与官方无关。" +
                        "表情等素材版权归原作者所有,仅供学习交流。",
                    fontSize = 13.sp,
                    lineHeight = 20.sp,
                    color = textSub(dark)
                )
            }
        }

        item {
            EntryCard(dark, "字体授权") {
                Text(
                    text = "本应用使用 MiSans 字体，字体版权归小米科技有限责任公司所有，" +
                        "依据《MiSans 字体知识产权许可协议》使用。",
                    fontSize = 13.sp,
                    lineHeight = 20.sp,
                    color = textSub(dark)
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "字体为官方原版 MiSans-Regular,未作子集化、格式转换或改名。\n" +
                        "许可协议:https://hyperos.mi.com/font",
                    fontSize = 11.sp,
                    lineHeight = 18.sp,
                    color = textSub(dark)
                )
            }
        }
    }
}
