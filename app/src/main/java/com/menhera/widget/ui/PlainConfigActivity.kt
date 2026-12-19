package com.menhera.widget.ui

/**
 * 「胡桃纯表情」小组件首次添加到桌面时的配置入口。
 * 见 [TimeConfigActivity] 的说明。
 */
class PlainConfigActivity : ConfigActivity() {
    override fun forcedIsTime(): Boolean = false
}
