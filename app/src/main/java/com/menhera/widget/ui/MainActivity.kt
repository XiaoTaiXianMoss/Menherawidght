package com.menhera.widget.ui

import android.appwidget.AppWidgetManager
import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.layer.drawLayer
import androidx.compose.ui.graphics.rememberGraphicsLayer
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.layout.positionInParent
import androidx.compose.ui.platform.LocalContext
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.ui.unit.IntSize
import androidx.compose.ui.unit.dp
import androidx.core.view.WindowCompat
import com.menhera.widget.ui.entry.AboutScreen
import com.menhera.widget.ui.entry.ConfigScreen
import com.menhera.widget.ui.entry.EntryPreferences
import com.menhera.widget.ui.entry.EntryTab
import com.menhera.widget.ui.entry.GlassBackdrop
import com.menhera.widget.ui.entry.GlassNavBarHost
import com.menhera.widget.ui.entry.NavBarStyle
import com.menhera.widget.ui.entry.SettingsScreen
import com.menhera.widget.ui.entry.navDims
import com.menhera.widget.ui.entry.rememberTabletLandscape
import com.menhera.widget.ui.entry.WebHomeScreen
import com.menhera.widget.ui.entry.pageBackground
import com.menhera.widget.ui.theme.AppTheme
import kotlin.math.roundToInt
import kotlinx.coroutines.launch

/**
 * 入口页(控制台):打开 App 后进入的页面。
 *
 * 布局:全屏可滚动内容层(封面渐变 + 卡片,滚动时从玻璃胶囊下方穿过)
 *      + 底部「类小米汽车 App 液态玻璃」悬浮胶囊导航(主页 / 配置 / 设置 / 关于)。
 *
 * 玻璃 L1 背景采样:本 Activity 用 GraphicsLayer 录制整页内容(drawWithContent),
 * 玻璃胶囊按 1/4 分辨率采样该图层;每帧 tick 自增,内容未变时玻璃复用缓存。
 * API < 31 或省电模式时玻璃降级为 L0(仅 tint + 描边 + 阴影)。
 *
 * 与小组件的关系:本页面只做入口导航,小组件渲染 / 配置抽屉 / 数据存储
 * 全部沿用既有实现(ConfigActivity 与 widget 包),零改动。
 */
class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // edge-to-edge:内容层统一避让状态栏(insets,按 DPI 自适应),胶囊避让 navigationBars
        WindowCompat.setDecorFitsSystemWindows(window, false)
        setContent {
            // 全局统一 MiSans 字体(单份 assets + Compose typography 注入)
            AppTheme {
                EntryApp()
            }
        }
    }
}

@Composable
private fun EntryApp() {
    val context = LocalContext.current
    val prefs = remember(context) { EntryPreferences(context) }
    val scope = rememberCoroutineScope()

    val themeMode by prefs.themeMode.collectAsState(initial = EntryPreferences.THEME_FOLLOW_SYSTEM)
    val navStyle by prefs.navStyle.collectAsState(initial = NavBarStyle.DEFAULT)
    val systemDark = isSystemInDarkTheme()
    val dark = when (themeMode) {
        EntryPreferences.THEME_DARK -> true
        EntryPreferences.THEME_LIGHT -> false
        else -> systemDark
    }

    // tab 以 name 持久化:顺序调整不会让旧保存态(ordinal)错位
    var selectedName by rememberSaveable { mutableStateOf(EntryTab.Home.name) }
    val selected = EntryTab.entries.firstOrNull { it.name == selectedName } ?: EntryTab.Home

    // 返回键:非主页先回主页,主页交给系统默认(退出)
    BackHandler(enabled = selected != EntryTab.Home) {
        selectedName = EntryTab.Home.name
    }

    // ---- L1 玻璃的背景录制器 ----
    val backdropLayer = rememberGraphicsLayer()
    val backdrop = remember { GlassBackdrop(backdropLayer) }
    var navOffsetX by remember { mutableIntStateOf(0) }
    var navOffsetY by remember { mutableIntStateOf(0) }

    // 平板横屏:改用左侧竖栏,主内容左侧让位;旋转只重组不重建 WebView
    val tabletLandscape = rememberTabletLandscape()

    // 按当前样式算出栏体尺寸,让位空间随调节实时联动
    val screenWidthDp = androidx.compose.ui.platform.LocalConfiguration.current.screenWidthDp.dp
    val navDims = navDims(navStyle, tabletLandscape, screenWidthDp)
    // 竖栏占左侧:14(左边距) + 栏宽 + 14(内容间隙);横栏时左侧不留白
    val contentLeftPad = if (tabletLandscape) 14.dp + navDims.short + 14.dp else 0.dp
    val navBarsBottom = WindowInsets.navigationBars.asPaddingValues().calculateBottomPadding()
    // 底部留白:横栏 = 栏高 + 8(下边距) + 8(间隙) + navigationBars;竖栏仅避让手势条
    val bottomPad = if (tabletLandscape) {
        navBarsBottom + 16.dp
    } else {
        navDims.short + 8.dp + 8.dp + navBarsBottom
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(pageBackground(dark))
    ) {
        // 内容层:整页录制进 backdrop.layer(玻璃采样源),正常绘制到屏幕
        Box(
            modifier = Modifier
                .fillMaxSize()
                .drawWithContent {
                    backdrop.tick += 1
                    backdrop.layer.record(
                        this,
                        layoutDirection,
                        IntSize(
                            size.width.roundToInt().coerceAtLeast(1),
                            size.height.roundToInt().coerceAtLeast(1)
                        )
                    ) {
                        this@drawWithContent.drawContent()
                    }
                    drawLayer(backdrop.layer)
                }
        ) {
            // 内容整体下移一个状态栏高度,避免被状态栏遮挡;
            // statusBarsPadding 取系统 insets(按设备密度/DPI 换算为 dp),自适应刘海/挖孔/不同 DPI。
            Box(modifier = Modifier.fillMaxSize().statusBarsPadding().padding(start = contentLeftPad)) {
                // 页面切换淡入淡出:旧的淡出、新的淡入,消除硬切卡顿感
                AnimatedContent(
                    targetState = selected,
                    transitionSpec = {
                        fadeIn(animationSpec = tween(220)) togetherWith
                            fadeOut(animationSpec = tween(160))
                    },
                    label = "tabFade"
                ) { tab ->
                    when (tab) {
                        EntryTab.Config -> ConfigScreen(dark = dark, bottomPadding = bottomPad) { id ->
                            context.startActivity(
                                Intent(context, ConfigActivity::class.java)
                                    .putExtra(AppWidgetManager.EXTRA_APPWIDGET_ID, id)
                            )
                        }

                        EntryTab.Home -> WebHomeScreen(bottomPadding = bottomPad, dark = dark)

                        EntryTab.Settings -> SettingsScreen(
                            dark = dark,
                            themeMode = themeMode,
                            onThemeModeChange = { mode ->
                                scope.launch { prefs.setThemeMode(mode) }
                            },
                            navStyle = navStyle,
                            onNavStyleChange = { style ->
                                scope.launch { prefs.setNavStyle(style) }
                            },
                            bottomPadding = bottomPad
                        )

                        EntryTab.About -> AboutScreen(dark = dark, bottomPadding = bottomPad)
                    }
                }
            }
        }

        // 导航栏定位:横屏平板=左侧竖栏(状态栏下方 14dp、左边 14dp);其余=底部横栏(距底 8dp)
        val navModifier = if (tabletLandscape) {
            Modifier
                .align(Alignment.TopStart)
                .statusBarsPadding()
                .padding(start = 14.dp, top = 14.dp)
        } else {
            Modifier
                .align(Alignment.BottomCenter)
                .navigationBarsPadding()
                .padding(bottom = 8.dp)
        }

        // 液态玻璃导航栏:尺寸由 navStyle 驱动,宿主按 navDims 设定容器宽高。
        // onGloballyPositioned 记录栏体在整页中的位置,供玻璃采样对齐背景。
        GlassNavBarHost(
            backdrop = backdrop,
            backdropOffset = Offset(navOffsetX.toFloat(), navOffsetY.toFloat()),
            dark = dark,
            selected = selected,
            onSelect = { selectedName = it.name },
            vertical = tabletLandscape,
            style = navStyle,
            modifier = navModifier.onGloballyPositioned { coords ->
                val pos = coords.positionInParent()
                navOffsetX = pos.x.roundToInt()
                navOffsetY = pos.y.roundToInt()
            }
        )
    }
}
