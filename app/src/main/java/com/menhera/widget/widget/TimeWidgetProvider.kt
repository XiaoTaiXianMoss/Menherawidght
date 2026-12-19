package com.menhera.widget.widget

import com.menhera.widget.R

/** 胡桃时间版:表情 + 时间 + 日期行(复刻 MenheraTimeWidgetProvider)。 */
class TimeWidgetProvider : MenheraBaseWidgetProvider() {

    override fun getLayoutId(): Int = R.layout.widget_menhera_time

    override fun showTime(): Boolean = true
}
