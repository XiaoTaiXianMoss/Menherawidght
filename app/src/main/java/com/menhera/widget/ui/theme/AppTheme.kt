package com.menhera.widget.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily

/**
 * 全应用唯一字体源:官方原版 MiSans-Regular.ttf(单份,位于 assets/fonts/)。
 *
 * 设计要点:
 * - 单份 assets + Compose 全局注入:Font(AssetManager, path) 直接从 assets 读取,
 *   不在 res/font 再放一份,避免 APK 体积翻倍;WebView 复用同一份文件。
 * - 只用 Regular(400) 一个字重;Material3 默认标题 style 自带 fontWeight(500/600/700),
 *   因字体家族里没有对应字重文件,Compose 会自动合成粗体,无需引入 Bold 文件。
 * - 仅替换每个 TextStyle 的 fontFamily,字号/行高/字重全部沿用 Material3 默认值,
 *   不改变原有视觉尺寸与行高。
 * - 不依赖系统 fontFamily 解析,非小米设备同样加载 assets 中的 MiSans。
 */
/** 从 AssetManager 加载,兼容 API 21+;remember 避免每次重组重新读字体。 */
@Composable
private fun rememberMiSansFamily(): FontFamily {
    val context = LocalContext.current
    return remember(context) {
        FontFamily(
            Font("fonts/MiSans-Regular.ttf", context.assets)
        )
    }
}

/**
 * 基于 Material3 默认 Typography,逐项复制并仅替换 fontFamily 为 MiSans。
 * 这样保留系统默认字号、行高、字重(标题靠合成粗体),不破坏原有排版。
 */
@Composable
fun rememberMiSansTypography(): Typography {
    val family = rememberMiSansFamily()
    return remember(family) {
        val base = Typography()
        base.copy(
            displayLarge = base.displayLarge.copy(fontFamily = family),
            displayMedium = base.displayMedium.copy(fontFamily = family),
            displaySmall = base.displaySmall.copy(fontFamily = family),
            headlineLarge = base.headlineLarge.copy(fontFamily = family),
            headlineMedium = base.headlineMedium.copy(fontFamily = family),
            headlineSmall = base.headlineSmall.copy(fontFamily = family),
            titleLarge = base.titleLarge.copy(fontFamily = family),
            titleMedium = base.titleMedium.copy(fontFamily = family),
            titleSmall = base.titleSmall.copy(fontFamily = family),
            bodyLarge = base.bodyLarge.copy(fontFamily = family),
            bodyMedium = base.bodyMedium.copy(fontFamily = family),
            bodySmall = base.bodySmall.copy(fontFamily = family),
            labelLarge = base.labelLarge.copy(fontFamily = family),
            labelMedium = base.labelMedium.copy(fontFamily = family),
            labelSmall = base.labelSmall.copy(fontFamily = family)
        )
    }
}

/**
 * 应用统一主题:深色模式由调用方决定(入口页已有主题偏好逻辑,配置页为浅色抽屉),
 * 这里只统一 typography 为 MiSans。颜色方案沿用 Material3 默认。
 */
@Composable
fun AppTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        typography = rememberMiSansTypography(),
        content = content
    )
}
