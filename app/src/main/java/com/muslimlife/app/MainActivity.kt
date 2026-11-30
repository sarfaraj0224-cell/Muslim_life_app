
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
import androidx.compose.ui.text.style.TextAlign
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import kotlin.math.atan2
import kotlin.math.cos
import kotlin.math.sin
// Noor-e-Zindagi Translation System

fun translateText(key: String, language: String): String {
    val translations = mapOf(
        "Home" to mapOf(
            "English" to "Home",
            "Hindi" to "होम",
            "Urdu" to "صفحہ اول",
            "Arabic" to "الرئيسية",
            "Bengali" to "হোম",
            "Indonesian" to "Beranda",
            "Turkish" to "Ana Sayfa",
            "Malay" to "Laman Utama",
            "French" to "Accueil"
        ),
        "Quran" to mapOf(
            "English" to "Quran",
            "Hindi" to "कुरआन",
            "Urdu" to "قرآن",
            "Arabic" to "القرآن",
            "Bengali" to "কুরআন",
            "Indonesian" to "Al-Qur'an",
            "Turkish" to "Kur'an",
            "Malay" to "Al-Quran",
            "French" to "Coran"
        ),
        "Tasbih" to mapOf(
            "English" to "Tasbih",
            "Hindi" to "तस्बीह",
            "Urdu" to "تسبیح",
            "Arabic" to "التسبيح",
            "Bengali" to "তাসবিহ",
            "Indonesian" to "Tasbih",
            "Turkish" to "Tesbih",
            "Malay" to "Tasbih",
            "French" to "Tasbih"
        ),
        "Settings" to mapOf(
            "English" to "Settings",
            "Hindi" to "सेटिंग्स",
            "Urdu" to "ترتیبات",
            "Arabic" to "الإعدادات",
            "Bengali" to "সেটিংস",
            "Indonesian" to "Pengaturan",
            "Turkish" to "Ayarlar",
            "Malay" to "Tetapan",
            "French" to "Paramètres"
        ),
        "Prayer Times" to mapOf(
            "English" to "Prayer Times",
            "Hindi" to "नमाज़ का समय",
            "Urdu" to "نماز کے اوقات",
            "Arabic" to "مواقيت الصلاة",
            "Bengali" to "নামাজের সময়",
            "Indonesian" to "Waktu Salat",
            "Turkish" to "Namaz Vakitleri",
            "Malay" to "Waktu Solat",
            "French" to "Heures de prière"
        ),
        "Language" to mapOf(
            "English" to "Language",
            "Hindi" to "भाषा",
            "Urdu" to "زبان",
            "Arabic" to "اللغة",
            "Bengali" to "ভাষা",
            "Indonesian" to "Bahasa",
            "Turkish" to "Dil",
            "Malay" to "Bahasa",
            "French" to "Langue"
        ),
        "Calculation method" to mapOf(
            "English" to "Calculation method",
            "Hindi" to "समय गणना विधि",
            "Urdu" to "حساب کا طریقہ",
            "Arabic" to "طريقة الحساب",
            "Bengali" to "গণনার পদ্ধতি",
            "Indonesian" to "Metode perhitungan",
            "Turkish" to "Hesaplama yöntemi",
            "Malay" to "Kaedah pengiraan",
            "French" to "Méthode de calcul"
        ),
        "Asr method" to mapOf(
            "English" to "Asr method",
            "Hindi" to "असर विधि",
            "Urdu" to "عصر کا طریقہ",
            "Arabic" to "طريقة العصر",
            "Bengali" to "আসরের পদ্ধতি",
            "Indonesian" to "Metode Asar",
            "Turkish" to "İkindi yöntemi",
            "Malay" to "Kaedah Asar",
            "French" to "Méthode Asr"
        ),
        "Save" to mapOf(
            "English" to "Save",
            "Hindi" to "सेव करें",
            "Urdu" to "محفوظ کریں",
            "Arabic" to "حفظ",
            "Bengali" to "সংরক্ষণ",
            "Indonesian" to "Simpan",
            "Turkish" to "Kaydet",
            "Malay" to "Simpan",
            "French" to "Enregistrer"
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
                onSaveCount = {
                    prefs.edit().putInt("tasbih_count", it).apply()
                },
     onSaveSettings = { newCity, newLat, newLon ->

    prefs.edit()
        .putString("city", newCity)
        .putString("latitude", newLat)
        .putString("longitude", newLon)
        .apply()
},
                onSaveManual = { enabled, times ->
                    prefs.edit()
                        .putBoolean("manual_mode", enabled)
                        .putString("manual_fajr", times[0])
                        .putString("manual_dhuhr", times[1])
                        .putString("manual_asr", times[2])
                        .putString("manual_maghrib", times[3])
                        .putString("manual_isha", times[4])
                        .apply()
                }
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MuslimLifeApp(
    savedCount: Int,
    savedLat: String,
    savedLon: String,
    savedCity: String,
    savedManual: Boolean,
    savedManualTimes: List<String>,
    onSaveCount: (Int) -> Unit,
    onSaveSettings: (String, String, String) -> Unit,
    onSaveManual: (Boolean, List<String>) -> Unit
) {
    var page by remember { mutableStateOf("Home") }
    val backgroundImages = listOf(
    R.drawable.bg_makkah,
    R.drawable.bg_madinah,
    R.drawable.bg_crescent,
    R.drawable.bg_sunset_mosque,
    R.drawable.bg_moonlit_mosque,
    R.drawable.bg_green_mountains,
    R.drawable.bg_golden_mosque,
    R.drawable.bg_mountain_mosque,
    R.drawable.bg_lantern_pattern,
    R.drawable.bg_rainy_mosque
)

var currentBackground by remember {
    mutableIntStateOf(backgroundImages.first())
}

LaunchedEffect(Unit) {
    currentBackground = backgroundImages.random()
}
    var count by remember { mutableIntStateOf(savedCount) }
    var goal by remember { mutableIntStateOf(33) }

    var city by remember { mutableStateOf(savedCity) }
   val savedLanguage = androidx.compose.ui.platform.LocalContext.current
    .getSharedPreferences("MuslimLifePrefs", android.content.Context.MODE_PRIVATE)
    .getString("app_language", "English") ?: "English"

var selectedLanguage by remember {
    mutableStateOf(savedLanguage)
}

val supportedLanguages = listOf(
    "English",
    "Hindi",
    "Urdu",
    "Arabic",
    "Bengali",
    "Indonesian",
    "Turkish",
    "Malay",
    "French"
)
    var citySearchQuery by remember { mutableStateOf("") }
    var latText by remember { mutableStateOf(savedLat) }
    var lonText by remember { mutableStateOf(savedLon) }
  var gpsMessage by remember { mutableStateOf("") }
  fun updateLocation(newCity: String, newLat: String, newLon: String) {
    city = newCity
    latText = newLat
    lonText = newLon

    onSaveSettings(newCity, newLat, newLon)
}

val context = androidx.compose.ui.platform.LocalContext.current
    LaunchedEffect(Unit) {
    createPrayerNotificationChannel(context)
}
    val notificationPermissionLauncher =
    rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { granted ->
        if (granted) {
            gpsMessage = "Notification अनुमति मिल गई ✅"
        } else {
            gpsMessage = "Notification अनुमति नहीं मिली"
        }
    }

fun getGpsLocation(): Boolean {
    val locationManager =
        context.getSystemService(Context.LOCATION_SERVICE) as LocationManager

    try {
        val location = locationManager.getLastKnownLocation(
    LocationManager.GPS_PROVIDER
) ?: locationManager.getLastKnownLocation(
    LocationManager.NETWORK_PROVIDER
)

if (location != null) {

    latText = location.latitude.toString()
    lonText = location.longitude.toString()

    val geocoder = Geocoder(context, Locale.getDefault())

    val address = try {
        geocoder.getFromLocation(
            location.latitude,
            location.longitude,
            1
        )?.firstOrNull()
    } catch (e: Exception) {
        null
    }

    city = address?.locality
        ?: address?.subAdminArea
        ?: address?.adminArea
        ?: "GPS Location"

   updateLocation(
    city,
    latText,
    lonText
)

    gpsMessage = "आपकी लोकेशन सफलतापूर्वक मिल गई"

    return true

} else {

    gpsMessage = "Live location खोज रहे हैं..."

    val listener = object : LocationListener {

        override fun onLocationChanged(location: Location) {

            latText = location.latitude.toString()
            lonText = location.longitude.toString()

            val address = try {
                Geocoder(context, Locale.getDefault())
                    .getFromLocation(
                        location.latitude,
                        location.longitude,
                        1
                    )?.firstOrNull()
            } catch (e: Exception) {
                null
            }

            city = address?.locality
                ?: address?.subAdminArea
                ?: address?.adminArea
                ?: "GPS Location"

            onSaveSettings(
                city,
                latText,
                lonText
            )

            gpsMessage = "Live location सफलतापूर्वक मिली"

            locationManager.removeUpdates(this)
        }
    }

    locationManager.requestSingleUpdate(
        LocationManager.NETWORK_PROVIDER,
        listener,
        Looper.getMainLooper()
    )
}
       
    } catch (e: SecurityException) {
        gpsMessage = "Location Permission जरूरी है"
    }

    return false
}

val locationPermissionLauncher =
    rememberLauncherForActivityResult(
        ActivityResultContracts.RequestMultiplePermissions()
    ) { permissions ->

        val granted =
            permissions[Manifest.permission.ACCESS_FINE_LOCATION] == true ||
            permissions[Manifest.permission.ACCESS_COARSE_LOCATION] == true

        if (granted) {
            gpsMessage = "Location permission मिल गई"
            getGpsLocation()
        } else {
            gpsMessage = "Location permission नहीं मिली"
        }
    }

val prefs = context.getSharedPreferences("muslim_life", Context.MODE_PRIVATE)

var method by remember {
    mutableStateOf(
        prefs.getString("calculation_method", "MUSLIM_WORLD_LEAGUE")
            ?: "MUSLIM_WORLD_LEAGUE"
    )
}

var madhab by remember {
    mutableStateOf(
        prefs.getString("madhab", "HANAFI") ?: "HANAFI"
    )
}
    var manual by remember { mutableStateOf(savedManual) }
    var manualFajr by remember { mutableStateOf(savedManualTimes.getOrElse(0) { "" }) }
    var manualDhuhr by remember { mutableStateOf(savedManualTimes.getOrElse(1) { "" }) }
    var manualAsr by remember { mutableStateOf(savedManualTimes.getOrElse(2) { "" }) }
    var manualMaghrib by remember { mutableStateOf(savedManualTimes.getOrElse(3) { "" }) }
    var manualIsha by remember { mutableStateOf(savedManualTimes.getOrElse(4) { "" }) }

    val lat = latText.toDoubleOrNull()
    val lon = lonText.toDoubleOrNull()

    val validLocation = lat != null && lon != null &&
        lat in -90.0..90.0 && lon in -180.0..180.0

    val automaticTimes = remember(lat, lon, method, madhab) {
        if (validLocation) calculatePrayerRows(lat!!, lon!!, method, madhab)
        else emptyList()
    }

    val prayerRows = if (manual) {
        listOf(
            "फ़ज्र" to manualFajr,
            "ज़ुहर" to manualDhuhr,
            "अस्र" to manualAsr,
            "मग़रिब" to manualMaghrib,
            "ईशा" to manualIsha
        )
    } else automaticTimes
   LaunchedEffect(prayerRows, manual, city, latText, lonText) {

    val prayerNames = listOf(
        "फ़ज्र",
        "ज़ुहर",
        "अस्र",
        "मग़रिब",
        "ईशा"
    )

    // पुराने सभी Prayer Alarms cancel करें
    prayerNames.forEach { name ->
        PrayerReminderScheduler.cancel(context, name)
    }

    // नए Location के अनुसार नए Prayer Alarms लगाएँ
    if (prayerRows.isNotEmpty()) {
        prayerRows
            .filter { it.first in prayerNames }
            .forEach { prayer ->

                if (prayer.second.isNotBlank()) {
                    PrayerReminderScheduler.schedule(
                        context = context,
                        prayerName = prayer.first,
                        prayerTime = prayer.second
                    )
                }
            }
    }
}
    Text(
    text = if (manual) {
        "नमाज़ का समय: Manual"
    } else {
        "नमाज़ का समय: Automatic"
    },
    color = if (manual) Color.Red else Color.Green
)

   val ishraq = if (validLocation) {
    automaticTimes.find { it.first == "सूर्योदय" }?.second
        ?.let { addMinutes(it, 15) } ?: "—"
} else {
    "Location उपलब्ध नहीं"
}

val tahajjud = if (validLocation) {
    calculateTahajjud(lat!!, lon!!, method, madhab)
} else {
    "Location उपलब्ध नहीं"
}

    val nextPrayer = if (manual) {
        nextPrayerFromManual(prayerRows)
    } else {
        nextPrayerFromRows(prayerRows)
    }

    val qibla = if (validLocation) qiblaBearing(lat!!, lon!!) else null

    MaterialTheme(
        colorScheme = lightColorScheme(primary = Color(0xFF176B50))
    ) {
        Scaffold(
            containerColor = Color.Transparent,
            topBar = {
                TopAppBar(
                    colors = TopAppBarDefaults.topAppBarColors(
    containerColor = Color(0xFF0B3D2E),
    titleContentColor = Color.White
),
                    title = {
                        Column {
                            Text(
    "Noor-e-Zindagi",
    fontWeight = FontWeight.Bold,
    color = Color.White
)
                          Text(
    "आपकी इबादत का साथी",
    style = MaterialTheme.typography.labelSmall,
    color = Color.White
)
                        }
                    }
                )
            },
            bottomBar = {
             NavigationBar(
    containerColor = Color(0xFF0B3D2E),
    contentColor = Color.White
) {
    listOf("Home", "Quran", "Tasbih", "Ramadan", "More").forEach { item ->

        val translatedLabel = when (item) {
            "Home" -> translateText("Home", selectedLanguage)
            "Quran" -> translateText("Quran", selectedLanguage)
            "Tasbih" -> translateText("Tasbih", selectedLanguage)
            "Ramadan" -> when (selectedLanguage) {
                "Hindi" -> "रमज़ान"
                "Urdu" -> "رمضان"
                "Arabic" -> "رمضان"
                "Bengali" -> "রমজান"
                "Indonesian" -> "Ramadan"
                "Turkish" -> "Ramazan"
                "Malay" -> "Ramadan"
                "French" -> "Ramadan"
                else -> "Ramadan"
            }
            "More" -> when (selectedLanguage) {
                "Hindi" -> "और"
                "Urdu" -> "مزید"
                "Arabic" -> "المزيد"
                "Bengali" -> "আরও"
                "Indonesian" -> "Lainnya"
                "Turkish" -> "Daha Fazla"
                "Malay" -> "Lain-lain"
                "French" -> "Plus"
                else -> "More"
            }
            else -> item
        }

        NavigationBarItem(
            selected = page == item,
            colors = NavigationBarItemDefaults.colors(
                selectedIconColor = Color(0xFFD4AF37),
                selectedTextColor = Color(0xFFD4AF37),
                unselectedIconColor = Color.White,
                unselectedTextColor = Color.White,
                indicatorColor = Color(0xFF176B50)
            ),
            onClick = { page = item },
            icon = {
                Icon(
                    when (item) {
                        "Home" -> Icons.Default.Home
                        "Quran" -> Icons.Default.MenuBook
                        "Tasbih" -> Icons.Default.Fingerprint
                        "Ramadan" -> Icons.Default.NightsStay
                        else -> Icons.Default.Explore
                    },
                    contentDescription = translatedLabel
                )
            },
            label = {
                Text(translatedLabel)
            }
        )
    }
}
                    listOf("Home", "Quran", "Tasbih", "Ramadan", "More").forEach { item ->
                        NavigationBarItem(
                            selected = page == item,
                            colors = NavigationBarItemDefaults.colors(
    selectedIconColor = Color(0xFFD4AF37),
    selectedTextColor = Color(0xFFD4AF37),
    unselectedIconColor = Color.White,
    unselectedTextColor = Color.White,
    indicatorColor = Color(0xFF176B50)
),
                            onClick = { page = item },
                            icon = {
                                Icon(
                                    when (item) {
                                        "Home" -> Icons.Default.Home
                                        "Quran" -> Icons.Default.MenuBook
                                        "Tasbih" -> Icons.Default.Fingerprint
                                        "Ramadan" -> Icons.Default.NightsStay
                                        else -> Icons.Default.Explore
                                    },
                                    contentDescription = item
                                )
                            },
                            label = { Text(item) }
                        )
                    }
                }
            }
        ) { padding ->
            Box(Modifier.fillMaxSize()) {
   Image(
    painter = painterResource(currentBackground),
    contentDescription = "Islamic background",
    modifier = Modifier.fillMaxSize(),
    contentScale = ContentScale.Crop
)
            Column(
                Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .verticalScroll(rememberScrollState())
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                when (page) {
                    "Home" -> {
                        Text(
                            "अस्सलामु अलैकुम",
                            style = MaterialTheme.typography.headlineSmall,
                            fontWeight = FontWeight.Bold
                        )
                        Text(city)
                        Text(
                            SimpleDateFormat(
                                "EEEE, dd MMMM yyyy",
                                Locale.getDefault()
                            ).format(Date())
                        )

                        Card(
    colors = CardDefaults.cardColors(
    containerColor = Color(0xCC0B3D2E),
    contentColor = Color.White
),
    border = BorderStroke(1.dp, Color(0xFFD4AF37))
) {
                            Column(
                                Modifier.fillMaxWidth().padding(16.dp)
                            ) {
                                Text(
                                    "नमाज़ के समय",
                                    style = MaterialTheme.typography.titleLarge,
                                    fontWeight = FontWeight.Bold
                                )
                                Text("स्थान: $city")

                                if (prayerRows.isEmpty()) {
                                    Text("समय निकालने के लिए More में स्थान जाँचें।")
                                } else {
                                    prayerRows.forEach {
                                        PrayerRow(it.first, it.second.ifBlank { "सेट करें" })
                                    }
                                }

                               HorizontalDivider()

Text(
    "अगली नमाज़: $nextPrayer",
    fontWeight = FontWeight.Bold
)

val nextPrayerRow = prayerRows
    .filter {
        it.first in listOf(
            "फ़ज्र", "ज़ुहर", "अस्र", "मग़रिब", "ईशा"
        )
    }
    .firstOrNull { it.first == nextPrayer }

if (nextPrayerRow != null) {
    PrayerCountdown(
        prayerName = nextPrayerRow.first,
        prayerTime = nextPrayerRow.second
    )
}

if (nextPrayerRow != null) {
    PrayerCountdown(
        prayerName = nextPrayerRow.first,
        prayerTime = nextPrayerRow.second
    )
}
                                Text(
                                    if (manual) "मैनुअल समय चालू है।"
                                    else "ऑटोमैटिक समय • स्थानीय मस्जिद के कैलेंडर से मिलान करें।",
                                    style = MaterialTheme.typography.bodySmall
                                )
                            }
                        }
Button(
    onClick = {
        if (android.os.Build.VERSION.SDK_INT >= 33) {
            notificationPermissionLauncher.launch(
                Manifest.permission.POST_NOTIFICATIONS
            )
        } else {
            gpsMessage = "Notification अनुमति की जरूरत नहीं"
        }
    },
    modifier = Modifier.fillMaxWidth()
) {
    Text("नमाज़ Notification चालू करें")
}
Button(
    onClick = {
        try {
            showPrayerNotification(context, "टेस्ट")
            gpsMessage = "Test Notification भेज दिया गया ✅"
        } catch (e: SecurityException) {
            gpsMessage = "पहले Notification अनुमति चालू करें"
        }
    },
    modifier = Modifier.fillMaxWidth()
) {
    Text("Test Notification भेजें")
}

                        InfoCard(
                            "इशराक",
                            "अनुमानित समय: $ishraq\nसूर्योदय के बाद मकरूह समय समाप्त होने पर पढ़ें। स्थानीय समय की पुष्टि करें।"
                        )

                        InfoCard(
                            "तहज्जुद",
                            "आख़िरी एक-तिहाई रात की शुरुआत का अनुमान: $tahajjud\nतहज्जुद ईशा के बाद से फ़ज्र से पहले तक पढ़ी जा सकती है।"
                        )

                        Button(
                            onClick = {
                                manual = !manual
                                onSaveManual(
                                    manual,
                                    listOf(
                                        manualFajr, manualDhuhr, manualAsr,
                                        manualMaghrib, manualIsha
                                    )
                                )
                            },
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                if (manual) "ऑटोमैटिक गणना पर लौटें"
                                else "मैनुअल नमाज़ समय दर्ज करें"
                            )
                        }

                        if (manual) {
                            TimeField("फ़ज्र", manualFajr) { manualFajr = it }
                            TimeField("ज़ुहर", manualDhuhr) { manualDhuhr = it }
                            TimeField("अस्र", manualAsr) { manualAsr = it }
                            TimeField("मग़रिब", manualMaghrib) { manualMaghrib = it }
                            TimeField("ईशा", manualIsha) { manualIsha = it }

                            Button(
                                onClick = {
                                    onSaveManual(
                                        true,
                                        listOf(
                                            manualFajr, manualDhuhr, manualAsr,
                                            manualMaghrib, manualIsha
                                        )
                                    )
                                },
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text("मैनुअल समय सेव करें")
                            }
                        }
                    }

                    "Quran" -> {
                        Text(
                            "कुरआन शरीफ",
                            style = MaterialTheme.typography.headlineSmall,
                            fontWeight = FontWeight.Bold
                        )
                        InfoCard(
                            "कुरआन लाइब्रेरी",
                            "पूरा कुरआन और हिंदी/उर्दू अनुवाद अभी इस ऐप में शामिल नहीं हैं। प्रमाणित पाठ और अनुमति-प्राप्त अनुवाद जोड़ना बाकी है।"
                        )
                    }

                    "Tasbih" -> {
                        Text(
                            "डिजिटल तस्बीह",
                            style = MaterialTheme.typography.headlineSmall,
                            fontWeight = FontWeight.Bold
                        )
                        Card {
                            Column(
                                Modifier.fillMaxWidth().padding(20.dp),
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                Text(
                                    "$count",
                                    style = MaterialTheme.typography.displayLarge,
                                    fontWeight = FontWeight.Bold
                                )
                                Text("लक्ष्य: $goal")
                                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                    listOf(33, 99, 100).forEach { n ->
                                        OutlinedButton(onClick = { goal = n }) {
                                            Text("$n")
                                        }
                                    }
                                }
                                Button(
                                    onClick = {
                                        count++
                                        onSaveCount(count)
                                    },
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Text("तस्बीह गिनें")
                                }
                                OutlinedButton(
                                    onClick = {
                                        count = 0
                                        onSaveCount(0)
                                    },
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
                        InfoCard(
                            "ज़िक्र",
                            "سُبْحَانَ اللّٰهِ — सुब्हानअल्लाह\n" +
                                "الْحَمْدُ لِلّٰهِ — अल्हम्दुलिल्लाह\n" +
                                "اللّٰهُ أَكْبَرُ — अल्लाहु अकबर"
                        )
                    }

                    "Ramadan" -> {
                        Text(
                            "रमज़ान मुबारक",
                            style = MaterialTheme.typography.headlineSmall,
                            fontWeight = FontWeight.Bold
                        )
                        InfoCard(
                            "सेहरी और इफ्तार",
                            "सेहरी का आख़िरी समय फ़ज्र से पहले और इफ्तार का समय मग़रिब पर होता है। स्थानीय मस्जिद के समय से पुष्टि करें।"
                        )
                        InfoCard(
                            "रोज़े की नीयत",
                            "नीयत दिल के इरादे का नाम है। अलग अरबी वाक्य पढ़ना अनिवार्य नहीं।"
                        )
                        InfoCard(
                            "इफ्तार की दुआ",
                            "ذَهَبَ الظَّمَأُ وَابْتَلَّتِ الْعُرُوقُ وَثَبَتَ الْأَجْرُ إِنْ شَاءَ اللّٰهُ"
                        )
                    }

                    else -> {
                        Text(
                            "सेटिंग और अन्य सुविधाएँ",
                            style = MaterialTheme.typography.headlineSmall,
                            fontWeight = FontWeight.Bold
                        )
                    
   OutlinedTextField(
    value = citySearchQuery,
    onValueChange = { citySearchQuery = it },
    label = {
        Text(
            "शहर खोजें — Search worldwide",
            color = Color.White
        )
    },
    placeholder = {
        Text(
            "Dubai, London, Makkah, Delhi...",
            color = Color.LightGray
        )
    },
    modifier = Modifier.fillMaxWidth(),
    colors = OutlinedTextFieldDefaults.colors(
        focusedTextColor = Color.White,
        unfocusedTextColor = Color.White,
        focusedLabelColor = Color.White,
        unfocusedLabelColor = Color.White,
        focusedPlaceholderColor = Color.LightGray,
        unfocusedPlaceholderColor = Color.LightGray,
        focusedBorderColor = Color.White,
        unfocusedBorderColor = Color.LightGray,
        cursorColor = Color.White
    )
)
Button(
    onClick = {
        if (citySearchQuery.isNotBlank()) {
            try {
                val geocoder = Geocoder(context, Locale.getDefault())
                val results = geocoder.getFromLocationName(
                    citySearchQuery,
                    5
                )

                if (!results.isNullOrEmpty()) {
                    val result = results[0]

                    latText = result.latitude.toString()
                    lonText = result.longitude.toString()

                    val address = try {
                        geocoder.getFromLocation(
                            result.latitude,
                            result.longitude,
                            1
                        )?.firstOrNull()
                    } catch (e: Exception) {
                        null
                    }

                    city = address?.locality
    ?: address?.subAdminArea
    ?: address?.adminArea
    ?: citySearchQuery

onSaveSettings(
    city,
    latText,
    lonText
)

                    val country = address?.countryName ?: ""

                    gpsMessage = if (country.isNotEmpty()) {
                        "स्थान मिला: $city, $country"
                    } else {
                        "स्थान मिला: $city"
                    }
                } else {
                    gpsMessage = "शहर नहीं मिला, नाम जाँचें"
                }
            } catch (e: Exception) {
                gpsMessage = "शहर खोजने में समस्या हुई"
            }
        } else {
            gpsMessage = "पहले शहर और देश का नाम लिखें"
        }
    },
    modifier = Modifier.fillMaxWidth()
) {
    Text("🌍 शहर खोजें")
}
                       OutlinedTextField(
    value = latText,
    onValueChange = { latText = it },
    label = {
        Text(
            "Latitude / अक्षांश",
            color = Color.White
        )
    },
    modifier = Modifier.fillMaxWidth(),
    colors = OutlinedTextFieldDefaults.colors(
        focusedTextColor = Color.White,
        unfocusedTextColor = Color.White,
        focusedLabelColor = Color.White,
        unfocusedLabelColor = Color.White,
        focusedBorderColor = Color.White,
        unfocusedBorderColor = Color.LightGray,
        cursorColor = Color.White
    )
)
                        OutlinedTextField(
    value = lonText,
    onValueChange = { lonText = it },
    label = {
        Text(
            "Longitude / देशांतर",
            color = Color.White
        )
    },
    modifier = Modifier.fillMaxWidth(),
    colors = OutlinedTextFieldDefaults.colors(
        focusedTextColor = Color.White,
        unfocusedTextColor = Color.White,
        focusedLabelColor = Color.White,
        unfocusedLabelColor = Color.White,
        focusedBorderColor = Color.White,
        unfocusedBorderColor = Color.LightGray,
        cursorColor = Color.White
    )
)

                       Text(
    "Calculation method",
    color = Color.White,
    fontWeight = FontWeight.Bold
)
                        DropdownChoice(
    method,
    listOf(
        "MUSLIM_WORLD_LEAGUE", "EGYPTIAN", "KARACHI",
        "UMM_AL_QURA", "DUBAI", "QATAR", "KUWAIT",
        "SINGAPORE", "NORTH_AMERICA"
    )
) {
    method = it
    prefs.edit().putString("calculation_method", it).apply()
}

                        Text(
    "Asr method",
    color = Color.White,
    fontWeight = FontWeight.Bold
)
                        DropdownChoice(
                            madhab,
                            listOf("HANAFI", "SHAFI")
                        ) { madhab = it }
                        Text(
    "Language / भाषा",
    color = Color.White,
    fontWeight = FontWeight.Bold
)

DropdownChoice(
    selectedLanguage,
    supportedLanguages
) {
    selectedLanguage = it

    prefs.edit()
        .putString("app_language", it)
        .apply()
}
                        Button(
    onClick = {
        val fineGranted = ContextCompat.checkSelfPermission(
            context,
            Manifest.permission.ACCESS_FINE_LOCATION
        ) == PackageManager.PERMISSION_GRANTED

        val coarseGranted = ContextCompat.checkSelfPermission(
            context,
            Manifest.permission.ACCESS_COARSE_LOCATION
        ) == PackageManager.PERMISSION_GRANTED

        if (fineGranted || coarseGranted) {
            getGpsLocation()
        } else {
            locationPermissionLauncher.launch(
                arrayOf(
                    Manifest.permission.ACCESS_FINE_LOCATION,
                    Manifest.permission.ACCESS_COARSE_LOCATION
                )
            )
        }
    },
   modifier = Modifier.fillMaxWidth()
) {
    Text("📍 ऑटो लोकेशन पहचानें")
}

if (gpsMessage.isNotEmpty()) {
    Text(
        text = gpsMessage,
        modifier = Modifier.fillMaxWidth(),
        textAlign = TextAlign.Center
    )
}
                    
                       Button(
    onClick = {
        val latitude = latText.toDoubleOrNull()
        val longitude = lonText.toDoubleOrNull()

        if (
            city.isNotBlank() &&
            latitude != null &&
            longitude != null &&
            latitude in -90.0..90.0 &&
            longitude in -180.0..180.0
        ) {
           updateLocation(
    city,
    latText,
    lonText
) 

            gpsMessage = "✅ स्थान सफलतापूर्वक सेव हुआ: $city"
        } else {
            gpsMessage = "❌ शहर और सही Latitude/Longitude दर्ज करें"
        }
    },
    modifier = Modifier.fillMaxWidth()
) {
    Text("💾 स्थान सेव करें")
}

                        InfoCard(
                            "क़िबला दिशा",
                            qibla?.let {
                                "काबा की दिशा: ${"%.1f".format(it)}° उत्तर से clockwise"
                            } ?: "सही coordinates दर्ज करें।"
                        )
                        InfoCard(
                            "भाषा",
                            "हिंदी • اردو • العربية • English — अन्य भाषाओं का पूरा अनुवाद अभी जोड़ना बाकी है।"
                        )
                    }
                }

                Text(
                 "Muslim Life • प्रारंभिक संस्करण",
                    style = MaterialTheme.typography.labelSmall
                )
            }
            }
        }
    }
}
fun createPrayerNotificationChannel(context: Context) {
    if (android.os.Build.VERSION.SDK_INT >= 26) {

        val soundUri = android.media.RingtoneManager.getDefaultUri(
            android.media.RingtoneManager.TYPE_ALARM
        )

        val audioAttributes = android.media.AudioAttributes.Builder()
            .setUsage(android.media.AudioAttributes.USAGE_ALARM)
            .setContentType(android.media.AudioAttributes.CONTENT_TYPE_SONIFICATION)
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

        val manager = context.getSystemService(
            Context.NOTIFICATION_SERVICE
        ) as NotificationManager

        manager.createNotificationChannel(channel)
    }
}
fun showPrayerNotification(context: Context, prayerName: String) {
 val notification = NotificationCompat.Builder(
    context,
    "prayer_alarm_v2"
)
        .setSmallIcon(android.R.drawable.ic_lock_idle_alarm)
        .setContentTitle("नमाज़ का समय हो गया")
        .setContentText("$prayerName की नमाज़ का समय हो गया है।")
        .setPriority(NotificationCompat.PRIORITY_HIGH)
        .setAutoCancel(true)
        .build()

    NotificationManagerCompat.from(context).notify(
        prayerName.hashCode(),
        notification
    )
}
fun calculatePrayerRows(
    lat: Double,
    lon: Double,
    method: String,
    madhab: String,
    targetDate: Date = Date()
): List<Pair<String, String>> {
    return try {
        val coordinates = Coordinates(lat, lon)
        val date = DateComponents.from(targetDate)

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

        params.madhab =
            if (madhab == "HANAFI") Madhab.HANAFI else Madhab.SHAFI

        val times = PrayerTimes(coordinates, date, params)
        val fmt = SimpleDateFormat("hh:mm a", Locale.getDefault())

        listOf(
            "फ़ज्र" to fmt.format(times.fajr),
            "सूर्योदय" to fmt.format(times.sunrise),
            "ज़ुहर" to fmt.format(times.dhuhr),
            "अस्र" to fmt.format(times.asr),
            "मग़रिब" to fmt.format(times.maghrib),
            "ईशा" to fmt.format(times.isha)
        )
    } catch (_: Exception) {
        listOf("समय गणना" to "जाँच आवश्यक")
    }
}

fun addMinutes(time: String, minutes: Int): String {
    return try {
        val input = SimpleDateFormat("hh:mm a", Locale.getDefault())
        val date = input.parse(time) ?: return "—"
        val calendar = Calendar.getInstance()
        calendar.time = date
        calendar.add(Calendar.MINUTE, minutes)
        input.format(calendar.time)
    } catch (_: Exception) {
        "—"
    }
}

fun calculateTahajjud(
    lat: Double,
    lon: Double,
    method: String,
    madhab: String
): String {
    return try {
        val coordinates = Coordinates(lat, lon)
        val today = Calendar.getInstance()
        val todayDate = DateComponents.from(today.time)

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
        params.madhab =
            if (madhab == "HANAFI") Madhab.HANAFI else Madhab.SHAFI

        val tonight = PrayerTimes(coordinates, todayDate, params)
        val tomorrow = Calendar.getInstance().apply {
            add(Calendar.DAY_OF_YEAR, 1)
        }
        val tomorrowTimes = PrayerTimes(
            coordinates,
            DateComponents.from(tomorrow.time),
            params
        )

        val nightStart = tonight.maghrib.time
        val nightEnd = tomorrowTimes.fajr.time
        val duration = nightEnd - nightStart
        val lastThirdStart = nightStart + (duration * 2L / 3L)

        SimpleDateFormat("hh:mm a", Locale.getDefault())
            .format(Date(lastThirdStart))
    } catch (_: Exception) {
        "—"
    }
}

fun nextPrayerFromRows(rows: List<Pair<String, String>>): String {
    if (rows.isEmpty()) return "समय उपलब्ध नहीं"
    val names = listOf("फ़ज्र", "ज़ुहर", "अस्र", "मग़रिब", "ईशा")
    val now = Calendar.getInstance()
    val currentMinutes = now.get(Calendar.HOUR_OF_DAY) * 60 +
        now.get(Calendar.MINUTE)

    val upcoming = rows.filter { it.first in names }.mapNotNull { row ->
        val minutes = parseTimeMinutes(row.second) ?: return@mapNotNull null
        Triple(row.first, minutes, minutes - currentMinutes)
    }.filter { it.third > 0 }.minByOrNull { it.third }

    return upcoming?.first ?: "कल की फ़ज्र"
}

fun nextPrayerFromManual(rows: List<Pair<String, String>>): String =
    nextPrayerFromRows(rows)

fun parseTimeMinutes(value: String): Int? {
    return try {
        val format = SimpleDateFormat("hh:mm a", Locale.getDefault())
        val date = format.parse(value) ?: return null
        val calendar = Calendar.getInstance()
        calendar.time = date
        calendar.get(Calendar.HOUR_OF_DAY) * 60 +
            calendar.get(Calendar.MINUTE)
    } catch (_: Exception) {
        null
    }
}

fun qiblaBearing(latitude: Double, longitude: Double): Double {
    val kaabaLat = Math.toRadians(21.4225)
    val kaabaLon = Math.toRadians(39.8262)
    val lat = Math.toRadians(latitude)
    val lon = Math.toRadians(longitude)
    val dLon = kaabaLon - lon
    val y = sin(dLon)
    val x = cos(lat) * kotlin.math.tan(kaabaLat) -
        sin(lat) * cos(dLon)
    return (Math.toDegrees(atan2(y, x)) + 360.0) % 360.0
}

@Composable
fun DropdownChoice(
    value: String,
    choices: List<String>,
    onChange: (String) -> Unit
) {
    var expanded by remember { mutableStateOf(false) }

    Box {
        OutlinedButton(
            onClick = { expanded = true },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                value.replace('_', ' '),
                color = Color.White,
                fontWeight = FontWeight.Bold
            )
        }

        DropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false },
            modifier = Modifier.background(Color(0xFF123B32))
        ) {
            choices.forEach { choice ->
                DropdownMenuItem(
                    text = {
                        Text(
                            choice.replace('_', ' '),
                            color = Color.White
                        )
                    },
                    onClick = {
                        onChange(choice)
                        expanded = false
                    }
                )
            }
        }
    }
}

@Composable
fun PrayerRow(name: String, time: String) {
    Row(
        Modifier.fillMaxWidth().padding(vertical = 4.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(name)
        Text(time, fontWeight = FontWeight.SemiBold)
    }
}

@Composable
fun TimeField(
    label: String,
    value: String,
    onChange: (String) -> Unit
) {
    val context = androidx.compose.ui.platform.LocalContext.current

    val format = java.text.SimpleDateFormat(
        "hh:mm a",
        java.util.Locale.getDefault()
    )

    val calendar = java.util.Calendar.getInstance()

    if (value.isNotBlank()) {
        try {
            val parsed = format.parse(value)
            if (parsed != null) {
                calendar.time = parsed
            }
        } catch (_: Exception) {
        }
    }

    OutlinedButton(
        onClick = {
            android.app.TimePickerDialog(
                context,
                { _, hourOfDay, minute ->
                    val selected = java.util.Calendar.getInstance().apply {
                        set(java.util.Calendar.HOUR_OF_DAY, hourOfDay)
                        set(java.util.Calendar.MINUTE, minute)
                        set(java.util.Calendar.SECOND, 0)
                    }

                    onChange(format.format(selected.time))
                },
                calendar.get(java.util.Calendar.HOUR_OF_DAY),
                calendar.get(java.util.Calendar.MINUTE),
                false
            ).show()
        },
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(label)
            Text(value.ifBlank { "समय चुनें" })
        }
    }
}
@Composable
fun InfoCard(
    title: String,
    description: String
) {
    Card(
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(text = description)
        }
    }
}
@Composable
fun PrayerCountdown(
    prayerName: String,
    prayerTime: String,
    manual: Boolean
) {
    var remaining by remember {
        mutableStateOf("समय की गणना हो रही है...")
    }

    LaunchedEffect(prayerName, prayerTime, manual) {
        while (true) {
            try {
                val format = SimpleDateFormat(
                    "hh:mm a",
                    Locale.getDefault()
                )

                val parsed = format.parse(prayerTime)

                if (parsed != null) {
                    val now = Calendar.getInstance()

                    val target = Calendar.getInstance().apply {
                        set(Calendar.HOUR_OF_DAY,
                            Calendar.getInstance().apply {
                                time = parsed
                            }.get(Calendar.HOUR_OF_DAY)
                        )
                        set(Calendar.MINUTE,
                            Calendar.getInstance().apply {
                                time = parsed
                            }.get(Calendar.MINUTE)
                        )
                        set(Calendar.SECOND, 0)
                        set(Calendar.MILLISECOND, 0)
                    }

                    if (!target.after(now)) {
                        target.add(Calendar.DAY_OF_YEAR, 1)
                    }

                    val diff = target.timeInMillis - now.timeInMillis

                    val hours = diff / 3600000
                    val minutes = (diff % 3600000) / 60000
                    val seconds = (diff % 60000) / 1000

                    remaining = String.format(
                        Locale.getDefault(),
                        "%02d घंटे %02d मिनट %02d सेकंड",
                        hours, minutes, seconds
                    )
                }
            } catch (_: Exception) {
                remaining = "समय उपलब्ध नहीं"
            }

            kotlinx.coroutines.delay(1000)
        }
    }

    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFF0B3D2E),
            contentColor = Color.White
        )
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text("अगली नमाज़: $prayerName")
            Text("समय: $prayerTime")
            Text(
                "बाकी समय: $remaining",
                fontWeight = FontWeight.Bold
            )
        }
    }
}@Composable
fun PrayerCountdown(
    prayerName: String,
    prayerTime: String
) {
    var countdown by remember {
        mutableStateOf("गणना हो रही है...")
    }

    LaunchedEffect(prayerName, prayerTime) {
        while (true) {
            try {
                val format = SimpleDateFormat(
                    "hh:mm a",
                    Locale.getDefault()
                )

                val parsed = format.parse(prayerTime)

                if (parsed != null) {
                    val now = Calendar.getInstance()

                    val target = Calendar.getInstance().apply {
                        set(Calendar.HOUR_OF_DAY, parsed.hours)
                        set(Calendar.MINUTE, parsed.minutes)
                        set(Calendar.SECOND, 0)
                        set(Calendar.MILLISECOND, 0)
                    }

                    if (!target.after(now)) {
                        target.add(Calendar.DAY_OF_YEAR, 1)
                    }

                    val diff =
                        target.timeInMillis - now.timeInMillis

                    val hours = diff / 3600000
                    val minutes = (diff % 3600000) / 60000
                    val seconds = (diff % 60000) / 1000

                    countdown = String.format(
                        Locale.getDefault(),
                        "%02d:%02d:%02d",
                        hours,
                        minutes,
                        seconds
                    )
                }
            } catch (e: Exception) {
                countdown = "--:--:--"
            }

            kotlinx.coroutines.delay(1000)
        }
    }

    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFF0B3D2E),
            contentColor = Color.White
        )
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                "अगली नमाज़: $prayerName",
                fontWeight = FontWeight.Bold
            )

            Text("नमाज़ का समय: $prayerTime")

            Text(
                countdown,
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold
            )

            Text("अगली नमाज़ तक बाकी समय")
        }
    }
}
