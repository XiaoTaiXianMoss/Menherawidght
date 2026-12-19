package com.menhera.widget.widget

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import com.menhera.widget.data.WidgetPreferencesRepository
import kotlinx.coroutines.runBlocking

/**
 * 开机 / 应用升级后重启走时与轮播闹钟(复刻 MenheraBootReceiver)。
 */
class BootReceiver : BroadcastReceiver() {

    override fun onReceive(context: Context, intent: Intent) {
        when (intent.action) {
            Intent.ACTION_BOOT_COMPLETED, Intent.ACTION_MY_PACKAGE_REPLACED -> {
                val provider = TimeWidgetProvider()
                provider.startTickAlarm(context)
                val cycleEnabled = runBlocking {
                    WidgetPreferencesRepository(context).isCycleEnabled()
                }
                if (cycleEnabled) provider.startCycleAlarm(context)
            }
        }
    }
}
