package com.muslimlife.app

import android.app.AlarmManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.os.Build
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale

object PrayerReminderScheduler {

    fun schedule(
        context: Context,
        prayerName: String,
        prayerTime: String,
        targetDate: Date? = null
    ) {
        try {
            val format = SimpleDateFormat("hh:mm a", Locale.US)
            val parsed = format.parse(prayerTime) ?: return

            val calendar = Calendar.getInstance().apply {
                time = parsed

                val selectedDate = targetDate ?: Date()
                val dateCalendar = Calendar.getInstance().apply {
                    time = selectedDate
                }

                set(Calendar.YEAR, dateCalendar.get(Calendar.YEAR))
                set(Calendar.MONTH, dateCalendar.get(Calendar.MONTH))
                set(Calendar.DAY_OF_MONTH, dateCalendar.get(Calendar.DAY_OF_MONTH))
                set(Calendar.SECOND, 0)
                set(Calendar.MILLISECOND, 0)
            }

            // अगर targetDate नहीं दिया गया है, तो अगला आने वाला समय चुनें
            if (targetDate == null &&
                calendar.timeInMillis <= System.currentTimeMillis()
            ) {
                calendar.add(Calendar.DAY_OF_YEAR, 1)
            }

            val intent = Intent(
                context,
                PrayerNotificationReceiver::class.java
            ).apply {
                putExtra("prayer_name", prayerName)
                putExtra("prayer_time", prayerTime)
            }

            val pendingIntent = PendingIntent.getBroadcast(
                context,
                prayerName.hashCode(),
                intent,
                PendingIntent.FLAG_UPDATE_CURRENT or
                    PendingIntent.FLAG_IMMUTABLE
            )

            val alarmManager =
                context.getSystemService(Context.ALARM_SERVICE) as AlarmManager

            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S &&
                alarmManager.canScheduleExactAlarms()
            ) {
                alarmManager.setExactAndAllowWhileIdle(
                    AlarmManager.RTC_WAKEUP,
                    calendar.timeInMillis,
                    pendingIntent
                )
            } else {
                alarmManager.setAndAllowWhileIdle(
                    AlarmManager.RTC_WAKEUP,
                    calendar.timeInMillis,
                    pendingIntent
                )
            }

        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    fun cancel(context: Context, prayerName: String) {
        val intent = Intent(
            context,
            PrayerNotificationReceiver::class.java
        )

        val pendingIntent = PendingIntent.getBroadcast(
            context,
            prayerName.hashCode(),
            intent,
            PendingIntent.FLAG_UPDATE_CURRENT or
                PendingIntent.FLAG_IMMUTABLE
        )

        val alarmManager =
            context.getSystemService(Context.ALARM_SERVICE) as AlarmManager

        alarmManager.cancel(pendingIntent)
    }
}
