package com.muslimlife.app
import android.Manifest
import androidx.compose.foundation.background
import android.location.Geocoder
import android.location.Location
import android.location.LocationListener
import android.os.Looper
import android.location.LocationManager
import android.content.pm.PackageManager
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.content.ContextCompat
import androidx.compose.foundation.BorderStroke
import android.os.Bundle
import android.app.AlarmManager
import android.app.PendingIntent
import android.content.Intent
import java.util.Calendar
import java.util.Date
import java.util.Locale
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.ui.graphics.Brush
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.unit.sp
import androidx.compose.ui.unit.dp
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.foundation.Image
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.batoulapps.adhan.CalculationMethod
import com.batoulapps.adhan.Coordinates
import com.batoulapps.adhan.data.DateComponents
import com.batoulapps.adhan.Madhab
import com.batoulapps.adhan.PrayerTimes
import java.text.SimpleDateFormat
import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager
import androidx.compose.runtime.*
import androidx.compose.foundation.border
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.text.style.TextAlign
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import kotlin.math.atan2
import kotlin.math.cos
import kotlin.math.sin


fun translateText(key: String, language: String): String {
    val translations = mapOf(
        "Home" to mapOf(
            "English" to "Home", "Hindi" to "होम", "Urdu" to "صفحہ اول",
            "Arabic" to "الرئيسية", "Bengali" to "হোম", "Indonesian" to "Beranda",
            "Turkish" to "Ana Sayfa", "Malay" to "Laman Utama", "French" to "Accueil"
        ),
        "Quran" to mapOf(
            "English" to "Quran", "Hindi" to "कुरआन", "Urdu" to "قرآن",
            "Arabic" to "القرآن", "Bengali" to "কুরআন", "Indonesian" to "Al-Qur'an",
            "Turkish" to "Kur'an", "Malay" to "Al-Quran", "French" to "Coran"
        ),
        "Tasbih" to mapOf(
            "English" to "Tasbih", "Hindi" to "तस्बीह", "Urdu" to "تسبیح",
            "Arabic" to "التسبيح", "Bengali" to "তাসবিহ", "Indonesian" to "Tasbih",
            "Turkish" to "Tesbih", "Malay" to "Tasbih", "French" to "Tasbih"
        ),
        "Settings" to mapOf(
            "English" to "Settings", "Hindi" to "सेटिंग्स", "Urdu" to "ترتیبات",
            "Arabic" to "الإعدادات", "Bengali" to "সেটিংস", "Indonesian" to "Pengaturan",
            "Turkish" to "Ayarlar", "Malay" to "Tetapan", "French" to "Paramètres"
        ),
        "Prayer Times" to mapOf(
            "English" to "Prayer Times", "Hindi" to "नमाज़ का समय", "Urdu" to "نماز کے اوقات",
            "Arabic" to "مواقيت الصلاة", "Bengali" to "নামাজের সময়", "Indonesian" to "Waktu Salat",
            "Turkish" to "Namaz Vakitleri", "Malay" to "Waktu Solat", "French" to "Heures de prière"
        ),
        "Language" to mapOf(
            "English" to "Language", "Hindi" to "भाषा", "Urdu" to "زبان",
            "Arabic" to "اللغة", "Bengali" to "ভাষা", "Indonesian" to "Bahasa",
            "Turkish" to "Dil", "Malay" to "Bahasa", "French" to "Langue"
        ),
        "Calculation method" to mapOf(
            "English" to "Calculation method", "Hindi" to "समय गणना विधि",
            "Urdu" to "حساب کا طریقہ", "Arabic" to "طريقة الحساب",
            "Bengali" to "গণনার পদ্ধতি", "Indonesian" to "Metode perhitungan",
            "Turkish" to "Hesaplama yöntemi", "Malay" to "Kaedah pengiraan",
            "French" to "Méthode de calcul"
        ),
        "Asr method" to mapOf(
            "English" to "Asr method", "Hindi" to "असर विधि", "Urdu" to "عصر کا طریقہ",
            "Arabic" to "طريقة العصر", "Bengali" to "আসরের পদ্ধতি",
            "Indonesian" to "Metode Asar", "Turkish" to "İkindi yöntemi",
            "Malay" to "Kaedah Asar", "French" to "Méthode Asr"
        ),
        "Save" to mapOf(
            "English" to "Save", "Hindi" to "सेव करें", "Urdu" to "محفوظ کریں",
            "Arabic" to "حفظ", "Bengali" to "সংরক্ষণ", "Indonesian" to "Simpan",
            "Turkish" to "Kaydet", "Malay" to "Simpan", "French" to "Enregistrer"
        ),
        "Assalamu Alaikum" to mapOf(
            "English" to "Assalamu Alaikum", "Hindi" to "अस्सलामु अलैकुम",
            "Urdu" to "السلام علیکم", "Arabic" to "السلام عليكم",
            "Bengali" to "আসসালামু আলাইকুম", "Indonesian" to "Assalamu Alaikum",
            "Turkish" to "Selamün Aleyküm", "Malay" to "Assalamualaikum",
            "French" to "Assalamu Alaikum"
        ),
        "Ishraq" to mapOf(
    "English" to "Ishraq",
    "Hindi" to "इशराक",
    "Urdu" to "اشراق",
    "Arabic" to "الإشراق",
    "Bengali" to "ইশরাক",
    "Indonesian" to "Isyraq",
    "Turkish" to "İşrak",
    "Malay" to "Isyraq",
    "French" to "Ishraq"
),

"Tahajjud" to mapOf(
    "English" to "Tahajjud",
    "Hindi" to "तहज्जुद",
    "Urdu" to "تہجد",
    "Arabic" to "تهجد",
    "Bengali" to "তাহাজ্জুদ",
    "Indonesian" to "Tahajud",
    "Turkish" to "Teheccüd",
    "Malay" to "Tahajjud",
    "French" to "Tahajjud"
),
        "Location" to mapOf(
            "English" to "Location", "Hindi" to "स्थान", "Urdu" to "مقام",
            "Arabic" to "الموقع", "Bengali" to "অবস্থান", "Indonesian" to "Lokasi",
            "Turkish" to "Konum", "Malay" to "Lokasi", "French" to "Lieu"
        ),
        "Next Prayer" to mapOf(
            "English" to "Next Prayer", "Hindi" to "अगली नमाज़",
            "Urdu" to "اگلی نماز", "Arabic" to "الصلاة القادمة",
            "Bengali" to "পরবর্তী নামাজ", "Indonesian" to "Salat berikutnya",
            "Turkish" to "Sonraki Namaz", "Malay" to "Solat Seterusnya",
            "French" to "Prochaine prière"
        ),
        "Automatic" to mapOf(
            "English" to "Automatic", "Hindi" to "ऑटोमैटिक",
            "Urdu" to "خودکار", "Arabic" to "تلقائي",
            "Bengali" to "স্বয়ংক্রিয়", "Indonesian" to "Otomatis",
            "Turkish" to "Otomatik", "Malay" to "Automatik",
            "French" to "Automatique"
        ),
        "Manual" to mapOf(
            "English" to "Manual", "Hindi" to "मैनुअल",
            "Urdu" to "دستی", "Arabic" to "يدوي",
            "Bengali" to "ম্যানুয়াল", "Indonesian" to "Manual",
            "Turkish" to "Manuel", "Malay" to "Manual",
            "French" to "Manuel"
        ),
        "Save Location" to mapOf(
            "English" to "Save Location", "Hindi" to "स्थान सेव करें",
            "Urdu" to "مقام محفوظ کریں", "Arabic" to "حفظ الموقع",
            "Bengali" to "অবস্থান সংরক্ষণ করুন", "Indonesian" to "Simpan lokasi",
            "Turkish" to "Konumu kaydet", "Malay" to "Simpan lokasi",
            "French" to "Enregistrer la position"
        ),
        "Notifications" to mapOf(
            "English" to "Notifications", "Hindi" to "सूचनाएँ",
            "Urdu" to "اطلاعات", "Arabic" to "الإشعارات",
            "Bengali" to "বিজ্ঞপ্তি", "Indonesian" to "Notifikasi",
            "Turkish" to "Bildirimler", "Malay" to "Notifikasi",
            "French" to "Notifications"
        ),
        "Notification ON" to mapOf(
    "English" to "Notifications ON - Alerts enabled",
    "Hindi" to "सूचनाएँ चालू - अलर्ट मिलेंगे",
    "Urdu" to "اطلاعات آن - الرٹ ملیں گے",
    "Arabic" to "الإشعارات مفعلة",
    "Bengali" to "বিজ্ঞপ্তি চালু",
    "Indonesian" to "Notifikasi aktif",
    "Turkish" to "Bildirimler açık",
    "Malay" to "Notifikasi aktif",
    "French" to "Notifications activées"
),

"Notification OFF" to mapOf(
    "English" to "Notifications OFF - Alerts disabled",
    "Hindi" to "सूचनाएँ बंद - अलर्ट नहीं मिलेंगे",
    "Urdu" to "اطلاعات بند - الرٹ نہیں ملیں گے",
    "Arabic" to "الإشعارات متوقفة",
    "Bengali" to "বিজ্ঞপ্তি বন্ধ",
    "Indonesian" to "Notifikasi nonaktif",
    "Turkish" to "Bildirimler kapalı",
    "Malay" to "Notifikasi dimatikan",
    "French" to "Notifications désactivées"
),
        "फ़ज्र" to mapOf(
            "English" to "Fajr", "Hindi" to "फ़ज्र", "Urdu" to "فجر",
            "Arabic" to "الفجر", "Bengali" to "ফজর", "Indonesian" to "Subuh",
            "Turkish" to "İmsak", "Malay" to "Subuh", "French" to "Fajr"
        ),
        "ज़ुहर" to mapOf(
            "English" to "Dhuhr", "Hindi" to "ज़ुहर", "Urdu" to "ظہر",
            "Arabic" to "الظهر", "Bengali" to "যোহর", "Indonesian" to "Zuhur",
            "Turkish" to "Öğle", "Malay" to "Zohor", "French" to "Dhuhr"
        ),
        "अस्र" to mapOf(
            "English" to "Asr", "Hindi" to "अस्र", "Urdu" to "عصر",
            "Arabic" to "العصر", "Bengali" to "আসর", "Indonesian" to "Asar",
            "Turkish" to "İkindi", "Malay" to "Asar", "French" to "Asr"
        ),
        "मग़रिब" to mapOf(
            "English" to "Maghrib", "Hindi" to "मग़रिब", "Urdu" to "مغرب",
            "Arabic" to "المغرب", "Bengali" to "মাগরিব", "Indonesian" to "Maghrib",
            "Turkish" to "Akşam", "Malay" to "Maghrib", "French" to "Maghrib"
        ),
        "ईशा" to mapOf(
            "English" to "Isha", "Hindi" to "ईशा", "Urdu" to "عشاء",
            "Arabic" to "العشاء", "Bengali" to "ইশা", "Indonesian" to "Isya",
            "Turkish" to "Yatsı", "Malay" to "Isyak", "French" to "Isha"
        ),
        "सूर्योदय" to mapOf(
            "English" to "Sunrise", "Hindi" to "सूर्योदय", "Urdu" to "طلوع آفتاب",
            "Arabic" to "الشروق", "Bengali" to "সূর্যোদয়",
            "Indonesian" to "Matahari terbit", "Turkish" to "Güneş doğuşu",
            "Malay" to "Matahari terbit", "French" to "Lever du soleil"
        )
    )
    return translations[key]?.get(language) ?: key
}


class MainActivity : ComponentActivity() {
     override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val prefs = getSharedPreferences("muslim_life", MODE_PRIVATE)
        setContent {
        MuslimLifeApp(
                savedCount = prefs.getInt("tasbih_count", 0),
                savedLat = prefs.getString("latitude", "25.86") ?: "25.86",
                savedLon = prefs.getString("longitude", "85.78") ?: "85.78",
                savedCity = prefs.getString("city", "समस्तीपुर, बिहार") ?: "समस्तीपुर, बिहार",
                savedManual = prefs.getBoolean("manual_mode", false),
                savedManualTimes = listOf(
                    prefs.getString("manual_fajr", "") ?: "",
                    prefs.getString("manual_dhuhr", "") ?: "",
                    prefs.getString("manual_asr", "") ?: "",
                    prefs.getString("manual_maghrib", "") ?: "",
                    prefs.getString("manual_isha", "") ?: ""
                ),
                onSaveCount = { prefs.edit().putInt("tasbih_count", it).apply() },
                onSaveSettings = { newCity, newLat, newLon ->
                    prefs.edit().putString("city", newCity).putString("latitude", newLat).putString("longitude", newLon).apply()
                },
                onSaveManual = { enabled, times ->
                    prefs.edit().putBoolean("manual_mode", enabled).putString("manual_fajr", times[0]).putString("manual_dhuhr", times[1]).putString("manual_asr", times[2]).putString("manual_maghrib", times[3]).putString("manual_isha", times[4]).apply()
                }
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MuslimLifeApp(
    savedCount: Int, savedLat: String, savedLon: String, savedCity: String,
    savedManual: Boolean, savedManualTimes: List<String>,
    onSaveCount: (Int) -> Unit, onSaveSettings: (String, String, String) -> Unit,
    onSaveManual: (Boolean, List<String>) -> Unit
) {
    var page by remember { mutableStateOf("Home") }
    val backgroundImages = listOf(R.drawable.bg_makkah, R.drawable.bg_madinah, R.drawable.bg_crescent, R.drawable.bg_sunset_mosque, R.drawable.bg_moonlit_mosque, R.drawable.bg_green_mountains, R.drawable.bg_golden_mosque, R.drawable.bg_mountain_mosque, R.drawable.bg_lantern_pattern, R.drawable.bg_rainy_mosque)
    var currentBackground by remember { mutableIntStateOf(backgroundImages.first()) }
    LaunchedEffect(Unit) { currentBackground = backgroundImages.random() }
    var count by remember { mutableIntStateOf(savedCount) }
    var goal by remember { mutableIntStateOf(33) }
    var city by remember { mutableStateOf(savedCity) }
    val savedLanguage = androidx.compose.ui.platform.LocalContext.current.getSharedPreferences("muslim_life", android.content.Context.MODE_PRIVATE).getString("app_language", "English") ?: "English"
    var selectedLanguage by remember { mutableStateOf(savedLanguage) }
    val supportedLanguages = listOf("English","Hindi","Urdu","Arabic","Bengali","Indonesian","Turkish","Malay","French")
    var citySearchQuery by remember { mutableStateOf("") }
    var cityResults by remember { mutableStateOf<List<android.location.Address>>(emptyList()) }
    var latText by remember { mutableStateOf(savedLat) }
    var lonText by remember { mutableStateOf(savedLon) }
    var gpsMessage by remember { mutableStateOf("") }
    fun updateLocation(newCity: String, newLat: String, newLon: String) { city = newCity; latText = newLat; lonText = newLon; onSaveSettings(newCity, newLat, newLon) }
    val context = androidx.compose.ui.platform.LocalContext.current
    LaunchedEffect(Unit) { createPrayerNotificationChannel(context) }
    val notificationPermissionLauncher = rememberLauncherForActivityResult(ActivityResultContracts.RequestPermission()) { granted -> gpsMessage = if (granted) "Notification अनुमति मिल गई ✅" else "Notification अनुमति नहीं मिली" }
    fun getGpsLocation(): Boolean {
        val locationManager = context.getSystemService(Context.LOCATION_SERVICE) as LocationManager
        try {
            val location = locationManager.getLastKnownLocation(LocationManager.GPS_PROVIDER) ?: locationManager.getLastKnownLocation(LocationManager.NETWORK_PROVIDER)
            if (location != null) {
                latText = location.latitude.toString(); lonText = location.longitude.toString()
                val geocoder = Geocoder(context, Locale.getDefault())
                val address = try { geocoder.getFromLocation(location.latitude, location.longitude, 1)?.firstOrNull() } catch (e: Exception) { null }
                city = address?.locality ?: address?.subAdminArea ?: address?.adminArea ?: "GPS Location"
                updateLocation(city, latText, lonText); gpsMessage = "आपकी लोकेशन सफलतापूर्वक मिल गई"; return true
            } else {
                gpsMessage = "Live location खोज रहे हैं..."
                val listener = object : LocationListener {
                    override fun onLocationChanged(location: Location) {
                        latText = location.latitude.toString(); lonText = location.longitude.toString()
                        val address = try { Geocoder(context, Locale.getDefault()).getFromLocation(location.latitude, location.longitude, 1)?.firstOrNull() } catch (e: Exception) { null }
                        city = address?.locality ?: address?.subAdminArea ?: address?.adminArea ?: "GPS Location"
                        onSaveSettings(city, latText, lonText); gpsMessage = "Live location सफलतापूर्वक मिली"; locationManager.removeUpdates(this)
                    }
                }
                locationManager.requestSingleUpdate(LocationManager.NETWORK_PROVIDER, listener, Looper.getMainLooper())
            }
        } catch (e: SecurityException) { gpsMessage = "Location Permission जरूरी है" }
        return false
    }
    val locationPermissionLauncher = rememberLauncherForActivityResult(ActivityResultContracts.RequestMultiplePermissions()) { permissions ->
        val granted = permissions[Manifest.permission.ACCESS_FINE_LOCATION] == true || permissions[Manifest.permission.ACCESS_COARSE_LOCATION] == true
        if (granted) { gpsMessage = "Location permission मिल गई"; getGpsLocation() } else { gpsMessage = "Location permission नहीं मिली" }
    }
    val prefs = context.getSharedPreferences("muslim_life", Context.MODE_PRIVATE)
    var method by remember { mutableStateOf(prefs.getString("calculation_method", "MUSLIM_WORLD_LEAGUE") ?: "MUSLIM_WORLD_LEAGUE") }
    var madhab by remember { mutableStateOf(prefs.getString("madhab", "HANAFI") ?: "HANAFI") }
    var manual by remember { mutableStateOf(savedManual) }
    var notificationsEnabled by remember { mutableStateOf(prefs.getBoolean("notifications_enabled", true)) }
    var manualFajr by remember { mutableStateOf(savedManualTimes.getOrElse(0) { "" }) }
    var manualDhuhr by remember { mutableStateOf(savedManualTimes.getOrElse(1) { "" }) }
    var manualAsr by remember { mutableStateOf(savedManualTimes.getOrElse(2) { "" }) }
    var manualMaghrib by remember { mutableStateOf(savedManualTimes.getOrElse(3) { "" }) }
    var manualIsha by remember { mutableStateOf(savedManualTimes.getOrElse(4) { "" }) }
    // Tahajjud - Auto / Manual
var tahajjudManual by remember {
    mutableStateOf(prefs.getBoolean("tahajjud_manual", false))
}
var manualTahajjud by remember {
    mutableStateOf(prefs.getString("manual_tahajjud", "") ?: "")
}
    // Jamaat - Auto / Manual
var jamaatManual by remember { mutableStateOf(prefs.getBoolean("jamaat_manual", false)) }
var jamaatFajr by remember { mutableStateOf(prefs.getString("jamaat_fajr", "") ?: "") }
var jamaatDhuhr by remember { mutableStateOf(prefs.getString("jamaat_dhuhr", "") ?: "") }
var jamaatAsr by remember { mutableStateOf(prefs.getString("jamaat_asr", "") ?: "") }
var jamaatMaghrib by remember { mutableStateOf(prefs.getString("jamaat_maghrib", "") ?: "") }
var jamaatIsha by remember { mutableStateOf(prefs.getString("jamaat_isha", "") ?: "") }
    val lat = latText.toDoubleOrNull()
    val lon = lonText.toDoubleOrNull()
    val validLocation = lat != null && lon != null && lat in -90.0..90.0 && lon in -180.0..180.0
   val automaticTimes = remember(lat, lon, method, madhab) {
    if (validLocation)
        calculatePrayerRows(lat!!, lon!!, method, madhab)
    else
        emptyList()
}

val prayerRows = if (manual) {
    listOf(
        "फ़ज्र" to manualFajr,
        "ज़ुहर" to manualDhuhr,
        "अस्र" to manualAsr,
        "मग़रिब" to manualMaghrib,
        "ईशा" to manualIsha
    )
} else {
    automaticTimes
}

// Ishraq time
val ishraq = if (validLocation) {
    automaticTimes.find { it.first == "सूर्योदय" }
        ?.second?.let { addMinutes(it, 15) } ?: "—"
} else {
    "Location उपलब्ध नहीं"
}

// Tahajjud Automatic Time
val automaticTahajjud = if (validLocation) {
    calculateTahajjud(lat!!, lon!!, method, madhab)
} else {
    "Location उपलब्ध नहीं"
}

// Tahajjud Auto / Manual
val tahajjud = if (tahajjudManual && manualTahajjud.isNotBlank()) {
    manualTahajjud
} else {
    automaticTahajjud
}

// Ishraq, Tahajjud and 5 Prayer Reminders
LaunchedEffect(
    prayerRows,
    manual,
    city,
    latText,
    lonText,
    notificationsEnabled,
    ishraq,
    tahajjud
) {
    val prayerNames = listOf(
        "फ़ज्र", "ज़ुहर", "अस्र", "मग़रिब", "ईशा",
        "Ishraq", "Tahajjud"
    )

    prayerNames.forEach { name ->
        PrayerReminderScheduler.cancel(context, name)
    }

    if (!notificationsEnabled) return@LaunchedEffect

    // 5 Farz Namaz Reminders
    prayerRows
        .filter {
            it.first in listOf(
                "फ़ज्र", "ज़ुहर", "अस्र", "मग़रिब", "ईशा"
            )
        }
        .forEach { prayer ->
            if (prayer.second.isNotBlank()) {
                PrayerReminderScheduler.schedule(
                    context = context,
                    prayerName = prayer.first,
                    prayerTime = prayer.second
                )
            }
        }

    // Ishraq Reminder
    if (ishraq.isNotBlank() &&
        ishraq != "—" &&
        !ishraq.contains("Location")
    ) {
        PrayerReminderScheduler.schedule(
            context = context,
            prayerName = "Ishraq",
            prayerTime = ishraq
        )
    }

    // Tahajjud Reminder
    if (tahajjud.isNotBlank() &&
        tahajjud != "—" &&
        !tahajjud.contains("Location")
    ) {
        PrayerReminderScheduler.schedule(
            context = context,
            prayerName = "Tahajjud",
            prayerTime = tahajjud
        )
    }
}

val nextPrayer = if (manual) {
    nextPrayerFromManual(prayerRows)
} else {
    nextPrayerFromRows(prayerRows)
}

val qibla = if (validLocation) {
    qiblaBearing(lat!!, lon!!)
} else {
    null
}
    MaterialTheme(colorScheme = lightColorScheme(primary = Color(0xFF176B50))) {
        Scaffold(
            containerColor = Color.Transparent,
            topBar = {
                TopAppBar(colors = TopAppBarDefaults.topAppBarColors(containerColor = Color(0xFF0B3D2E), titleContentColor = Color.White),
                    title = { Column { Text("Noor-e-Zindagi", fontWeight = FontWeight.Bold, color = Color.White); Text("आपकी इबादत का साथी", style = MaterialTheme.typography.labelSmall, color = Color.White) } })
            },
            bottomBar = {
                NavigationBar(containerColor = Color(0xFF0B3D2E), contentColor = Color.White) {
                    listOf("Home", "Quran", "Tasbih", "Ramadan", "More").forEach { item ->
                        val translatedLabel = when (item) {
                            "Home" -> translateText("Home", selectedLanguage)
                            "Quran" -> translateText("Quran", selectedLanguage)
                            "Tasbih" -> translateText("Tasbih", selectedLanguage)
                            "Ramadan" -> when (selectedLanguage) { "Hindi" -> "रमज़ान"; "Urdu" -> "رمضان"; "Arabic" -> "رمضان"; "Bengali" -> "রমজান"; "Turkish" -> "Ramazan"; else -> "Ramadan" }
                            "More" -> when (selectedLanguage) { "Hindi" -> "और"; "Urdu" -> "مزید"; "Arabic" -> "المزيد"; "Bengali" -> "আরও"; "Turkish" -> "Daha Fazla"; "French" -> "Plus"; else -> "More" }
                            else -> item
                        }
                        NavigationBarItem(selected = page == item,
                            colors = NavigationBarItemDefaults.colors(selectedIconColor = Color(0xFFD4AF37), selectedTextColor = Color(0xFFD4AF37), unselectedIconColor = Color.White, unselectedTextColor = Color.White, indicatorColor = Color(0xFF176B50)),
                            onClick = { page = item },
                            icon = { Icon(when (item) { "Home" -> Icons.Default.Home; "Quran" -> Icons.Default.MenuBook; "Tasbih" -> Icons.Default.Fingerprint; "Ramadan" -> Icons.Default.NightsStay; else -> Icons.Default.Explore }, contentDescription = translatedLabel) },
                            label = { Text(translatedLabel) })
                    }
                }
            }
        ) { padding ->
            Box(Modifier.fillMaxSize()) {
                Image(painter = painterResource(currentBackground), contentDescription = "Islamic background", modifier = Modifier.fillMaxSize(), contentScale = ContentScale.Crop)
                Column(Modifier.fillMaxSize().padding(padding).verticalScroll(rememberScrollState()).padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    when (page) {
                       "Home" -> {
    Card(
        colors = CardDefaults.cardColors(containerColor = Color(0xCC0B3D2E), contentColor = Color.White),
        border = BorderStroke(1.dp, Color(0xFFD4AF37)),
        modifier = Modifier.fillMaxWidth()
    ) {
      Column(Modifier.fillMaxWidth().padding(16.dp)) {
    Text(
        translateText("Assalamu Alaikum", selectedLanguage),
        style = MaterialTheme.typography.headlineSmall,
        fontWeight = FontWeight.Bold,
        color = Color.White
    )

    Spacer(modifier = Modifier.height(4.dp))

    Text(
        "📍 ${translateText("Location", selectedLanguage)}: $city",
        style = MaterialTheme.typography.titleMedium,
        fontWeight = FontWeight.SemiBold,
        color = Color(0xFFD4AF37)
    )
            Text(
                SimpleDateFormat("EEEE, dd MMMM yyyy", Locale.getDefault()).format(Date()),
                style = MaterialTheme.typography.bodyMedium,
                color = Color.White
            )
        }
    }
                            Card(colors = CardDefaults.cardColors(containerColor = Color(0xCC0B3D2E), contentColor = Color.White), border = BorderStroke(1.dp, Color(0xFFD4AF37))) {
                                Column(Modifier.fillMaxWidth().padding(16.dp)) {
                                    Text("नमाज़ के समय", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                                    Text("स्थान: $city")
                                    // FIX 2: Yahan daal diya - ab sahi jagah hai
                                    Text(text = if (manual) "नमाज़ का समय: Manual" else "नमाज़ का समय: Automatic", color = if (manual) Color.Red else Color.Green)
                                    if (prayerRows.isEmpty()) { Text("समय निकालने के लिए More में स्थान जाँचें।") } else { prayerRows.forEach { PrayerRow(it.first, it.second.ifBlank { "सेट करें" }, selectedLanguage) } }
                                    Spacer(modifier = Modifier.height(8.dp))
Text("🕌 Jamaat ka Time", fontWeight = FontWeight.Bold, color = Color(0xFFD4AF37))
if (jamaatManual) {
    listOf("फ़ज्र" to jamaatFajr, "ज़ुहर" to jamaatDhuhr, "अस्र" to jamaatAsr, "मग़रिब" to jamaatMaghrib, "ईशा" to jamaatIsha).forEach { row ->
        Row(Modifier.fillMaxWidth().padding(vertical = 2.dp), horizontalArrangement = Arrangement.SpaceBetween) {
            Text("${row.first} Jamaat", color = Color.White)
            Text(row.second.ifBlank { "सेट करें" }, fontWeight = FontWeight.Bold, color = Color.White)
        }
    }
} else {
    prayerRows.forEach { row ->
        val gap = when(row.first) { "फ़ज्र" -> 20; "ज़ुहर" -> 15; "अस्र" -> 15; "मग़रिब" -> 5; "ईशा" -> 15; else -> 0 }
        if (gap > 0 && row.second.isNotBlank()) {
            Row(Modifier.fillMaxWidth().padding(vertical = 2.dp), horizontalArrangement = Arrangement.SpaceBetween) {
                Text("${row.first} Jamaat", color = Color.White)
                Text(addMinutes(row.second, gap), fontWeight = FontWeight.Bold, color = Color.White)
            }
        }
    }
}
// Ishraq Time
Row(
    Modifier.fillMaxWidth().padding(vertical = 4.dp),
    horizontalArrangement = Arrangement.SpaceBetween
) {
    Text(
        "🌅 ${translateText("Ishraq", selectedLanguage)}",
        color = Color.White
    )
    Text(
        ishraq,
        fontWeight = FontWeight.Bold,
        color = Color(0xFFD4AF37)
    )
}

// Tahajjud Time
Row(
    Modifier.fillMaxWidth().padding(vertical = 4.dp),
    horizontalArrangement = Arrangement.SpaceBetween
) {
    Text(
        "🌙 ${translateText("Tahajjud", selectedLanguage)}",
        color = Color.White
    )
    Text(
        tahajjud,
        fontWeight = FontWeight.Bold,
        color = Color(0xFFD4AF37)
    )
}

Button(onClick = {
    jamaatManual = !jamaatManual
    prefs.edit().putBoolean("jamaat_manual", jamaatManual).apply()
}, modifier = Modifier.fillMaxWidth()) {
    Text(if (jamaatManual) "Jamaat: Manual se Auto pe jao" else "Jamaat: Manual Time Likho")
}
if (jamaatManual) {
    TimeField("Fajr Jamaat", jamaatFajr) { jamaatFajr = it }
    TimeField("Zuhar Jamaat", jamaatDhuhr) { jamaatDhuhr = it }
    TimeField("Asr Jamaat", jamaatAsr) { jamaatAsr = it }
    TimeField("Maghrib Jamaat", jamaatMaghrib) { jamaatMaghrib = it }
    TimeField("Isha Jamaat", jamaatIsha) { jamaatIsha = it }
    Button(onClick = {
        prefs.edit().putString("jamaat_fajr", jamaatFajr).putString("jamaat_dhuhr", jamaatDhuhr).putString("jamaat_asr", jamaatAsr).putString("jamaat_maghrib", jamaatMaghrib).putString("jamaat_isha", jamaatIsha).apply()
        gpsMessage = "✅ Jamaat Time Save ho gaya"
    }, modifier = Modifier.fillMaxWidth()) { Text("💾 Jamaat Time Save Karo") }
}
                               HorizontalDivider()

Text(
    "${translateText("Next Prayer", selectedLanguage)}: $nextPrayer",
    fontWeight = FontWeight.Bold,
    color = Color(0xFFD4AF37)
)

// FIX: Kal ki Fajr ke liye bhi countdown dikhega
val nextRowForCountdown = when {
    nextPrayer.contains("फ़ज्र") ->
        prayerRows.firstOrNull { it.first == "फ़ज्र" }

    nextPrayer.contains("ज़ुहर") ->
        prayerRows.firstOrNull { it.first == "ज़ुहर" }

    nextPrayer.contains("अस्र") ->
        prayerRows.firstOrNull { it.first == "अस्र" }

    nextPrayer.contains("मग़रिब") ->
        prayerRows.firstOrNull { it.first == "मग़रिब" }

    nextPrayer.contains("ईशा") ->
        prayerRows.firstOrNull { it.first == "ईशा" }

    else ->
        prayerRows.firstOrNull { it.first == "फ़ज्र" }
}

if (nextRowForCountdown != null &&
    nextRowForCountdown.second.isNotBlank()
) {
    Spacer(modifier = Modifier.height(8.dp))

    PrayerCountdown(
        prayerName = nextRowForCountdown.first,
        prayerTime = nextRowForCountdown.second
    )
}

Text(
    if (manual)
        "${translateText("Manual", selectedLanguage)} समय चालू है।"
    else
        "${translateText("Automatic", selectedLanguage)} समय",
    color = Color.Gray
)

Text(
    "• स्थानीय मस्जिद के कैलेंडर से मिलान करें।",
    style = MaterialTheme.typography.bodySmall
)
                                }
                            }
                            Card(modifier = Modifier.fillMaxWidth()) {
    Row(
        modifier = Modifier.fillMaxWidth().padding(16.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column {
           Text(
    "🔔 ${translateText("Notifications", selectedLanguage)}",
    fontWeight = FontWeight.Bold
)

Text(
    if (notificationsEnabled)
        translateText("Notification ON", selectedLanguage)
    else
        translateText("Notification OFF", selectedLanguage),
    style = MaterialTheme.typography.bodySmall
)
        }
        Switch(
            checked = notificationsEnabled,
            onCheckedChange = {
                notificationsEnabled = it
                prefs.edit().putBoolean("notifications_enabled", it).apply()
                gpsMessage = if (it) "✅ Notification ON ho gaya" else "🔕 Notification OFF ho gaya"
                if (!it) {
                    listOf("फ़ज्र","ज़ुहर","अस्र","मग़रिब","ईशा").forEach { name -> PrayerReminderScheduler.cancel(context, name) }
                }
            }
        )
    }
}
                            Button(onClick = { if (android.os.Build.VERSION.SDK_INT >= 33) { notificationPermissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS) } else { gpsMessage = "Notification अनुमति की जरूरत नहीं" } }, modifier = Modifier.fillMaxWidth()) { Text("नमाज़ Notification चालू करें") }
                            Button(onClick = { try { showPrayerNotification(context, "टेस्ट"); gpsMessage = "Test Notification भेज दिया गया ✅" } catch (e: SecurityException) { gpsMessage = "पहले Notification अनुमति चालू करें" } }, modifier = Modifier.fillMaxWidth()) { Text("Test Notification भेजें") }
                            InfoCard("इशराक", "अनुमानित समय: $ishraq\nसूर्योदय के बाद मकरूह समय समाप्त होने पर पढ़ें। स्थानीय समय की पुष्टि करें।")
                           InfoCard(
    "तहज्जुद",
    "तहज्जुद का समय: $tahajjud\nतहज्जुद ईशा के बाद से फ़ज्र से पहले तक पढ़ी जा सकती है।"
)

Button(
    onClick = {
        tahajjudManual = !tahajjudManual
        prefs.edit()
            .putBoolean("tahajjud_manual", tahajjudManual)
            .apply()
    },
    modifier = Modifier.fillMaxWidth()
) {
    Text(
        if (tahajjudManual)
            "Automatic समय पर लौटें"
        else
            "Manual Tahajjud समय सेट करें"
    )
}

if (tahajjudManual) {
    TimeField(
        "Manual Tahajjud समय",
        manualTahajjud
    ) {
        manualTahajjud = it
    }

    Button(
        onClick = {
            prefs.edit()
                .putString("manual_tahajjud", manualTahajjud)
                .putBoolean("tahajjud_manual", true)
                .apply()

            gpsMessage = "Tahajjud समय सेव हो गया ✅"
        },
        modifier = Modifier.fillMaxWidth()
    ) {
        Text("Tahajjud समय सेव करें")
    }
}
                            Button(onClick = { manual = !manual; onSaveManual(manual, listOf(manualFajr, manualDhuhr, manualAsr, manualMaghrib, manualIsha)) }, modifier = Modifier.fillMaxWidth()) { Text(if (manual) "ऑटोमैटिक गणना पर लौटें" else "मैनुअल नमाज़ समय दर्ज करें") }
                            if (manual) {
                                TimeField("फ़ज्र", manualFajr) { manualFajr = it }; TimeField("ज़ुहर", manualDhuhr) { manualDhuhr = it }; TimeField("अस्र", manualAsr) { manualAsr = it }; TimeField("मग़रिब", manualMaghrib) { manualMaghrib = it }; TimeField("ईशा", manualIsha) { manualIsha = it }
                                Button(onClick = { onSaveManual(true, listOf(manualFajr, manualDhuhr, manualAsr, manualMaghrib, manualIsha)) }, modifier = Modifier.fillMaxWidth()) { Text("मैनुअल समय सेव करें") }
                            }
                        }
                     "Quran" -> {
    QuranTwoModes()
}

"Tasbih" -> {
    Text("डिजिटल तस्बीह", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
    Card {
        Column(
            Modifier.fillMaxWidth().padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text("$count", style = MaterialTheme.typography.displayLarge, fontWeight = FontWeight.Bold)
            Text("लक्ष्य: $goal")

            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                listOf(33, 99, 100).forEach { n ->
                    OutlinedButton(onClick = { goal = n }) {
                        Text("$n")
                    }
                }
            }

            Button(
                onClick = { count++; onSaveCount(count) },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("तस्बीह गिनें")
            }

            OutlinedButton(
                onClick = { count = 0; onSaveCount(0) },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("रीसेट")
            }

            if (count >= goal) {
                Text(
                    "माशाअल्लाह! आपका लक्ष्य पूरा हुआ।",
                    color = Color(0xFF176B50),
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}
                        "Tasbih" -> {
                            Text("डिजिटल तस्बीह", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
                            Card { Column(Modifier.fillMaxWidth().padding(20.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                                Text("$count", style = MaterialTheme.typography.displayLarge, fontWeight = FontWeight.Bold); Text("लक्ष्य: $goal")
                                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) { listOf(33, 99, 100).forEach { n -> OutlinedButton(onClick = { goal = n }) { Text("$n") } } }
                                Button(onClick = { count++; onSaveCount(count) }, modifier = Modifier.fillMaxWidth()) { Text("तस्बीह गिनें") }
                                OutlinedButton(onClick = { count = 0; onSaveCount(0) }, modifier = Modifier.fillMaxWidth()) { Text("रीसेट") }
                                if (count >= goal) { Text("माशाअल्लाह! आपका लक्ष्य पूरा हुआ।", color = Color(0xFF176B50), fontWeight = FontWeight.Bold) }
                            } }
                            InfoCard("ज़िक्र", "سُبْحَانَ اللّٰهِ — सुब्हानअल्लाह\nالْحَمْدُ لِلّٰهِ — अल्हम्दुलिल्लाह\nاللّٰهُ أَكْبَرُ — अल्लाहु अकबर")
                        }
                        "Ramadan" -> {
                            Text("रमज़ान मुबारक", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
                            RamadanTimeSettings()
                            RamadanCountdown()
                            RamadanTimetable()
                            InfoCard("सेहरी और इफ्तार", "सेहरी का आख़िरी समय फ़ज्र से पहले और इफ्तार का समय मग़रिब पर होता है। स्थानीय मस्जिद के समय से पुष्टि करें।")
                            InfoCard("रोज़े की नीयत", "नीयत दिल के इरादे का नाम है। अलग अरबी वाक्य पढ़ना अनिवार्य नहीं।")
                            InfoCard("इफ्तार की दुआ", "ذَهَبَ الظَّمَأُ وَابْتَلَّتِ الْعُرُوقُ وَثَبَتَ الْأَجْرُ إِنْ شَاءَ اللّٰهُ")
                        }
                        else -> {
                            Text("सेटिंग और अन्य सुविधाएँ", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
                            OutlinedTextField(value = citySearchQuery, onValueChange = { citySearchQuery = it }, label = { Text("शहर खोजें — Search worldwide", color = Color.White) }, placeholder = { Text("Dubai, London, Makkah, Delhi...", color = Color.LightGray) }, modifier = Modifier.fillMaxWidth(), colors = OutlinedTextFieldDefaults.colors(focusedTextColor = Color.White, unfocusedTextColor = Color.White, focusedLabelColor = Color.White, unfocusedLabelColor = Color.White, focusedPlaceholderColor = Color.LightGray, unfocusedPlaceholderColor = Color.LightGray, focusedBorderColor = Color.White, unfocusedBorderColor = Color.LightGray, cursorColor = Color.White))
                           Button(onClick = {
    if (citySearchQuery.isNotBlank()) {
        try {
            val geocoder = Geocoder(context, Locale.getDefault())
            val results = geocoder.getFromLocationName(citySearchQuery, 5)
            if (!results.isNullOrEmpty()) {
                cityResults = results
                gpsMessage = "Neeche se sahi shehar chuno 👇"
            } else { gpsMessage = "शहर नहीं मिला, नाम जाँचें" }
        } catch (e: Exception) { gpsMessage = "शहर खोजने में समस्या हुई" }
    } else { gpsMessage = "पहले शहर और देश का नाम लिखें" }
}, modifier = Modifier.fillMaxWidth()) { Text("🌍 शहर खोजें") }

// Neeche list aayegi - sahi wala chuno
cityResults.forEach { result ->
    val name = result.locality ?: result.subAdminArea ?: result.featureName ?: citySearchQuery
    val state = result.adminArea ?: ""
    val country = result.countryName ?: ""
    val fullName = "$name, $state, $country"
    Button(onClick = {
        latText = result.latitude.toString()
        lonText = result.longitude.toString()
        city = fullName
        onSaveSettings(city, latText, lonText)
        gpsMessage = "✅ स्थान मिला: $fullName"
        cityResults = emptyList()
    }, modifier = Modifier.fillMaxWidth()) {
        Text(fullName)
    }
}
                            Text("Calculation method", color = Color.White, fontWeight = FontWeight.Bold)
                            DropdownChoice(method, listOf("MUSLIM_WORLD_LEAGUE", "EGYPTIAN", "KARACHI", "UMM_AL_QURA", "DUBAI", "QATAR", "KUWAIT", "SINGAPORE", "NORTH_AMERICA")) { method = it; prefs.edit().putString("calculation_method", it).apply() }
                            Text("Asr method", color = Color.White, fontWeight = FontWeight.Bold)
                            DropdownChoice(madhab, listOf("HANAFI", "SHAFI")) { madhab = it }
                            Text("Language / भाषा", color = Color.White, fontWeight = FontWeight.Bold)
                            DropdownChoice(selectedLanguage, supportedLanguages) { selectedLanguage = it; prefs.edit().putString("app_language", it).apply() }
                            Button(onClick = {
                                val fineGranted = ContextCompat.checkSelfPermission(context, Manifest.permission.ACCESS_FINE_LOCATION) == PackageManager.PERMISSION_GRANTED
                                val coarseGranted = ContextCompat.checkSelfPermission(context, Manifest.permission.ACCESS_COARSE_LOCATION) == PackageManager.PERMISSION_GRANTED
                                if (fineGranted || coarseGranted) { getGpsLocation() } else { locationPermissionLauncher.launch(arrayOf(Manifest.permission.ACCESS_FINE_LOCATION, Manifest.permission.ACCESS_COARSE_LOCATION)) }
                            }, modifier = Modifier.fillMaxWidth()) { Text("📍 ऑटो लोकेशन पहचानें") }
                            if (gpsMessage.isNotEmpty()) { Text(text = gpsMessage, modifier = Modifier.fillMaxWidth(), textAlign = TextAlign.Center) }
                            Button(onClick = {
                                val latitude = latText.toDoubleOrNull(); val longitude = lonText.toDoubleOrNull()
                                if (city.isNotBlank() && latitude != null && longitude != null && latitude in -90.0..90.0 && longitude in -180.0..180.0) { updateLocation(city, latText, lonText); gpsMessage = "✅ स्थान सफलतापूर्वक सेव हुआ: $city" } else { gpsMessage = "❌ शहर और सही Latitude/Longitude दर्ज करें" }
                            }, modifier = Modifier.fillMaxWidth()) { Text("💾 स्थान सेव करें") }
                           InfoCard(
    "क़िबला दिशा",
    qibla?.let {
        "काबा की दिशा: ${"%.1f".format(it)}° उत्तर से clockwise"
    } ?: "सही coordinates दर्ज करें।"
)

if (qibla != null) {
    QiblaCompass(
        qiblaBearing = qibla.toFloat()
    )
}
        HijriCalendarCard()
                            InfoCard("भाषा", "हिंदी • اردو • العربية • English — अन्य भाषाओं का पूरा अनुवाद अभी जोड़ना बाकी है।")
                        }
                    }
                    Text("Muslim Life • प्रारंभिक संस्करण", style = MaterialTheme.typography.labelSmall)
                }
            }
        }
    }
}
fun createPrayerNotificationChannel(context: Context) {
    if (android.os.Build.VERSION.SDK_INT >= 26) {
        val soundUri = android.media.RingtoneManager.getDefaultUri(android.media.RingtoneManager.TYPE_ALARM)
        val audioAttributes = android.media.AudioAttributes.Builder().setUsage(android.media.AudioAttributes.USAGE_ALARM).setContentType(android.media.AudioAttributes.CONTENT_TYPE_SONIFICATION).build()
        val channel = NotificationChannel("prayer_alarm_v2", "नमाज़ के अलार्म", NotificationManager.IMPORTANCE_HIGH).apply { description = "नमाज़ के समय तेज़ आवाज़ वाला अलार्म"; setSound(soundUri, audioAttributes); enableVibration(true); vibrationPattern = longArrayOf(0, 1000, 500, 1000) }
        val manager = context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager; manager.createNotificationChannel(channel)
    }
}
fun showPrayerNotification(context: Context, prayerName: String) {
    val notification = NotificationCompat.Builder(context, "prayer_alarm_v2").setSmallIcon(android.R.drawable.ic_lock_idle_alarm).setContentTitle("नमाज़ का समय हो गया").setContentText("$prayerName की नमाज़ का समय हो गया है।").setPriority(NotificationCompat.PRIORITY_HIGH).setAutoCancel(true).build()
    NotificationManagerCompat.from(context).notify(prayerName.hashCode(), notification)
}
fun calculatePrayerRows(lat: Double, lon: Double, method: String, madhab: String, targetDate: Date = Date()): List<Pair<String, String>> {
    return try {
        val coordinates = Coordinates(lat, lon); val date = DateComponents.from(targetDate)
        val params = when (method) { "EGYPTIAN" -> CalculationMethod.EGYPTIAN.parameters; "KARACHI" -> CalculationMethod.KARACHI.parameters; "UMM_AL_QURA" -> CalculationMethod.UMM_AL_QURA.parameters; "DUBAI" -> CalculationMethod.DUBAI.parameters; "QATAR" -> CalculationMethod.QATAR.parameters; "KUWAIT" -> CalculationMethod.KUWAIT.parameters; "SINGAPORE" -> CalculationMethod.SINGAPORE.parameters; "NORTH_AMERICA" -> CalculationMethod.NORTH_AMERICA.parameters; else -> CalculationMethod.MUSLIM_WORLD_LEAGUE.parameters }
        params.madhab = if (madhab == "HANAFI") Madhab.HANAFI else Madhab.SHAFI
        val times = PrayerTimes(coordinates, date, params); val fmt = SimpleDateFormat("hh:mm a", Locale.getDefault())
        listOf("फ़ज्र" to fmt.format(times.fajr), "सूर्योदय" to fmt.format(times.sunrise), "ज़ुहर" to fmt.format(times.dhuhr), "अस्र" to fmt.format(times.asr), "मग़रिब" to fmt.format(times.maghrib), "ईशा" to fmt.format(times.isha))
    } catch (_: Exception) { listOf("समय गणना" to "जाँच आवश्यक") }
}
fun addMinutes(time: String, minutes: Int): String {
    return try { val input = SimpleDateFormat("hh:mm a", Locale.getDefault()); val date = input.parse(time) ?: return "—"; val calendar = Calendar.getInstance(); calendar.time = date; calendar.add(Calendar.MINUTE, minutes); input.format(calendar.time) } catch (_: Exception) { "—" }
}
fun calculateTahajjud(lat: Double, lon: Double, method: String, madhab: String): String {
    return try {
        val coordinates = Coordinates(lat, lon); val today = Calendar.getInstance(); val todayDate = DateComponents.from(today.time)
        val params = when (method) { "EGYPTIAN" -> CalculationMethod.EGYPTIAN.parameters; "KARACHI" -> CalculationMethod.KARACHI.parameters; "UMM_AL_QURA" -> CalculationMethod.UMM_AL_QURA.parameters; "DUBAI" -> CalculationMethod.DUBAI.parameters; "QATAR" -> CalculationMethod.QATAR.parameters; "KUWAIT" -> CalculationMethod.KUWAIT.parameters; "SINGAPORE" -> CalculationMethod.SINGAPORE.parameters; "NORTH_AMERICA" -> CalculationMethod.NORTH_AMERICA.parameters; else -> CalculationMethod.MUSLIM_WORLD_LEAGUE.parameters }
        params.madhab = if (madhab == "HANAFI") Madhab.HANAFI else Madhab.SHAFI
        val tonight = PrayerTimes(coordinates, todayDate, params); val tomorrow = Calendar.getInstance().apply { add(Calendar.DAY_OF_YEAR, 1) }; val tomorrowTimes = PrayerTimes(coordinates, DateComponents.from(tomorrow.time), params)
        val nightStart = tonight.maghrib.time; val nightEnd = tomorrowTimes.fajr.time; val duration = nightEnd - nightStart; val lastThirdStart = nightStart + (duration * 2L / 3L)
        SimpleDateFormat("hh:mm a", Locale.getDefault()).format(Date(lastThirdStart))
    } catch (_: Exception) { "—" }
}
fun nextPrayerFromRows(rows: List<Pair<String, String>>): String {
    if (rows.isEmpty()) return "समय उपलब्ध नहीं"
    val names = listOf("फ़ज्र", "ज़ुहर", "अस्र", "मग़रिब", "ईशा")
    val now = Calendar.getInstance(); val currentMinutes = now.get(Calendar.HOUR_OF_DAY) * 60 + now.get(Calendar.MINUTE)
    val upcoming = rows.filter { it.first in names }.mapNotNull { row -> val minutes = parseTimeMinutes(row.second) ?: return@mapNotNull null; Triple(row.first, minutes, minutes - currentMinutes) }.filter { it.third > 0 }.minByOrNull { it.third }
    return upcoming?.first ?: "कल की फ़ज्र"
}
fun nextPrayerFromManual(rows: List<Pair<String, String>>): String = nextPrayerFromRows(rows)
fun parseTimeMinutes(value: String): Int? {
    return try { val format = SimpleDateFormat("hh:mm a", Locale.getDefault()); val date = format.parse(value) ?: return null; val calendar = Calendar.getInstance(); calendar.time = date; calendar.get(Calendar.HOUR_OF_DAY) * 60 + calendar.get(Calendar.MINUTE) } catch (_: Exception) { null }
}
fun qiblaBearing(latitude: Double, longitude: Double): Double {
    val kaabaLat = Math.toRadians(21.4225); val kaabaLon = Math.toRadians(39.8262); val lat = Math.toRadians(latitude); val lon = Math.toRadians(longitude); val dLon = kaabaLon - lon; val y = sin(dLon); val x = cos(lat) * kotlin.math.tan(kaabaLat) - sin(lat) * cos(dLon); return (Math.toDegrees(atan2(y, x)) + 360.0) % 360.0
}
@Composable
fun DropdownChoice(value: String, choices: List<String>, onChange: (String) -> Unit) {
    var expanded by remember { mutableStateOf(false) }
    Box { OutlinedButton(onClick = { expanded = true }, modifier = Modifier.fillMaxWidth()) { Text(value.replace('_', ' '), color = Color.White, fontWeight = FontWeight.Bold) }
        DropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }, modifier = Modifier.background(Color(0xFF123B32))) { choices.forEach { choice -> DropdownMenuItem(text = { Text(choice.replace('_', ' '), color = Color.White) }, onClick = { onChange(choice); expanded = false }) } } }
}
@Composable
fun PrayerRow(name: String, time: String, language: String = "Hindi", isUpcoming: Boolean = false) {
    // Har Namaz ka TIME ka alag colour
    val (icon, timeColor, grad1, grad2) = when (name) {
        "फ़ज्र", "Fajr" -> Quad("🌙", Color(0xFF00E5FF), Color(0xFF1A2340), Color(0xFF4A5A9A)) // Fajr Time = Halka Neela
        "ज़ुहर", "Zuhar" -> Quad("☀️", Color(0xFFFFEB3B), Color(0xFF8A6D00), Color(0xFFFFC107)) // Zuhar Time = Peela
        "अस्र", "Asr" -> Quad("🌇", Color(0xFFFF9800), Color(0xFF5A2A00), Color(0xFFFF7043)) // Asr Time = Orange
        "मग़रिब", "Maghrib" -> Quad("🌆", Color(0xFFFF5252), Color(0xFF3A0A2A), Color(0xFFE91E63)) // Maghrib Time = Laal
        "ईशा", "Isha" -> Quad("✨", Color(0xFFB388FF), Color(0xFF0A0A1A), Color(0xFF2A1A5A)) // Isha Time = Baingani
        else -> Quad("🕌", Color.White, Color.DarkGray, Color.Black)
    }

    Card(
        modifier = Modifier.fillMaxWidth().padding(vertical = 6.dp),
        shape = RoundedCornerShape(18.dp),
    ) {
        Box(
            modifier = Modifier.fillMaxWidth()
                .background(Brush.horizontalGradient(listOf(grad1, grad2)))
                .padding(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(icon, fontSize = 36.sp)
                    Spacer(modifier = Modifier.width(12.dp))
                    Text(translateText(name, language), color = Color.White, fontSize = 22.sp, fontWeight = FontWeight.ExtraBold)
                }
                // TIME ka text - har baar alag colour
                Text(
                    text = time,
                    color = timeColor,
                    fontSize = 22.sp,
                    fontWeight = FontWeight.ExtraBold
                )
            }
        }
    }
}
data class Quad(val icon: String, val timeColor: Color, val g1: Color, val g2: Color)
@Composable
fun TimeField(label: String, value: String, onChange: (String) -> Unit) {
    val context = androidx.compose.ui.platform.LocalContext.current; val format = java.text.SimpleDateFormat("hh:mm a", java.util.Locale.getDefault()); val calendar = java.util.Calendar.getInstance()
    if (value.isNotBlank()) { try { val parsed = format.parse(value); if (parsed != null) { calendar.time = parsed } } catch (_: Exception) { } }
    OutlinedButton(onClick = { android.app.TimePickerDialog(context, { _, hourOfDay, minute -> val selected = java.util.Calendar.getInstance().apply { set(java.util.Calendar.HOUR_OF_DAY, hourOfDay); set(java.util.Calendar.MINUTE, minute); set(java.util.Calendar.SECOND, 0) }; onChange(format.format(selected.time)) }, calendar.get(java.util.Calendar.HOUR_OF_DAY), calendar.get(java.util.Calendar.MINUTE), false).show() }, modifier = Modifier.fillMaxWidth()) { Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) { Text(label); Text(value.ifBlank { "समय चुनें" }) } }
}
@Composable
fun InfoCard(title: String, description: String) { Card(modifier = Modifier.fillMaxWidth()) { Column(modifier = Modifier.padding(16.dp)) { Text(text = title, style = MaterialTheme.typography.titleMedium); Spacer(modifier = Modifier.height(8.dp)); Text(text = description) } } }
@Composable
fun PrayerCountdown(prayerName: String, prayerTime: String) {
    var countdown by remember(prayerName, prayerTime) { mutableStateOf("00:00:00") }
    LaunchedEffect(prayerName, prayerTime) {
        while (true) {
            val mins = parseTimeMinutes(prayerTime)
            if (mins != null) {
                val now = Calendar.getInstance()
                var target = Calendar.getInstance().apply {
                    set(Calendar.HOUR_OF_DAY, mins / 60)
                    set(Calendar.MINUTE, mins % 60)
                    set(Calendar.SECOND, 0)
                }
                if (!target.after(now)) {
                    target.add(Calendar.DAY_OF_YEAR, 1)
                }
                val diff = (target.timeInMillis - now.timeInMillis) / 1000
                val h = diff / 3600
                val m = (diff % 3600) / 60
                val s = diff % 60
                countdown = String.format(Locale.getDefault(), "%02d:%02d:%02d", h, m, s)
            }
            kotlinx.coroutines.delay(1000)
        }
    }
    Card(
        modifier = Modifier.fillMaxWidth().padding(top = 8.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF123B32), contentColor = Color.White),
        border = BorderStroke(1.dp, Color(0xFFD4AF37))
    ) {
        Column(Modifier.fillMaxWidth().padding(12.dp), horizontalAlignment = Alignment.CenterHorizontally) {
            Text("⏳ ${prayerName} तक बाकी समय", fontWeight = FontWeight.Bold)
            Text(countdown, style = MaterialTheme.typography.headlineLarge, fontWeight = FontWeight.Bold, color = Color(0xFFD4AF37))
        }
    }
}
@Composable
fun QiblaCompass(
    qiblaBearing: Float
) {
    val context = androidx.compose.ui.platform.LocalContext.current

    var heading by remember {
        mutableFloatStateOf(0f)
    }

    DisposableEffect(context) {
        val sensorManager =
            context.getSystemService(Context.SENSOR_SERVICE)
                as SensorManager

        val sensor =
            sensorManager.getDefaultSensor(
                Sensor.TYPE_ROTATION_VECTOR
            )

        val listener = object : SensorEventListener {

            override fun onSensorChanged(event: SensorEvent) {
                val rotationMatrix = FloatArray(9)
                val orientation = FloatArray(3)

                SensorManager.getRotationMatrixFromVector(
                    rotationMatrix,
                    event.values
                )

                SensorManager.getOrientation(
                    rotationMatrix,
                    orientation
                )

                heading = Math.toDegrees(
                    orientation[0].toDouble()
                ).toFloat()

                heading = (heading + 360f) % 360f
            }

            override fun onAccuracyChanged(
                sensor: Sensor?,
                accuracy: Int
            ) {}
        }

        if (sensor != null) {
            sensorManager.registerListener(
                listener,
                sensor,
                SensorManager.SENSOR_DELAY_UI
            )
        }

        onDispose {
            sensorManager.unregisterListener(listener)
        }
    }

    val arrowRotation =
        (qiblaBearing - heading + 360f) % 360f

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(
            "🕋 क़िबला कम्पास",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(12.dp))

        Box(
            modifier = Modifier
                .size(220.dp)
                .border(
                    3.dp,
                    Color(0xFF176B50),
                    CircleShape
                ),
            contentAlignment = Alignment.Center
        ) {

            Text(
                "N",
                modifier = Modifier.align(
                    Alignment.TopCenter
                ).padding(top = 12.dp),
                fontWeight = FontWeight.Bold
            )

            Text(
                "S",
                modifier = Modifier.align(
                    Alignment.BottomCenter
                ).padding(bottom = 12.dp)
            )

            Text(
                "E",
                modifier = Modifier.align(
                    Alignment.CenterEnd
                ).padding(end = 12.dp)
            )

            Text(
                "W",
                modifier = Modifier.align(
                    Alignment.CenterStart
                ).padding(start = 12.dp)
            )

            Text(
                "🕋",
                fontSize = 50.sp,
                modifier = Modifier.rotate(
                    arrowRotation
                )
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            "क़िबला दिशा: ${qiblaBearing.toInt()}°",
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold
        )

        Text(
            "फोन को धीरे-धीरे घुमाकर क़िबला दिशा मिलाएं"
        )
    }
}
@Composable
fun HijriCalendarCard() {

    val hijriDate = remember {
        val today = java.util.Calendar.getInstance()

        val day = today.get(java.util.Calendar.DAY_OF_MONTH)
        val month = today.get(java.util.Calendar.MONTH) + 1
        val year = today.get(java.util.Calendar.YEAR)

        val gregorianCalendar = java.util.GregorianCalendar(
            year,
            month - 1,
            day
        )

        val julianDay =
            (gregorianCalendar.timeInMillis / 86400000L + 2440588L).toInt()

        val islamicEpoch = 1948440

        val hijriYear =
            ((julianDay - islamicEpoch) / 354.367).toInt() + 1

        fun islamicToJulianDay(
            hYear: Int,
            hMonth: Int
        ): Int {
            return islamicEpoch +
                ((29.5 * (hMonth - 1)).toInt()) +
                (hYear - 1) * 354 +
                ((3 + 11 * hYear) / 30)
        }

        var hijriMonth = 1

        while (
            hijriMonth < 12 &&
            islamicToJulianDay(hijriYear, hijriMonth + 1) <= julianDay
        ) {
            hijriMonth++
        }

        val hijriDay =
            julianDay - islamicToJulianDay(hijriYear, hijriMonth) + 1

        val months = listOf(
            "मुहर्रम",
            "सफ़र",
            "रबी उल अव्वल",
            "रबी उल आखिर",
            "जुमादा अल अव्वल",
            "जुमादा अल आखिर",
            "रजब",
            "शाबान",
            "रमज़ान",
            "शव्वाल",
            "ज़ुल-क़ादा",
            "ज़ुल-हिज्जा"
        )

        "$hijriDay ${months[hijriMonth - 1]} $hijriYear हिजरी"
    }

    InfoCard(
        "इस्लामी कैलेंडर",
        "आज की हिजरी तारीख़:\n$hijriDate"
    )
}
@Composable
fun RamadanTimeSettings() {

    val context = androidx.compose.ui.platform.LocalContext.current

    val prefs = remember {
        context.getSharedPreferences(
            "muslim_life",
            Context.MODE_PRIVATE
        )
    }

    var sehriTime by remember {
        mutableStateOf(
            prefs.getString("sehri_time", "04:30 AM") ?: "04:30 AM"
        )
    }

    var iftarTime by remember {
        mutableStateOf(
            prefs.getString("iftar_time", "06:30 PM") ?: "06:30 PM"
        )
    }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(12.dp)
    ) {

        Text(
            "🌙 रमज़ान सेटिंग",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(12.dp))

        TimeField(
            "सेहरी का समय",
            sehriTime
        ) {
            sehriTime = it
        }

        Spacer(modifier = Modifier.height(8.dp))

        TimeField(
            "इफ्तार का समय",
            iftarTime
        ) {
            iftarTime = it
        }

        Spacer(modifier = Modifier.height(12.dp))

        Button(
            onClick = {
                prefs.edit()
                    .putString("sehri_time", sehriTime)
                    .putString("iftar_time", iftarTime)
                    .apply()
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("💾 रमज़ान समय सेव करें")
        }

        Spacer(modifier = Modifier.height(8.dp))

        Text("सेहरी: $sehriTime")
        Text("इफ्तार: $iftarTime")
    }
}
@Composable
fun RamadanCountdown() {

    val context = androidx.compose.ui.platform.LocalContext.current

    val prefs = remember {
        context.getSharedPreferences(
            "muslim_life",
            Context.MODE_PRIVATE
        )
    }

    var currentTime by remember {
        mutableStateOf(System.currentTimeMillis())
    }

    LaunchedEffect(Unit) {
        while (true) {
            currentTime = System.currentTimeMillis()
            kotlinx.coroutines.delay(1000)
        }
    }

    val sehriText = prefs.getString("sehri_time", "04:30 AM") ?: "04:30 AM"
    val iftarText = prefs.getString("iftar_time", "06:30 PM") ?: "06:30 PM"

    val now = java.util.Calendar.getInstance().apply {
        timeInMillis = currentTime
    }

    fun parseTime(timeText: String): java.util.Calendar {
        val formatter = java.text.SimpleDateFormat(
            "hh:mm a",
            java.util.Locale.US
        )

        val parsed = formatter.parse(timeText)

        return java.util.Calendar.getInstance().apply {
            time = now.time
            if (parsed != null) {
                val parsedCalendar = java.util.Calendar.getInstance()
                parsedCalendar.time = parsed

                set(
                    java.util.Calendar.HOUR_OF_DAY,
                    parsedCalendar.get(java.util.Calendar.HOUR_OF_DAY)
                )
                set(
                    java.util.Calendar.MINUTE,
                    parsedCalendar.get(java.util.Calendar.MINUTE)
                )
                set(java.util.Calendar.SECOND, 0)
                set(java.util.Calendar.MILLISECOND, 0)
            }
        }
    }

    val sehriToday = parseTime(sehriText)
    val iftarToday = parseTime(iftarText)

    val target: java.util.Calendar
    val targetName: String

    if (now.before(sehriToday)) {
        target = sehriToday
        targetName = "सेहरी"
    } else if (now.before(iftarToday)) {
        target = iftarToday
        targetName = "इफ्तार"
    } else {
        target = sehriToday.clone() as java.util.Calendar
        target.add(java.util.Calendar.DAY_OF_MONTH, 1)
        targetName = "सेहरी"
    }

    val remainingMillis = (target.timeInMillis - now.timeInMillis)
        .coerceAtLeast(0L)

    val totalSeconds = remainingMillis / 1000
    val hours = totalSeconds / 3600
    val minutes = (totalSeconds % 3600) / 60
    val seconds = totalSeconds % 60

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(12.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            "⏳ अगला समय: $targetName",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            String.format(
                java.util.Locale.US,
                "%02d:%02d:%02d",
                hours,
                minutes,
                seconds
            ),
            fontSize = 32.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF176B50)
        )

        Text("सेहरी: $sehriText     इफ्तार: $iftarText")
    }
}
data class RamadanDay(
    val day: Int,
    val sehri: String,
    val iftar: String
)
@Composable
fun RamadanTimetable() {

    val context = androidx.compose.ui.platform.LocalContext.current

    val prefs = remember {
        context.getSharedPreferences("muslim_life", Context.MODE_PRIVATE)
    }

    val defaultSehri = prefs.getString("sehri_time", "04:30 AM") ?: "04:30 AM"
    val defaultIftar = prefs.getString("iftar_time", "06:30 PM") ?: "06:30 PM"

    val timetable = remember {
        androidx.compose.runtime.mutableStateListOf<RamadanDay>().apply {
            for (day in 1..30) {
                add(
                    RamadanDay(
                        day = day,
                        sehri = prefs.getString("ramadan_sehri_$day", defaultSehri) ?: defaultSehri,
                        iftar = prefs.getString("ramadan_iftar_$day", defaultIftar) ?: defaultIftar
                    )
                )
            }
        }
    }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(12.dp)
    ) {
        Text(
            "📅 रमज़ान 30 दिन का टाइम टेबल",
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(8.dp))

        for (index in timetable.indices) {
            val dayData = timetable[index]

            Text(
                "रोज़ा ${dayData.day}",
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(top = 8.dp)
            )

            TimeField("सेहरी", dayData.sehri) { newTime ->
                timetable[index] = dayData.copy(sehri = newTime)
            }

            TimeField("इफ्तार", dayData.iftar) { newTime ->
                timetable[index] = dayData.copy(iftar = newTime)
            }

            Divider()
        }

        Spacer(modifier = Modifier.height(12.dp))

        Button(
            onClick = {
                val editor = prefs.edit()
                timetable.forEach { day ->
                    editor.putString("ramadan_sehri_${day.day}", day.sehri)
                    editor.putString("ramadan_iftar_${day.day}", day.iftar)
                }
                editor.apply()
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("💾 30 दिन का टाइम टेबल सेव करें")
        }
    }
}
@Composable
fun QuranPageViewer() {

    var pageNumber by remember { mutableStateOf(1) }
    var zoomLevel by remember { mutableStateOf(1f) }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(12.dp)
    ) {

        Text(
            "📖 कुरआन शरीफ – पेज मोड",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(12.dp))

        // Quran Page Display
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(480.dp)
                .background(
                    color = Color(0xFFFFF8E7),
                    shape = RoundedCornerShape(12.dp)
                )
                .border(
                    width = 2.dp,
                    color = Color(0xFF176B50),
                    shape = RoundedCornerShape(12.dp)
                )
                .padding(12.dp),
            contentAlignment = Alignment.Center
        ) {

            Column(
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                Text(
                    "القرآن الكريم",
                    fontSize = (24 * zoomLevel).sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF176B50)
                )

                Spacer(modifier = Modifier.height(20.dp))

                Text(
                    "कुरआन का पेज $pageNumber",
                    fontSize = (22 * zoomLevel).sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(20.dp))

                Text(
                    "यहाँ प्रमाणित कुरआन पेज की तस्वीर दिखाई जाएगी।",
                    fontSize = (18 * zoomLevel).sp,
                    textAlign = TextAlign.Center
                )

                Spacer(modifier = Modifier.height(12.dp))

                Text(
                    "असली कुरआन पेज जोड़ने का अगला चरण बाकी है।",
                    fontSize = (15 * zoomLevel).sp,
                    textAlign = TextAlign.Center
                )
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Zoom Buttons
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center
        ) {

            Button(
                onClick = {
                    if (zoomLevel > 0.8f) zoomLevel -= 0.2f
                }
            ) {
                Text("− Zoom")
            }

            Spacer(modifier = Modifier.width(12.dp))

            Button(
                onClick = {
                    if (zoomLevel < 2f) zoomLevel += 0.2f
                }
            ) {
                Text("+ Zoom")
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Page Navigation
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {

            Button(
                onClick = {
                    if (pageNumber > 1) pageNumber--
                },
                enabled = pageNumber > 1
            ) {
                Text("◀ पिछला पेज")
            }

            Text(
                "$pageNumber / 604",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(top = 12.dp)
            )

            Button(
                onClick = {
                    if (pageNumber < 604) pageNumber++
                },
                enabled = pageNumber < 604
            ) {
                Text("अगला पेज ▶")
            }
        }
    }
}
@Composable
fun QuranTwoModes() {

    var selectedMode by remember {
        mutableStateOf("menu")
    }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(12.dp)
    ) {

        if (selectedMode != "menu") {
            Button(
                onClick = { selectedMode = "menu" }
            ) {
                Text("← वापस")
            }
        }

        when (selectedMode) {

            "menu" -> {

                Text(
                    "📖 कुरआन शरीफ",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(16.dp))

                Button(
                    onClick = { selectedMode = "page" },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("📕 पेज वाला कुरआन")
                }

                Spacer(modifier = Modifier.height(12.dp))

                Button(
                    onClick = { selectedMode = "text" },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("📝 टेक्स्ट वाला कुरआन")
                }

                Spacer(modifier = Modifier.height(16.dp))

                InfoCard(
                    "कुरआन पढ़ें",
                    "अपनी पसंद का तरीका चुनें। पेज मोड में पेज के अनुसार और टेक्स्ट मोड में सूरह व आयत के अनुसार पढ़ने की सुविधा होगी।"
                )
            }

            "page" -> {
                QuranPageViewer()
            }

            "text" -> {
                QuranTextMode()
            }
        }
    }
}
@Composable
fun QuranTextMode() {

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(12.dp)
    ) {

        Text(
            "📝 कुरआन टेक्स्ट मोड",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(12.dp))

        Text(
            "सूरह और आयत के अनुसार कुरआन पढ़ें।",
            fontSize = 18.sp
        )

        Spacer(modifier = Modifier.height(16.dp))

        Card(
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(16.dp)
            ) {

                Text(
                    "سورة الفاتحة",
                    fontSize = 26.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF176B50)
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text("सूरह अल-फ़ातिहा")

                Spacer(modifier = Modifier.height(12.dp))

                Text(
                    "प्रमाणित अरबी कुरआन, आयतें और हिन्दी / उर्दू / अंग्रेज़ी अनुवाद अगले चरण में जोड़े जाएँगे।",
                    fontSize = 16.sp
                )
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        InfoCard(
            "कुरआन लाइब्रेरी",
            "114 सूरह, अरबी आयतें, अनुवाद, बुकमार्क और आखिरी पढ़ी जगह सेव करने की सुविधा जोड़ी जाएगी।"
        )
    }
}
