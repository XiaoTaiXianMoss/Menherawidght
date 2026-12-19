package com.menhera.widget.widget

import com.menhera.widget.R

/**
 * 横置「时间 + 表情」小组件(4×2 这一类横长布局):
 * 左侧时间/日期,右侧胡桃表情。复刻基类的走时、轮播、12/24、自适应字号等全部逻辑,
 * 仅布局为横向排列(左时间右表情),且带时间行。
 */
class HorizontalWidgetProvider : MenheraBaseWidgetProvider() {

    override fun getLayoutId(): Int = R.layout.widget_menhera_horizontal

    override fun showTime(): Boolean = true
}
