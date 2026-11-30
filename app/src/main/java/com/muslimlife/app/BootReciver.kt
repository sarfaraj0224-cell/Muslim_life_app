package com.muslimlife.app

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.app.AlarmManager
import android.app.PendingIntent
import java.util.Calendar
import java.text.SimpleDateFormat
import java.util.Locale
import java.util.Date
import com.batoulapps.adhan.CalculationMethod
import com.batoulapps.adhan.Coordinates
import com.batoulapps.adhan.Madhab
import com.batoulapps.adhan.PrayerTimes
import com.batoulapps.adhan.data.DateComponents

class BootReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent?) {
        if (intent?.action == Intent.ACTION_BOOT_COMPLETED || intent?.action == "android.intent.action.QUICKBOOT_POWERON") {
            rescheduleAllPrayers(context)
        }
    }

    companion object {
        fun rescheduleAllPrayers(context: Context) {
            try {
                val prefs = context.getSharedPreferences("muslim_life", Context.MODE_PRIVATE)
                val city = prefs.getString("city", "समस्तीपुर, बिहार") ?: "समस्तीपुर, बिहार"
                val latText = prefs.getString("latitude", "25.86") ?: "25.86"
                val lonText = prefs.getString("longitude", "85.78") ?: "85.78"
                val lat = latText.toDoubleOrNull() ?: 25.86
                val lon = lonText.toDoubleOrNull() ?: 85.78

                // FIX: "method" ki jagah "calculation_method" kar diya
                val method = prefs.getString(
                    "calculation_method",
                    "MUSLIM_WORLD_LEAGUE"
                ) ?: "MUSLIM_WORLD_LEAGUE"

                // FIX: "SHAFI" ki jagah "HANAFI" kar diya
                val madhab = prefs.getString(
                    "madhab",
                    "HANAFI"
                ) ?: "HANAFI"

                val manual = prefs.getBoolean("manual_mode", false)

                val prayerTimesList: List<Pair<String, String>> = if (manual) {
                    listOf(
                        "फ़ज्र" to (prefs.getString("manual_fajr", "") ?: ""),
                        "ज़ुहर" to (prefs.getString("manual_dhuhr", "") ?: ""),
                        "अस्र" to (prefs.getString("manual_asr", "") ?: ""),
                        "मग़रिब" to (prefs.getString("manual_maghrib", "") ?: ""),
                        "ईशा" to (prefs.getString("manual_isha", "") ?: "")
                    )
                } else {
                    val coordinates = Coordinates(lat, lon)
                    val date = DateComponents.from(Date())
                    val params = when (method) {
                        "EGYPTIAN" -> CalculationMethod.EGYPTIAN.parameters
                        "KARACHI" -> CalculationMethod.KARACHI.parameters
                        "UMM_AL_QURA" -> CalculationMethod.UMM_AL_QURA.parameters
                        "DUBAI" -> CalculationMethod.DUBAI.parameters
                        "QATAR" -> CalculationMethod.QATAR.parameters
                        "KUWAIT" -> CalculationMethod.KUWAIT.parameters
                        "SINGAPORE" -> CalculationMethod.SINGAPORE.parameters
                        "NORTH_AMERICA" -> CalculationMethod.NORTH_AMERICA.parameters
                        else -> CalculationMethod.MUSLIM_WORLD_LEAGUE.parameters
                    }
                    params.madhab = if (madhab == "HANAFI") Madhab.HANAFI else Madhab.SHAFI
                    val times = PrayerTimes(coordinates, date, params)
                    val fmt = SimpleDateFormat("hh:mm a", Locale.getDefault())
                    listOf(
                        "फ़ज्र" to fmt.format(times.fajr),
                        "ज़ुहर" to fmt.format(times.dhuhr),
                        "अस्र" to fmt.format(times.asr),
                        "मग़रिब" to fmt.format(times.maghrib),
                        "ईशा" to fmt.format(times.isha)
                    )
                }

                prayerTimesList.forEach { prayer ->
                    if (prayer.second.isNotBlank()) {
                        PrayerReminderScheduler.schedule(
                            context = context,
                            prayerName = prayer.first,
                            prayerTime = prayer.second
                        )
                    }
                }
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }
}
