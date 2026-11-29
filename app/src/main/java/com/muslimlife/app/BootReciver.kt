package com.muslimlife.app

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent

class BootReceiver : BroadcastReceiver() {

    override fun onReceive(context: Context, intent: Intent) {

        if (intent.action != Intent.ACTION_BOOT_COMPLETED) return

        val prefs = context.getSharedPreferences(
            "muslim_life",
            Context.MODE_PRIVATE
        )

        val manualMode = prefs.getBoolean("manual_mode", false)

        if (manualMode) {

            // Manual Mode: saved prayer times
            val prayers = listOf(
                "फ़ज्र" to (prefs.getString("manual_fajr", "") ?: ""),
                "ज़ुहर" to (prefs.getString("manual_dhuhr", "") ?: ""),
                "अस्र" to (prefs.getString("manual_asr", "") ?: ""),
                "मग़रिब" to (prefs.getString("manual_maghrib", "") ?: ""),
                "ईशा" to (prefs.getString("manual_isha", "") ?: "")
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

        } else {

            // Automatic Mode: calculate prayer times from saved location
            val lat = prefs.getString("latitude", "25.86")
                ?.toDoubleOrNull() ?: 25.86

            val lon = prefs.getString("longitude", "85.78")
                ?.toDoubleOrNull() ?: 85.78

            val method = prefs.getString(
                "method",
                "MUSLIM_WORLD_LEAGUE"
            ) ?: "MUSLIM_WORLD_LEAGUE"

            val madhab = prefs.getString(
                "madhab",
                "SHAFI"
            ) ?: "SHAFI"

            val prayerRows = calculatePrayerRows(
                lat = lat,
                lon = lon,
                method = method,
                madhab = madhab
            )

            val prayers = prayerRows.filter {
                it.first in listOf(
                    "फ़ज्र",
                    "ज़ुहर",
                    "अस्र",
                    "मग़रिब",
                    "ईशा"
                )
            }

            prayers.forEach { (name, time) ->
                if (time.isNotBlank() && time != "जाँच आवश्यक") {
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
