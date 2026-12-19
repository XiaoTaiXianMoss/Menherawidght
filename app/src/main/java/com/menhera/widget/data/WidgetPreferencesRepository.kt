package com.menhera.widget.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.emptyPreferences
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.longPreferencesKey
import androidx.datastore.preferences.core.stringSetPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.first

/**
 * DataStore 实例必须全局唯一(同一文件重复创建会抛 IllegalStateException),
 * 因此用顶层属性 + preferencesDataStore 委托,全 App 共享同一份单例。
 */
private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(
    name = "menhera_widget_prefs"
)

/**
 * 小组件配置仓库(DataStore Preferences 版)。
 *
 * Key 命名与原 smali 工程 WidgetPrefs 保持一致:
 *  - 按 widgetId 区分:idx_{id} / show_time_{id} / time_color_{id} / cfg_{id}
 *  - 全局:hour24 / cycle_on / cycle_min / click_rand / edit_btn_on / last_cycle_at
 *
 * Provider 的 onUpdate/onReceive 在主线程执行,这里所有方法均为 suspend,
 * Provider 侧统一用 runBlocking 包裹(读取量小,阻塞可忽略,语义与原版
 * SharedPreferences 同步读取一致)。读取异常一律回退默认值,保证小组件永不崩溃。
 */
class WidgetPreferencesRepository(private val context: Context) {

    companion object {
        /** 文字颜色常量,与原版一致:0=白字,1=黑字 */
        const val COLOR_WHITE = 0
        const val COLOR_BLACK = 1

        /** 轮播间隔默认值(分钟)与上限(24 小时),与原版一致。 */
        const val DEFAULT_CYCLE_MIN = 30
        const val MAX_CYCLE_MIN = 1440

        private val KEY_HOUR24 = booleanPreferencesKey("hour24")
        private val KEY_CYCLE_ON = booleanPreferencesKey("cycle_on")
        private val KEY_CYCLE_MIN = intPreferencesKey("cycle_min")
        private val KEY_CLICK_RAND = booleanPreferencesKey("click_rand")
        private val KEY_EDIT_BTN = booleanPreferencesKey("edit_btn_on")
        private val KEY_LAST_CYCLE_AT = longPreferencesKey("last_cycle_at")

        /** 配置页全局键:selected_emoji_id / background_color */
        private val KEY_SELECTED_EMOJI = intPreferencesKey("selected_emoji_id")
        private val KEY_BACKGROUND_COLOR = intPreferencesKey("background_color")

        /** 自定义表情文件名列表(存 app filesDir/custom_emoji/ 下的文件名,有序)。 */
        private val KEY_CUSTOM_EMOJIS = stringSetPreferencesKey("custom_emojis")

        private fun idxKey(widgetId: Int) = intPreferencesKey("idx_$widgetId")
        private fun showKey(widgetId: Int) = booleanPreferencesKey("show_time_$widgetId")
        private fun colorKey(widgetId: Int) = intPreferencesKey("time_color_$widgetId")
        private fun cfgKey(widgetId: Int) = booleanPreferencesKey("cfg_$widgetId")
    }

    /** 一次性读取全部偏好;异常时回退空集,保证小组件永不崩溃。 */
    private suspend fun snapshot(): Preferences =
        runCatching { context.dataStore.data.first() }
            .getOrDefault(emptyPreferences())

    // ---------- 读取 ----------

    /** 当前表情下标;越界或未设置时回退 0(与原版 getIndex 语义一致)。 */
    suspend fun getIndex(widgetId: Int, count: Int): Int {
        val saved = snapshot()[idxKey(widgetId)] ?: 0
        return if (count > 0 && saved in 0 until count) saved else 0
    }

    suspend fun getShowTime(widgetId: Int, default: Boolean = true): Boolean =
        snapshot()[showKey(widgetId)] ?: default

    suspend fun getTimeColor(widgetId: Int): Int =
        snapshot()[colorKey(widgetId)] ?: COLOR_WHITE

    suspend fun isConfigured(widgetId: Int): Boolean =
        snapshot()[cfgKey(widgetId)] ?: false

    suspend fun is24Hour(): Boolean = snapshot()[KEY_HOUR24] ?: true
    suspend fun isCycleEnabled(): Boolean = snapshot()[KEY_CYCLE_ON] ?: false
    suspend fun isRandom(): Boolean = snapshot()[KEY_CLICK_RAND] ?: false
    suspend fun isEditButtonEnabled(): Boolean = snapshot()[KEY_EDIT_BTN] ?: false

    suspend fun getCycleIntervalMin(): Int =
        snapshot()[KEY_CYCLE_MIN] ?: DEFAULT_CYCLE_MIN

    suspend fun getLastCycleAt(): Long = snapshot()[KEY_LAST_CYCLE_AT] ?: 0L

    // ---------- 配置页全局键(selected_emoji_id / background_color) ----------

    /** 配置页最近选定的表情下标;未设置时回退 0。 */
    suspend fun getSelectedEmojiId(): Int =
        snapshot()[KEY_SELECTED_EMOJI] ?: 0

    /** 小组件背景色(ARGB Int);0x00000000 表示透明(默认)。 */
    suspend fun getBackgroundColor(): Int =
        snapshot()[KEY_BACKGROUND_COLOR] ?: 0x00000000

    /** 自定义表情文件名列表(已按文件名排序,保证切换顺序稳定)。 */
    suspend fun getCustomEmojis(): List<String> =
        (snapshot()[KEY_CUSTOM_EMOJIS] ?: emptySet()).sorted()

    suspend fun setCustomEmojis(names: Set<String>) =
        edit { it[KEY_CUSTOM_EMOJIS] = names }

    // ---------- 写入 ----------

    suspend fun setIndex(widgetId: Int, index: Int) =
        edit { it[idxKey(widgetId)] = index }

    suspend fun setShowTime(widgetId: Int, value: Boolean) =
        edit { it[showKey(widgetId)] = value }

    suspend fun setTimeColor(widgetId: Int, color: Int) =
        edit { it[colorKey(widgetId)] = color }

    suspend fun setConfigured(widgetId: Int, value: Boolean) =
        edit { it[cfgKey(widgetId)] = value }

    suspend fun set24Hour(value: Boolean) = edit { it[KEY_HOUR24] = value }
    suspend fun setCycleEnabled(value: Boolean) = edit { it[KEY_CYCLE_ON] = value }
    suspend fun setRandom(value: Boolean) = edit { it[KEY_CLICK_RAND] = value }
    suspend fun setEditButtonEnabled(value: Boolean) = edit { it[KEY_EDIT_BTN] = value }
    suspend fun setCycleIntervalMin(value: Int) = edit { it[KEY_CYCLE_MIN] = value }
    suspend fun setLastCycleAt(timeMillis: Long) =
        edit { it[KEY_LAST_CYCLE_AT] = timeMillis }

    suspend fun setSelectedEmojiId(value: Int) = edit { it[KEY_SELECTED_EMOJI] = value }
    suspend fun setBackgroundColor(value: Int) = edit { it[KEY_BACKGROUND_COLOR] = value }

    private suspend fun edit(transform: (androidx.datastore.preferences.core.MutablePreferences) -> Unit) {
        runCatching { context.dataStore.edit(transform) }
    }
}
