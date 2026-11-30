package com.muslimlife.app

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import android.app.NotificationChannel
import android.app.NotificationManager
import android.media.RingtoneManager
import android.media.AudioAttributes

class PrayerNotificationReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent?) {
        val prayerName = intent?.getStringExtra("prayer_name") ?: "नमाज़"
        showNotification(context, prayerName)
    }

    private fun showNotification(context: Context, prayerName: String) {
        try {
            // Channel banao agar nahi hai
            if (android.os.Build.VERSION.SDK_INT >= 26) {
                val soundUri = RingtoneManager.getDefaultUri(RingtoneManager.TYPE_ALARM)
                val audioAttributes = AudioAttributes.Builder()
                    .setUsage(AudioAttributes.USAGE_ALARM)
                    .setContentType(AudioAttributes.CONTENT_TYPE_SONIFICATION)
                    .build()
                val channel = NotificationChannel(
                    "prayer_alarm_v2",
                    "नमाज़ के अलार्म",
                    NotificationManager.IMPORTANCE_HIGH
                ).apply {
                    description = "नमाज़ के समय तेज़ आवाज़ वाला अलार्म"
                    setSound(soundUri, audioAttributes)
                    enableVibration(true)
                    vibrationPattern = longArrayOf(0, 1000, 500, 1000)
                }
                val manager = context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
                manager.createNotificationChannel(channel)
            }

            // FIX: Yahan bhi "method" ki jagah "calculation_method" kar diya
            val prefs = context.getSharedPreferences("muslim_life", Context.MODE_PRIVATE)
            val method = prefs.getString(
                "calculation_method",
                "MUSLIM_WORLD_LEAGUE"
            ) ?: "MUSLIM_WORLD_LEAGUE"

            val notification = NotificationCompat.Builder(context, "prayer_alarm_v2")
                .setSmallIcon(android.R.drawable.ic_lock_idle_alarm)
                .setContentTitle("नमाज़ का समय हो गया")
                .setContentText("$prayerName की नमाज़ का समय हो गया है।")
                .setPriority(NotificationCompat.PRIORITY_HIGH)
                .setAutoCancel(true)
                .build()

            NotificationManagerCompat.from(context).notify(prayerName.hashCode(), notification)
        } catch (e: SecurityException) {
            e.printStackTrace()
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }
}
