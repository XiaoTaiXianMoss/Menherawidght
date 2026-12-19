package com.menhera.widget.widget

import com.menhera.widget.R

/** 胡桃纯表情:仅表情,无时间行(复刻 MenheraPlainWidgetProvider)。 */
class PlainWidgetProvider : MenheraBaseWidgetProvider() {

    override fun getLayoutId(): Int = R.layout.widget_menhera_plain

    override fun showTime(): Boolean = false
}
