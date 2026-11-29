package com.muslimlife.app

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import java.util.Calendar

class PrayerNotificationReceiver : BroadcastReceiver() {

    override fun onReceive(context: Context, intent: Intent) {

        val prayerName =
            intent.getStringExtra("prayer_name") ?: "नमाज़"

        // नमाज़ का Notification दिखाएँ
        showPrayerNotification(context, prayerName)

        val prefs = context.getSharedPreferences(
            "muslim_life",
            Context.MODE_PRIVATE
        )

        val manualMode = prefs.getBoolean("manual_mode", false)

        // अगले दिन की तारीख
        val tomorrow = Calendar.getInstance().apply {
            add(Calendar.DAY_OF_YEAR, 1)
        }.time

        if (manualMode) {

            // Manual Mode में सेव किया गया समय
            val manualTimes = mapOf(
                "फ़ज्र" to (prefs.getString("manual_fajr", "") ?: ""),
                "ज़ुहर" to (prefs.getString("manual_dhuhr", "") ?: ""),
                "अस्र" to (prefs.getString("manual_asr", "") ?: ""),
                "मग़रिब" to (prefs.getString("manual_maghrib", "") ?: ""),
                "ईशा" to (prefs.getString("manual_isha", "") ?: "")
            )

            val nextTime = manualTimes[prayerName]

            if (!nextTime.isNullOrBlank()) {
                PrayerReminderScheduler.schedule(
                    context = context,
                    prayerName = prayerName,
                    prayerTime = nextTime,
                    targetDate = tomorrow
                )
            }

        } else {

            // Automatic Mode: सेव की गई Location
            val lat = prefs.getString("latitude", "25.86")
                ?.toDoubleOrNull() ?: 25.86

            val lon = prefs.getString("longitude", "85.85")
                ?.toDoubleOrNull() ?: 85.85

            // सेव किया गया Calculation Method
            val method = prefs.getString(
                "calculation_method",
                "MUSLIM_WORLD_LEAGUE"
            ) ?: "MUSLIM_WORLD_LEAGUE"

            // सेव किया गया Madhab
            val madhab = prefs.getString(
                "madhab",
                "HANAFI"
            ) ?: "HANAFI"

            // अगले दिन के नमाज़ समय निकालें
            val tomorrowRows = calculatePrayerRows(
                lat = lat,
                lon = lon,
                method = method,
                madhab = madhab,
                targetDate = tomorrow
            )

            val nextTime = tomorrowRows
                .find { it.first == prayerName }
                ?.second

            if (!nextTime.isNullOrBlank() &&
                nextTime != "जाँच आवश्यक" &&
                nextTime != "—"
            ) {
                PrayerReminderScheduler.schedule(
                    context = context,
                    prayerName = prayerName,
                    prayerTime = nextTime,
                    targetDate = tomorrow
                )
            }
        }
    }
}
