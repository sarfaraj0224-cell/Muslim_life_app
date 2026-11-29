package com.muslimlife.app

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent

class PrayerNotificationReceiver : BroadcastReceiver() {

    override fun onReceive(context: Context, intent: Intent) {
        val prayerName =
            intent.getStringExtra("prayer_name") ?: "नमाज़"

        val prayerTime =
            intent.getStringExtra("prayer_time")

        // नमाज़ का Notification दिखाएँ
        showPrayerNotification(context, prayerName)

        // उसी नमाज़ का अगले दिन का Reminder फिर schedule करें
        if (!prayerTime.isNullOrBlank()) {
            PrayerReminderScheduler.schedule(
                context,
                prayerName,
                prayerTime
            )
        }
    }
}
