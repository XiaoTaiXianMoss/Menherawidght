package com.menhera.widget.ui.entry

import android.content.Context
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.emptyPreferences
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import java.io.IOException
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map

/**
 * 入口页自有偏好(独立 DataStore 文件 entry_prefs)。
 *
 * 与小组件配置存储 menhera_widget_prefs 完全隔离:
 * 不共用文件、不共用任何 key,原有 widget 数据层零改动。
 */
private val Context.entryDataStore by preferencesDataStore(name = "entry_prefs")

class EntryPreferences(private val context: Context) {

    companion object {
        /** 深色模式:0=跟随系统,1=浅色,2=深色 */
        const val THEME_FOLLOW_SYSTEM = 0
        const val THEME_LIGHT = 1
        const val THEME_DARK = 2
    }

    private val keyThemeMode = intPreferencesKey("theme_mode")
    private val keyShowNavLabel = booleanPreferencesKey("show_nav_label")
    // 液态玻璃栏可调节样式(共用一套百分比,横竖栏按各自基准换算)
    private val keyNavLength = intPreferencesKey("nav_length_pct")
    private val keyNavWidth = intPreferencesKey("nav_width_pct")
    private val keyNavHeight = intPreferencesKey("nav_height_pct")
    private val keyNavSize = intPreferencesKey("nav_size_pct")
    private val keyNavAlpha = intPreferencesKey("nav_alpha_pct")
    private val keyNavAutoScale = booleanPreferencesKey("nav_auto_scale")

    val themeMode: Flow<Int> = context.entryDataStore.data
        .catch { e -> if (e is IOException) emit(emptyPreferences()) else throw e }
        .map { it[keyThemeMode] ?: THEME_FOLLOW_SYSTEM }

    /** 液态玻璃导航栏是否显示按钮文字:默认开启。 */
    val showNavLabel: Flow<Boolean> = context.entryDataStore.data
        .catch { e -> if (e is IOException) emit(emptyPreferences()) else throw e }
        .map { it[keyShowNavLabel] ?: true }

    /** 液态玻璃栏完整样式:4 个百分比 + 文字开关 + 随屏缩放开关。 */
    val navStyle: Flow<NavBarStyle> = context.entryDataStore.data
        .catch { e -> if (e is IOException) emit(emptyPreferences()) else throw e }
        .map { p ->
            NavBarStyle(
                lengthPct = p[keyNavLength] ?: NavBarStyle.DEFAULT.lengthPct,
                widthPct = p[keyNavWidth] ?: NavBarStyle.DEFAULT.widthPct,
                heightPct = p[keyNavHeight] ?: NavBarStyle.DEFAULT.heightPct,
                sizePct = p[keyNavSize] ?: NavBarStyle.DEFAULT.sizePct,
                alphaPct = p[keyNavAlpha] ?: NavBarStyle.DEFAULT.alphaPct,
                showLabel = p[keyShowNavLabel] ?: NavBarStyle.DEFAULT.showLabel,
                autoScale = p[keyNavAutoScale] ?: NavBarStyle.DEFAULT.autoScale
            )
        }

    suspend fun setThemeMode(mode: Int) {
        try {
            context.entryDataStore.edit { it[keyThemeMode] = mode }
        } catch (_: IOException) {
            // 写入失败时静默保持当前值,入口页不因存储异常崩溃
        }
    }

    suspend fun setShowNavLabel(show: Boolean) {
        try {
            context.entryDataStore.edit { it[keyShowNavLabel] = show }
        } catch (_: IOException) {
            // 同上
        }
    }

    /** 一次写入完整液态玻璃栏样式(设置页调节后调用)。 */
    suspend fun setNavStyle(style: NavBarStyle) {
        try {
            context.entryDataStore.edit { p ->
                p[keyNavLength] = style.lengthPct
                p[keyNavWidth] = style.widthPct
                p[keyNavHeight] = style.heightPct
                p[keyNavSize] = style.sizePct
                p[keyNavAlpha] = style.alphaPct
                p[keyShowNavLabel] = style.showLabel
                p[keyNavAutoScale] = style.autoScale
            }
        } catch (_: IOException) {
            // 同上
        }
    }
}
