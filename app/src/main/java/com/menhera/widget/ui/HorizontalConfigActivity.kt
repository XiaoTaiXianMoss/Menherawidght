package com.menhera.widget.ui

/**
 * 横置「时间 + 表情」小组件首次添加到桌面时的配置入口。
 * 由 appwidget_info 的 android:configure 拉起,带时间行,故 forcedIsTime() = true。
 * 见 [TimeConfigActivity] 的说明。
 */
class HorizontalConfigActivity : ConfigActivity() {
    override fun forcedIsTime(): Boolean = true
}
