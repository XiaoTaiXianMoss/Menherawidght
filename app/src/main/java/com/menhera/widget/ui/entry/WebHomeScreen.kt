package com.menhera.widget.ui.entry

import android.annotation.SuppressLint
import android.graphics.Color
import android.view.View
import android.webkit.WebSettings
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.viewinterop.AndroidView

/**
 * 主页:内嵌本地 HTML 说明页(assets/home.html)。
 *
 * - HTML 完全自包含:图片 base64 内嵌、入场动画为 ES5 内联脚本,无外部资源/网络依赖。
 * - 仅开启 JavaScript(入场动画 + 主题桥接所需);禁用文件访问以外的能力。
 * - [dark] 来自入口页按设置项(跟随系统/浅色/深色)算出的最终深浅状态:
 *   页面加载完成、以及 [dark] 变化时,通过 evaluateJavascript 调用
 *   window.__setDarkMode() 切换网页深/浅配色,与原生主题保持一致。
 * - WebView 背景透明,内容可滚动,底部预留胶囊空间由外层处理。
 */
@SuppressLint("SetJavaScriptEnabled")
@Composable
fun WebHomeScreen(
    bottomPadding: Dp,
    dark: Boolean,
    modifier: Modifier = Modifier
) {
    // factory 只在创建时捕获一次,用 remember 的可变引用读取最新 dark
    val darkRef = remember { mutableStateOf(dark) }
    darkRef.value = dark
    // 记录已注入网页的主题,避免重组时重复注入
    val appliedDark = remember { mutableStateOf<Boolean?>(null) }

    fun injectTheme(webView: WebView) {
        val js = "window.__setDarkMode && window.__setDarkMode(${darkRef.value})"
        webView.evaluateJavascript(js, null)
        appliedDark.value = darkRef.value
    }

    AndroidView(
        modifier = modifier
            .fillMaxSize()
            // 底部预留胶囊空间,网页滚到底时最后内容不被悬浮导航遮住
            .padding(bottom = bottomPadding),
        factory = { context ->
            WebView(context).apply {
                // 透明背景,与入口页背景一致(HTML 自身有渐变背景,会铺满内容)
                setBackgroundColor(Color.TRANSPARENT)
                isVerticalScrollBarEnabled = false
                overScrollMode = View.OVER_SCROLL_NEVER

                settings.apply {
                    javaScriptEnabled = true              // 入场动画 + 主题桥接
                    domStorageEnabled = true
                    // 本地 asset 加载,不允许访问其他 file,收紧安全面
                    allowFileAccess = true
                    allowContentAccess = false
                    @Suppress("DEPRECATION")
                    allowFileAccessFromFileURLs = false
                    @Suppress("DEPRECATION")
                    allowUniversalAccessFromFileURLs = false
                    cacheMode = WebSettings.LOAD_NO_CACHE
                    // 字体不跟随系统设置缩放,固定 100%,保证 MiSans 排版稳定
                    textZoom = 100
                    // 关闭所有缩放手势/控件,避免页面被双指放大挤压布局
                    setSupportZoom(false)
                    setBuiltInZoomControls(false)
                    setDisplayZoomControls(false)
                }

                webViewClient = object : WebViewClient() {
                    override fun onPageFinished(view: WebView?, url: String?) {
                        super.onPageFinished(view, url)
                        // 页面加载完成后注入当前主题(此时 __setDarkMode 已定义)
                        view?.let { injectTheme(it) }
                    }
                }
                loadUrl("file:///android_asset/home.html")
            }
        },
        update = { webView ->
            // 切回主页时若被系统回收重建,确保内容仍在
            if (webView.url == null) {
                webView.loadUrl("file:///android_asset/home.html")
            } else if (appliedDark.value != darkRef.value) {
                // 用户在设置页切换主题后,同步刷新网页配色
                injectTheme(webView)
            }
        }
    )
}
