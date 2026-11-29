package com.muslimlife.app

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent

class BootReceiver : BroadcastReceiver() {

    override fun onReceive(context: Context, intent: Intent) {

        if (intent.action != Intent.ACTION_BOOT_COMPLETED) return

        val prefs = context.getSharedPreferences(
            "prayer_settings",
            Context.MODE_PRIVATE
        )

        val manualMode = prefs.getBoolean("manual_mode", false)

        if (manualMode) {

            val prayers = listOf(
                "फ़ज्र" to prefs.getString("manual_fajr", "")!!,
                "ज़ुहर" to prefs.getString("manual_dhuhr", "")!!,
                "अस्र" to prefs.getString("manual_asr", "")!!,
                "मग़रिब" to prefs.getString("manual_maghrib", "")!!,
                "ईशा" to prefs.getString("manual_isha", "")!!
            )

            prayers.forEach { (name, time) ->
                if (time.isNotBlank()) {
                    PrayerReminderScheduler.schedule(
                        context,
                        name,
                        time
                    )
                }
            }
        }
    }
}
