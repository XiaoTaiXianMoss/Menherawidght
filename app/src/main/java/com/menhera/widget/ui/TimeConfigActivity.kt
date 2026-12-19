package com.menhera.widget.ui

/**
 * 「胡桃时间版」小组件首次添加到桌面时,由系统(launcher)通过
 * appwidget_info 的 android:configure 直接拉起本 Activity。
 *
 * 它只是 ConfigActivity 的一个薄子类,唯一作用是让首次配置阶段
 * (此时 AppWidgetManager.getAppWidgetInfo 可能还查不到实例)
 * 也能正确知道当前是时间版小组件。
 */
class TimeConfigActivity : ConfigActivity() {
    override fun forcedIsTime(): Boolean = true
}
