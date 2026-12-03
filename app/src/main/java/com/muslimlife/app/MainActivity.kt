package com.muslimlife.app
import android.Manifest
import androidx.compose.foundation.background
import androidx.compose.ui.platform.LocalContext
import android.location.Geocoder
import android.location.Location
import android.location.LocationListener
import android.os.Looper
import androidx.compose.ui.draw.clip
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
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
        // --- Pehle wale sab same rahenge ---
        "Home" to mapOf("English" to "Home", "Hindi" to "होम", "Urdu" to "صفحہ اول", "Arabic" to "الرئيسية", "Bengali" to "হোম", "Indonesian" to "Beranda", "Turkish" to "Ana Sayfa", "Malay" to "Laman Utama", "French" to "Accueil"),
        "Quran" to mapOf("English" to "Quran", "Hindi" to "कुरआन", "Urdu" to "قرآن", "Arabic" to "القرآن", "Bengali" to "কুরআন", "Indonesian" to "Al-Qur'an", "Turkish" to "Kur'an", "Malay" to "Al-Quran", "French" to "Coran"),
        "Tasbih" to mapOf("English" to "Tasbih", "Hindi" to "तस्बीह", "Urdu" to "تسبیح", "Arabic" to "التسبيح", "Bengali" to "তাসবিহ", "Indonesian" to "Tasbih", "Turkish" to "Tesbih", "Malay" to "Tasbih", "French" to "Tasbih"),
        "Settings" to mapOf("English" to "Settings", "Hindi" to "सेटिंग्स", "Urdu" to "ترتیبات", "Arabic" to "الإعدادات", "Bengali" to "সেটিংস", "Indonesian" to "Pengaturan", "Turkish" to "Ayarlar", "Malay" to "Tetapan", "French" to "Paramètres"),
        "Prayer Times" to mapOf("English" to "Prayer Times", "Hindi" to "नमाज़ का समय", "Urdu" to "نماز کے اوقات", "Arabic" to "مواقيت الصلاة", "Bengali" to "নামাজের সময়", "Indonesian" to "Waktu Salat", "Turkish" to "Namaz Vakitleri", "Malay" to "Waktu Solat", "French" to "Heures de prière"),
        "Location" to mapOf("English" to "Location", "Hindi" to "स्थान", "Urdu" to "مقام", "Arabic" to "الموقع", "Bengali" to "অবস্থান", "Indonesian" to "Lokasi", "Turkish" to "Konum", "Malay" to "Lokasi", "French" to "Lieu"),
        "Next Prayer" to mapOf("English" to "Next Prayer", "Hindi" to "अगली नमाज़", "Urdu" to "اگلی نماز", "Arabic" to "الصلاة القادمة", "Bengali" to "পরবর্তী নামাজ", "Indonesian" to "Salat berikutnya", "Turkish" to "Sonraki Namaz", "Malay" to "Solat Seterusnya", "French" to "Prochaine prière"),
        "Automatic" to mapOf("English" to "Automatic", "Hindi" to "ऑटोमैटिक", "Urdu" to "خودکار", "Arabic" to "تلقائي", "Bengali" to "স্বয়ংক্রিয়", "Indonesian" to "Otomatis", "Turkish" to "Otomatik", "Malay" to "Automatik", "French" to "Automatique"),
        "Manual" to mapOf("English" to "Manual", "Hindi" to "मैनुअल", "Urdu" to "دستی", "Arabic" to "يدوي", "Bengali" to "ম্যানুয়াল", "Indonesian" to "Manual", "Turkish" to "Manuel", "Malay" to "Manual", "French" to "Manuel"),
        "Notifications" to mapOf("English" to "Notifications", "Hindi" to "सूचनाएँ", "Urdu" to "اطلاعات", "Arabic" to "الإشعارات", "Bengali" to "বিজ্ঞপ্তি", "Indonesian" to "Notifikasi", "Turkish" to "Bildirimler", "Malay" to "Notifikasi", "French" to "Notifications"),
        "Ishraq" to mapOf("English" to "Ishraq", "Hindi" to "इशराक", "Urdu" to "اشراق", "Arabic" to "الإشراق", "Bengali" to "ইশরাক", "Indonesian" to "Isyraq", "Turkish" to "İşrak", "Malay" to "Isyraq", "French" to "Ishraq"),
        "Tahajjud" to mapOf("English" to "Tahajjud", "Hindi" to "तहज्जुद", "Urdu" to "تہجد", "Arabic" to "تهجد", "Bengali" to "তাহাজ্জুদ", "Indonesian" to "Tahajud", "Turkish" to "Teheccüd", "Malay" to "Tahajjud", "French" to "Tahajjud"),
        "Assalamu Alaikum" to mapOf("English" to "Assalamu Alaikum", "Hindi" to "अस्सलामु अलैकुम", "Urdu" to "السلام علیکم", "Arabic" to "السلام عليكم", "Bengali" to "আসসালামু আলাইকুম", "Indonesian" to "Assalamu Alaikum", "Turkish" to "Selamün Aleyküm", "Malay" to "Assalamualaikum", "French" to "Assalamu Alaikum"),
        "Language" to mapOf("English" to "Language", "Hindi" to "भाषा", "Urdu" to "زبان", "Arabic" to "اللغة", "Bengali" to "ভাষা", "Indonesian" to "Bahasa", "Turkish" to "Dil", "Malay" to "Bahasa", "French" to "Langue"),
        "Calculation method" to mapOf("English" to "Calculation method", "Hindi" to "समय गणना विधि", "Urdu" to "حساب کا طریقہ", "Arabic" to "طريقة الحساب", "Bengali" to "গণনার পদ্ধতি", "Indonesian" to "Metode perhitungan", "Turkish" to "Hesaplama yöntemi", "Malay" to "Kaedah pengiraan", "French" to "Méthode de calcul"),
        "Asr method" to mapOf("English" to "Asr method", "Hindi" to "असर विधि", "Urdu" to "عصر کا طریقہ", "Arabic" to "طريقة العصر", "Bengali" to "আসরের পদ্ধতি", "Indonesian" to "Metode Asar", "Turkish" to "İkindi yöntemi", "Malay" to "Kaedah Asar", "French" to "Méthode Asr"),
        "Save" to mapOf("English" to "Save", "Hindi" to "सेव करें", "Urdu" to "محفوظ کریں", "Arabic" to "حفظ", "Bengali" to "সংরক্ষণ", "Indonesian" to "Simpan", "Turkish" to "Kaydet", "Malay" to "Simpan", "French" to "Enregistrer"),

"Remaining Time" to mapOf(
    "English" to "Remaining Time", "Hindi" to "शेष समय", "Urdu" to "باقی وقت", "Arabic" to "الوقت المتبقي",
    "Bengali" to "অবশিষ্ট সময়", "Indonesian" to "Sisa Waktu", "Turkish" to "Kalan Süre", "Malay" to "Masa Berbaki", "French" to "Temps Restant"
),
"for" to mapOf(
    "English" to "for", "Hindi" to "के लिए", "Urdu" to "کے لیے", "Arabic" to "ل",
    "Bengali" to "জন্য", "Indonesian" to "untuk", "Turkish" to "için", "Malay" to "untuk", "French" to "pour"
),

// --- RAMZAN WALA JO HINDI DIKH RAHA HAI, ISKO REPLACE KARO ---
"Ramadan Settings" to mapOf(
    "English" to "Ramadan Settings", "Hindi" to "रमज़ान सेटिंग", "Urdu" to "رمضان سیٹنگ", "Arabic" to "إعدادات رمضان",
    "Bengali" to "রমজান সেটিংস", "Indonesian" to "Pengaturan Ramadhan", "Turkish" to "Ramazan Ayarları", "Malay" to "Tetapan Ramadhan", "French" to "Paramètres Ramadan"
),
"Sehri Time" to mapOf(
    "English" to "Sehri Time", "Hindi" to "सेहरी का समय", "Urdu" to "سحری کا وقت", "Arabic" to "وقت السحور",
    "Bengali" to "সেহরির সময়", "Indonesian" to "Waktu Sahur", "Turkish" to "Sahur Vakti", "Malay" to "Waktu Sahur", "French" to "Heure Sehri"
),
"Iftar Time" to mapOf(
    "English" to "Iftar Time", "Hindi" to "इफ्तार का समय", "Urdu" to "افطار کا وقت", "Arabic" to "وقت الإفطار",
    "Bengali" to "ইফতারের সময়", "Indonesian" to "Waktu Iftar", "Turkish" to "İftar Vakti", "Malay" to "Waktu Iftar", "French" to "Heure Iftar"
),
    "Save Ramadan Times" to mapOf(
    "English" to "Save Ramadan Times", "Hindi" to "रमज़ान समय सेव करें", "Urdu" to "رمضان کا وقت محفوظ کریں", "Arabic" to "حفظ أوقات رمضان",
    "Bengali" to "রমজানের সময় সংরক্ষণ করুন", "Indonesian" to "Simpan Waktu Ramadhan", "Turkish" to "Ramazan Vakitlerini Kaydet", "Malay" to "Simpan Waktu Ramadhan", "French" to "Enregistrer les horaires Ramadan"
),
        "AM" to mapOf("English" to "AM", "Hindi" to "सुबह", "Urdu" to "صبح", "Arabic" to "صباحا", "Bengali" to "সকাল", "Indonesian" to "Pagi", "Turkish" to "ÖÖ", "Malay" to "PG", "French" to "AM"),
        "PM" to mapOf("English" to "PM", "Hindi" to "शाम", "Urdu" to "شام", "Arabic" to "مساء", "Bengali" to "বিকাল", "Indonesian" to "Sore", "Turkish" to "ÖS", "Malay" to "PTG", "French" to "PM"),
        "Jamaat Time" to mapOf("English" to "Jamaat Time", "Hindi" to "जमात का समय", "Urdu" to "جماعت کا وقت", "Arabic" to "وقت الجماعة", "Bengali" to "জামাতের সময়", "Indonesian" to "Waktu Jamaah", "Turkish" to "Cemaat Vakti", "Malay" to "Waktu Jemaah", "French" to "Heure de Jamaat"),
        "Ramadan" to mapOf("English" to "Ramadan", "Hindi" to "रमज़ान", "Urdu" to "رمضان", "Arabic" to "رمضان", "Bengali" to "রমজান", "Indonesian" to "Ramadan", "Turkish" to "Ramazan", "Malay" to "Ramadan", "French" to "Ramadan"),
        "Sehri" to mapOf("English" to "Sehri", "Hindi" to "सेहरी", "Urdu" to "سحری", "Arabic" to "السحور", "Bengali" to "সেহরি", "Indonesian" to "Sahur", "Turkish" to "Sahur", "Malay" to "Sahur", "French" to "Suhur"),
        "Iftar" to mapOf("English" to "Iftar", "Hindi" to "इफ्तार", "Urdu" to "افطار", "Arabic" to "الإفطار", "Bengali" to "ইফতার", "Indonesian" to "Buka Puasa", "Turkish" to "İftar", "Malay" to "Berbuka", "French" to "Iftar"),
        "Digital Tasbih" to mapOf("English" to "Digital Tasbih", "Hindi" to "डिजिटल तस्बीह", "Urdu" to "ڈیجیٹل تسبیح", "Arabic" to "التسبيح الرقمي", "Bengali" to "ডিজিটাল তাসবিহ", "Indonesian" to "Tasbih Digital", "Turkish" to "Dijital Tesbih", "Malay" to "Tasbih Digital", "French" to "Tasbih Numérique"),
        "Count Tasbih" to mapOf("English" to "Count Tasbih", "Hindi" to "तस्बीह गिनें", "Urdu" to "تسبیح گنیں", "Arabic" to "عد التسبيح", "Bengali" to "তাসবিহ গুনুন", "Indonesian" to "Hitung Tasbih", "Turkish" to "Tesbih Say", "Malay" to "Kira Tasbih", "French" to "Compter Tasbih"),
        "Reset" to mapOf("English" to "Reset", "Hindi" to "रीसेट", "Urdu" to "ری سیٹ", "Arabic" to "إعادة", "Bengali" to "রিসেট", "Indonesian" to "Atur Ulang", "Turkish" to "Sıfırla", "Malay" to "Set Semula", "French" to "Réinitialiser"),
        "Goal" to mapOf("English" to "Goal", "Hindi" to "लक्ष्य", "Urdu" to "ہدف", "Arabic" to "الهدف", "Bengali" to "লক্ষ্য", "Indonesian" to "Target", "Turkish" to "Hedef", "Malay" to "Sasaran", "French" to "Objectif"),
        "Qibla Direction" to mapOf("English" to "Qibla Direction", "Hindi" to "क़िबला दिशा", "Urdu" to "قبلہ سمت", "Arabic" to "اتجاه القبلة", "Bengali" to "কিবলা দিক", "Indonesian" to "Arah Kiblat", "Turkish" to "Kıble Yönü", "Malay" to "Arah Kiblat", "French" to "Direction Qibla"),
        "Search City" to mapOf("English" to "Search City", "Hindi" to "शहर खोजें", "Urdu" to "شہر تلاش کریں", "Arabic" to "ابحث عن مدينة", "Bengali" to "শহর খুঁজুন", "Indonesian" to "Cari Kota", "Turkish" to "Şehir Ara", "Malay" to "Cari Bandar", "French" to "Chercher Ville"),
        "Save Location" to mapOf("English" to "Save Location", "Hindi" to "स्थान सेव करें", "Urdu" to "مقام محفوظ کریں", "Arabic" to "حفظ الموقع", "Bengali" to "অবস্থান সংরক্ষণ করুন", "Indonesian" to "Simpan Lokasi", "Turkish" to "Konumu Kaydet", "Malay" to "Simpan Lokasi", "French" to "Enregistrer Lieu"),
        "Auto Location" to mapOf("English" to "Auto Detect Location", "Hindi" to "ऑटो लोकेशन पहचानें", "Urdu" to "خودکار مقام", "Arabic" to "كشف الموقع تلقائيا", "Bengali" to "অটো লোকেশন", "Indonesian" to "Deteksi Lokasi Otomatis", "Turkish" to "Otomatik Konum", "Malay" to "Kesan Lokasi Auto", "French" to "Détection Auto"),
        "Turn On Prayer Notification" to mapOf("English" to "Turn On Prayer Notification", "Hindi" to "नमाज़ Notification चालू करें", "Urdu" to "نماز نوٹیفکیشن آن کریں", "Arabic" to "تشغيل إشعار الصلاة", "Bengali" to "নামাজ নোটিফিকেশন চালু করুন", "Indonesian" to "Nyalakan Notifikasi Salat", "Turkish" to "Namaz Bildirimini Aç", "Malay" to "Hidupkan Notifikasi Solat", "French" to "Activer Notif. Prière"),
        "Send Test Notification" to mapOf("English" to "Send Test Notification", "Hindi" to "Test Notification भेजें", "Urdu" to "ٹیسٹ نوٹیفکیشن بھیجیں", "Arabic" to "إرسال إشعار تجريبي", "Bengali" to "টেস্ট নোটিফিকেশন পাঠান", "Indonesian" to "Kirim Notifikasi Uji", "Turkish" to "Test Bildirimi Gönder", "Malay" to "Hantar Notifikasi Ujian", "French" to "Envoyer Notif. Test"),
        "Hijri Calendar" to mapOf("English" to "Islamic Calendar", "Hindi" to "इस्लामी कैलेंडर", "Urdu" to "اسلامی کیلنڈر", "Arabic" to "التقويم الهجري", "Bengali" to "ইসলামিক ক্যালেন্ডার", "Indonesian" to "Kalender Hijriah", "Turkish" to "Hicri Takvim", "Malay" to "Kalendar Hijrah", "French" to "Calendrier Hijri"),
        "More" to mapOf("English" to "More", "Hindi" to "और", "Urdu" to "مزید", "Arabic" to "المزيد", "Bengali" to "আরও", "Indonesian" to "Lainnya", "Turkish" to "Daha Fazla", "Malay" to "Lagi", "French" to "Plus"),
        "Check Location" to mapOf("English" to "Check location in More", "Hindi" to "समय निकालने के लिए More में स्थान जाँचें।", "Urdu" to "مزید میں مقام چیک کریں", "Arabic" to "تحقق من الموقع", "Bengali" to "More এ অবস্থান দেখুন", "Indonesian" to "Cek lokasi di Lainnya", "Turkish" to "Konumu kontrol et", "Malay" to "Semak lokasi", "French" to "Vérifier lieu"),
"Notification ON" to mapOf("English" to "Notifications ON", "Hindi" to "सूचनाएँ चालू", "Urdu" to "اطلاعات آن", "Arabic" to "الإشعارات مفعلة", "Bengali" to "বিজ্ঞপ্তি চালু", "Indonesian" to "Notifikasi aktif", "Turkish" to "Bildirimler açık", "Malay" to "Notifikasi aktif", "French" to "Notifications activées"),
"Notification OFF" to mapOf("English" to "Notifications OFF", "Hindi" to "सूचनाएँ बंद", "Urdu" to "اطلاعات بند", "Arabic" to "الإشعارات متوقفة", "Bengali" to "বিজ্ঞপ্তি বন্ধ", "Indonesian" to "Notifikasi nonaktif", "Turkish" to "Bildirimler kapalı", "Malay" to "Notifikasi dimatikan", "French" to "Notifications désactivées"),
        "Set Time" to mapOf("English" to "Set", "Hindi" to "सेट करें", "Urdu" to "سیٹ کریں", "Arabic" to "ضبط", "Bengali" to "সেট করুন", "Indonesian" to "Atur", "Turkish" to "Ayarla", "Malay" to "Tetapkan", "French" to "Définir"),
        "Choose Time" to mapOf("English" to "Choose Time", "Hindi" to "समय चुनें", "Urdu" to "وقت منتخب کریں", "Arabic" to "اختر الوقت", "Bengali" to "সময় বেছে নিন", "Indonesian" to "Pilih Waktu", "Turkish" to "Saat Seç", "Malay" to "Pilih Masa", "French" to "Choisir Heure"),
        "Fajr" to mapOf("English" to "Fajr", "Hindi" to "फ़ज्र", "Urdu" to "فجر", "Arabic" to "الفجر", "Bengali" to "ফজর", "Indonesian" to "Subuh", "Turkish" to "İmsak", "Malay" to "Subuh", "French" to "Fajr"),
        "Dhuhr" to mapOf("English" to "Dhuhr", "Hindi" to "ज़ुहर", "Urdu" to "ظہر", "Arabic" to "الظهر", "Bengali" to "যোহর", "Indonesian" to "Zuhur", "Turkish" to "Öğle", "Malay" to "Zohor", "French" to "Dhuhr"),
        "Asr" to mapOf("English" to "Asr", "Hindi" to "अस्र", "Urdu" to "عصر", "Arabic" to "العصر", "Bengali" to "আসর", "Indonesian" to "Asar", "Turkish" to "İkindi", "Malay" to "Asar", "French" to "Asr"),
        "Maghrib" to mapOf("English" to "Maghrib", "Hindi" to "मग़रिब", "Urdu" to "مغرب", "Arabic" to "المغرب", "Bengali" to "মাগরিব", "Indonesian" to "Maghrib", "Turkish" to "Akşam", "Malay" to "Maghrib", "French" to "Maghrib"),
        "Isha" to mapOf("English" to "Isha", "Hindi" to "ईशा", "Urdu" to "عشاء", "Arabic" to "العشاء", "Bengali" to "ইশা", "Indonesian" to "Isya", "Turkish" to "Yatsı", "Malay" to "Isyak", "French" to "Isha"),
        "Sunrise" to mapOf("English" to "Sunrise", "Hindi" to "सूर्योदय", "Urdu" to "طلوع آفتاب", "Arabic" to "الشروق", "Bengali" to "সূর্যোদয়", "Indonesian" to "Matahari Terbit", "Turkish" to "Güneş Doğuşu", "Malay" to "Matahari Terbit", "French" to "Lever du Soleil"),
        "MashaAllah Goal Done" to mapOf("English" to "MashaAllah! Goal completed.", "Hindi" to "माशाअल्लाह! आपका लक्ष्य पूरा हुआ।", "Urdu" to "ماشاءاللہ! ہدف مکمل ہوا۔", "Arabic" to "ما شاء الله! تم الهدف.", "Bengali" to "মাশাআল্লাহ! লক্ষ্য পূরণ হয়েছে।", "Indonesian" to "MasyaAllah! Target tercapai.", "Turkish" to "Maşallah! Hedef tamamlandı.", "Malay" to "MasyaAllah! Sasaran tercapai.", "French" to "MachaAllah! Objectif atteint."),
"Back" to mapOf("English" to "Back", "Hindi" to "वापस", "Urdu" to "واپس", "Arabic" to "رجوع", "Bengali" to "ফিরে যান", "Indonesian" to "Kembali", "Turkish" to "Geri", "Malay" to "Kembali", "French" to "Retour"),
"Page Quran" to mapOf("English" to "Page Quran", "Hindi" to "पेज वाला कुरआन", "Urdu" to "صفحہ والا قرآن", "Arabic" to "قرآن الصفحات", "Bengali" to "পেজ কুরআন", "Indonesian" to "Al-Qur'an Halaman", "Turkish" to "Sayfa Kur'an", "Malay" to "Al-Quran Halaman", "French" to "Coran par Page"),
"Text Quran" to mapOf("English" to "Text Quran", "Hindi" to "टेक्स्ट वाला कुरआन", "Urdu" to "ٹیکسٹ والا قرآن", "Arabic" to "قرآن النص", "Bengali" to "টেক্সট কুরআন", "Indonesian" to "Al-Qur'an Teks", "Turkish" to "Metin Kur'an", "Malay" to "Al-Quran Teks", "French" to "Coran Texte"),
"Read Quran" to mapOf("English" to "Read Quran", "Hindi" to "कुरआन पढ़ें", "Urdu" to "قرآن پڑھیں", "Arabic" to "اقرأ القرآن", "Bengali" to "কুরআন পড়ুন", "Indonesian" to "Baca Al-Qur'an", "Turkish" to "Kur'an Oku", "Malay" to "Baca Al-Quran", "French" to "Lire Coran"),
"Read Quran Info" to mapOf("English" to "Choose your method. Page mode or Surah wise.", "Hindi" to "अपनी पसंद का तरीका चुनें।", "Urdu" to "اپنا پسندیدہ طریقہ منتخب کریں۔", "Arabic" to "اختر طريقتك المفضلة.", "Bengali" to "আপনার পছন্দের পদ্ধতি বেছে নিন।", "Indonesian" to "Pilih cara favoritmu.", "Turkish" to "Tercih ettiğin yöntemi seç.", "Malay" to "Pilih cara kegemaran anda.", "French" to "Choisissez votre méthode."),
"Sehri Iftar Info" to mapOf("English" to "Sehri ends before Fajr, Iftar at Maghrib. Confirm with local masjid.", "Hindi" to "सेहरी फ़ज्र से पहले, इफ्तार मग़रिब पर। मस्जिद से पुष्टि करें।", "Urdu" to "سحری فجر سے پہلے، افطار مغرب پر۔ مسجد سے تصدیق کریں۔", "Arabic" to "السحور قبل الفجر والإفطار عند المغرب.", "Bengali" to "সেহরি ফজরের আগে, ইফতার মাগরিবে।", "Indonesian" to "Sahur sebelum Subuh, Buka saat Maghrib.", "Turkish" to "Sahur imsaktan önce, iftar akşamda.", "Malay" to "Sahur sebelum Subuh, Berbuka waktu Maghrib.", "French" to "Suhur avant Fajr, Iftar au Maghrib."),
"Niyyat" to mapOf("English" to "Niyyat of Roza", "Hindi" to "रोज़े की नीयत", "Urdu" to "روزے کی نیت", "Arabic" to "نية الصوم", "Bengali" to "রোজার নিয়ত", "Indonesian" to "Niat Puasa", "Turkish" to "Oruç Niyeti", "Malay" to "Niat Puasa", "French" to "Intention du Jeûne"),
"Niyyat Info" to mapOf("English" to "Niyyat is intention of heart.", "Hindi" to "नीयत दिल के इरादे का नाम है।", "Urdu" to "نیت دل کے ارادے کا نام ہے۔", "Arabic" to "النية محلها القلب.", "Bengali" to "নিয়ত হল মনের ইচ্ছা।", "Indonesian" to "Niat adalah niat di hati.", "Turkish" to "Niyet kalbin niyetidir.", "Malay" to "Niat adalah niat di hati.", "French" to "L'intention est dans le cœur."),
"Iftar Dua" to mapOf("English" to "Iftar Dua", "Hindi" to "इफ्तार की दुआ", "Urdu" to "افطار کی دعا", "Arabic" to "دعاء الإفطار", "Bengali" to "ইফতারের দোয়া", "Indonesian" to "Doa Buka Puasa", "Turkish" to "İftar Duası", "Malay" to "Doa Berbuka", "French" to "Dua d'Iftar"),
"Choose City" to mapOf("English" to "Choose correct city below", "Hindi" to "नीचे से सही शहर चुनो", "Urdu" to "نیچے سے صحیح شہر چنیں", "Arabic" to "اختر المدينة الصحيحة", "Bengali" to "নিচে থেকে সঠিক শহর বেছে নিন", "Indonesian" to "Pilih kota yang benar di bawah", "Turkish" to "Aşağıdan doğru şehri seç", "Malay" to "Pilih bandar yang betul", "French" to "Choisir la bonne ville"),
"City Not Found" to mapOf("English" to "City not found", "Hindi" to "शहर नहीं मिला", "Urdu" to "شہر نہیں ملا", "Arabic" to "المدينة غير موجودة", "Bengali" to "শহর পাওয়া যায়নি", "Indonesian" to "Kota tidak ditemukan", "Turkish" to "Şehir bulunamadı", "Malay" to "Bandar tidak ditemui", "French" to "Ville introuvable"),
"Enter City Name" to mapOf("English" to "Enter city name first", "Hindi" to "पहले शहर का नाम लिखें", "Urdu" to "پہلے شہر کا نام لکھیں", "Arabic" to "أدخل اسم المدينة أولا", "Bengali" to "আগে শহরের নাম লিখুন", "Indonesian" to "Masukkan nama kota dulu", "Turkish" to "Önce şehir adını yaz", "Malay" to "Masukkan nama bandar dulu", "French" to "Entrez le nom de la ville"),
"Enter Valid Lat Lon" to mapOf("English" to "Enter valid Latitude/Longitude", "Hindi" to "सही Latitude/Longitude दर्ज करें", "Urdu" to "درست عرض و طول درج کریں", "Arabic" to "أدخل خطوطا صحيحة", "Bengali" to "সঠিক অক্ষাংশ/দ্রাঘিমা দিন", "Indonesian" to "Masukkan Lat/Lon yang valid", "Turkish" to "Geçerli Enlem/Boylam gir", "Malay" to "Masukkan Lat/Lon yang sah", "French" to "Entrez Lat/Lon valide"),
"City Search Error" to mapOf("English" to "Error in searching city", "Hindi" to "शहर खोजने में समस्या हुई", "Urdu" to "شہر تلاش میں مسئلہ ہوا", "Arabic" to "خطأ في البحث", "Bengali" to "শহর খুঁজতে সমস্যা হয়েছে", "Indonesian" to "Error mencari kota", "Turkish" to "Şehir aramada hata", "Malay" to "Ralat mencari bandar", "French" to "Erreur de recherche"),
"फ़ज्र" to mapOf("English" to "Fajr", "Hindi" to "फ़ज्र", "Urdu" to "فجر", "Arabic" to "الفجر", "Bengali" to "ফজর", "Indonesian" to "Subuh", "Turkish" to "İmsak", "Malay" to "Subuh", "French" to "Fajr"),
"ज़ुहर" to mapOf("English" to "Dhuhr", "Hindi" to "ज़ुहर", "Urdu" to "ظہر", "Arabic" to "الظهر", "Bengali" to "যোহর", "Indonesian" to "Zuhur", "Turkish" to "Öğle", "Malay" to "Zohor", "French" to "Dhuhr"),
"अस्र" to mapOf("English" to "Asr", "Hindi" to "अस्र", "Urdu" to "عصر", "Arabic" to "العصر", "Bengali" to "আসর", "Indonesian" to "Asar", "Turkish" to "İkindi", "Malay" to "Asar", "French" to "Asr"),
"मग़रिब" to mapOf("English" to "Maghrib", "Hindi" to "मग़रिब", "Urdu" to "مغرب", "Arabic" to "المغرب", "Bengali" to "মাগরিব", "Indonesian" to "Maghrib", "Turkish" to "Akşam", "Malay" to "Maghrib", "French" to "Maghrib"),
"ईशा" to mapOf("English" to "Isha", "Hindi" to "ईशा", "Urdu" to "عشاء", "Arabic" to "العشاء", "Bengali" to "ইশা", "Indonesian" to "Isya", "Turkish" to "Yatsı", "Malay" to "Isyak", "French" to "Isha"),
"सूर्योदय" to mapOf("English" to "Sunrise", "Hindi" to "सूर्योदय", "Urdu" to "طلوع آفتاب", "Arabic" to "الشروق", "Bengali" to "সূর্যোদয়", "Indonesian" to "Matahari Terbit", "Turkish" to "Güneş Doğuşu", "Malay" to "Matahari Terbit", "French" to "Lever du Soleil"),
           "MUSLIM_WORLD_LEAGUE" to mapOf("English" to "Muslim World League", "Hindi" to "मुस्लिम वर्ल्ड लीग", "Urdu" to "مسلم ورلڈ لیگ", "Arabic" to "رابطة العالم الإسلامي", "Bengali" to "মুসলিম ওয়ার্ল্ড লীগ", "Indonesian" to "Muslim World League", "Turkish" to "Müslüman Dünya Ligi", "Malay" to "Liga Dunia Muslim", "French" to "Ligue Islamique Mondiale"),
        "HANAFI" to mapOf("English" to "Hanafi", "Hindi" to "हनफ़ी", "Urdu" to "حنفی", "Arabic" to "حنفي", "Bengali" to "হানাফি", "Indonesian" to "Hanafi", "Turkish" to "Hanefi", "Malay" to "Hanafi", "French" to "Hanafi"),
        "SHAFI" to mapOf("English" to "Shafi", "Hindi" to "शाफ़ी", "Urdu" to "شافعی", "Arabic" to "شافعي", "Bengali" to "শাফি", "Indonesian" to "Syafi'i", "Turkish" to "Şafii", "Malay" to "Syafie", "French" to "Shafi"),
        "EGYPTIAN" to mapOf("English" to "Egyptian", "Hindi" to "मिस्री", "Urdu" to "مصری", "Arabic" to "مصري", "Bengali" to "মিশরীয়", "Indonesian" to "Mesir", "Turkish" to "Mısır", "Malay" to "Mesir", "French" to "Égyptien"),
        "KARACHI" to mapOf("English" to "Karachi", "Hindi" to "कराची", "Urdu" to "کراچی", "Arabic" to "كراتشي", "Bengali" to "করাচি", "Indonesian" to "Karachi", "Turkish" to "Karaçi", "Malay" to "Karachi", "French" to "Karachi"),
        "UMM_AL_QURA" to mapOf("English" to "Umm Al-Qura", "Hindi" to "उम्म अल-कुरा", "Urdu" to "ام القریٰ", "Arabic" to "أم القرى", "Bengali" to "উম্ম আল-কুরা", "Indonesian" to "Umm Al-Qura", "Turkish" to "Ümmü'l-Kura", "Malay" to "Umm Al-Qura", "French" to "Oumm Al-Qura"),
        "DUBAI" to mapOf("English" to "Dubai", "Hindi" to "दुबई", "Urdu" to "دبئی", "Arabic" to "دبي", "Bengali" to "দুবাই", "Indonesian" to "Dubai", "Turkish" to "Dubai", "Malay" to "Dubai", "French" to "Dubaï"),
        "QATAR" to mapOf("English" to "Qatar", "Hindi" to "क़तर", "Urdu" to "قطر", "Arabic" to "قطر", "Bengali" to "কাতার", "Indonesian" to "Qatar", "Turkish" to "Katar", "Malay" to "Qatar", "French" to "Qatar"),
        "KUWAIT" to mapOf("English" to "Kuwait", "Hindi" to "कुवैत", "Urdu" to "کویت", "Arabic" to "الكويت", "Bengali" to "কুয়েত", "Indonesian" to "Kuwait", "Turkish" to "Kuveyt", "Malay" to "Kuwait", "French" to "Koweït"),
        "SINGAPORE" to mapOf("English" to "Singapore", "Hindi" to "सिंगापुर", "Urdu" to "سنگاپور", "Arabic" to "سنغافورة", "Bengali" to "সিঙ্গাপুর", "Indonesian" to "Singapura", "Turkish" to "Singapur", "Malay" to "Singapura", "French" to "Singapour"),
        "NORTH_AMERICA" to mapOf("English" to "North America", "Hindi" to "उत्तरी अमेरिका", "Urdu" to "شمالی امریکہ", "Arabic" to "أمريكا الشمالية", "Bengali" to "উত্তর আমেরিকা", "Indonesian" to "Amerika Utara", "Turkish" to "Kuzey Amerika", "Malay" to "Amerika Utara", "French" to "Amérique du Nord"),
    )
    return translations[key]?.get(language) ?: key
}
fun localizeNumbers(text: String, language: String): String {
    // Hindi - देवनागरी नंबर
    if (language == "Hindi") {
        return text.replace("0","०").replace("1","१").replace("2","२").replace("3","३").replace("4","४").replace("5","५").replace("6","६").replace("7","७").replace("8","८").replace("9","९").replace("AM","सुबह").replace("PM","शाम")
    }
    // Urdu - اردو نمبر
    if (language == "Urdu") {
        return text.replace("0","۰").replace("1","۱").replace("2","۲").replace("3","۳").replace("4","۴").replace("5","۵").replace("6","۶").replace("7","۷").replace("8","۸").replace("9","۹").replace("AM","صبح").replace("PM","شام")
    }
    // Arabic - أرقام عربية
    if (language == "Arabic") {
        return text.replace("0","٠").replace("1","١").replace("2","٢").replace("3","٣").replace("4","٤").replace("5","٥").replace("6","٦").replace("7","٧").replace("8","٨").replace("9","٩").replace("AM","صباحا").replace("PM","مساء")
    }
    // Bengali - বাংলা নম্বর
    if (language == "Bengali") {
        return text.replace("0","০").replace("1","১").replace("2","২").replace("3","৩").replace("4","৪").replace("5","৫").replace("6","৬").replace("7","৭").replace("8","৮").replace("9","৯").replace("AM","সকাল").replace("PM","বিকাল")
    }
    // Baaki 5 bhasha me English number hi rehta hai
    // English, Indonesian, Turkish, Malay, French -> 0 1 2 3 same rahega
    return text
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val prefs = getSharedPreferences("muslim_life", MODE_PRIVATE)

        setContent {
            MaterialTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    // AppContent() ko yahan se hata do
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
    // 1. TOP WALA CARD - Assalamu Alaikum + Location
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

    // 2. PRAYER TIMES CARD
    Card(colors = CardDefaults.cardColors(containerColor = Color(0xCC0B3D2E), contentColor = Color.White), border = BorderStroke(1.dp, Color(0xFFD4AF37))) {
        Column(Modifier.fillMaxWidth().padding(16.dp)) {
            Text(translateText("Prayer Times", selectedLanguage), style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            Text("${translateText("Location", selectedLanguage)}: $city")
            Text(
                text = if (manual) "${translateText("Prayer Times", selectedLanguage)}: ${translateText("Manual", selectedLanguage)}" else "${translateText("Prayer Times", selectedLanguage)}: ${translateText("Automatic", selectedLanguage)}",
                color = if (manual) Color.Red else Color.Green
            )

            if (prayerRows.isEmpty()) {
                Text(translateText("Check Location", selectedLanguage))
            } else {
                prayerRows.forEach { PrayerRow(it.first, it.second.ifBlank { translateText("Set Time", selectedLanguage) }, selectedLanguage) }
            }

            Spacer(modifier = Modifier.height(8.dp))

            // JAMAAT TIME - Ab 9 bhasha me
            Text("🕌 ${translateText("Jamaat Time", selectedLanguage)}", fontWeight = FontWeight.Bold, color = Color(0xFFD4AF37))
            if (jamaatManual) {
                listOf("फ़ज्र" to jamaatFajr, "ज़ुहर" to jamaatDhuhr, "अस्र" to jamaatAsr, "मग़रिब" to jamaatMaghrib, "ईशा" to jamaatIsha).forEach { row ->
                    Row(Modifier.fillMaxWidth().padding(vertical = 2.dp), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text("${translateText(row.first, selectedLanguage)} ${translateText("Jamaat Time", selectedLanguage)}", color = Color.White)
                        Text(row.second.ifBlank { translateText("Set Time", selectedLanguage) }, fontWeight = FontWeight.Bold, color = Color.White)
                    }
                }
            } else {
                prayerRows.forEach { row ->
                    val gap = when(row.first) { "फ़ज्र" -> 20; "ज़ुहर" -> 15; "अस्र" -> 15; "मग़रिब" -> 5; "ईशा" -> 15; else -> 0 }
                    if (gap > 0 && row.second.isNotBlank()) {
                        Row(Modifier.fillMaxWidth().padding(vertical = 2.dp), horizontalArrangement = Arrangement.SpaceBetween) {
                            Text("${translateText(row.first, selectedLanguage)} ${translateText("Jamaat Time", selectedLanguage)}", color = Color.White)
                            Text(addMinutes(row.second, gap), fontWeight = FontWeight.Bold, color = Color.White)
                        }
                    }
                }
            }

            // ISHRAQ
            Row(Modifier.fillMaxWidth().padding(vertical = 4.dp), horizontalArrangement = Arrangement.SpaceBetween) {
                Text("🌅 ${translateText("Ishraq", selectedLanguage)}", color = Color.White)
                Text(ishraq, fontWeight = FontWeight.Bold, color = Color(0xFFD4AF37))
            }
            // TAHAJJUD
            Row(Modifier.fillMaxWidth().padding(vertical = 4.dp), horizontalArrangement = Arrangement.SpaceBetween) {
                Text("🌙 ${translateText("Tahajjud", selectedLanguage)}", color = Color.White)
                Text(tahajjud, fontWeight = FontWeight.Bold, color = Color(0xFFD4AF37))
            }

            Button(onClick = {
                jamaatManual = !jamaatManual
                prefs.edit().putBoolean("jamaat_manual", jamaatManual).apply()
            }, modifier = Modifier.fillMaxWidth()) {
                Text(if (jamaatManual) "${translateText("Jamaat Time", selectedLanguage)}: ${translateText("Automatic", selectedLanguage)}" else "${translateText("Jamaat Time", selectedLanguage)}: ${translateText("Manual", selectedLanguage)}")
            }
            if (jamaatManual) {
                TimeField("${translateText("Fajr", selectedLanguage)} ${translateText("Jamaat Time", selectedLanguage)}", jamaatFajr) { jamaatFajr = it }
                TimeField("${translateText("Dhuhr", selectedLanguage)} ${translateText("Jamaat Time", selectedLanguage)}", jamaatDhuhr) { jamaatDhuhr = it }
                TimeField("${translateText("Asr", selectedLanguage)} ${translateText("Jamaat Time", selectedLanguage)}", jamaatAsr) { jamaatAsr = it }
                TimeField("${translateText("Maghrib", selectedLanguage)} ${translateText("Jamaat Time", selectedLanguage)}", jamaatMaghrib) { jamaatMaghrib = it }
                TimeField("${translateText("Isha", selectedLanguage)} ${translateText("Jamaat Time", selectedLanguage)}", jamaatIsha) { jamaatIsha = it }
                Button(onClick = {
                    prefs.edit().putString("jamaat_fajr", jamaatFajr).putString("jamaat_dhuhr", jamaatDhuhr).putString("jamaat_asr", jamaatAsr).putString("jamaat_maghrib", jamaatMaghrib).putString("jamaat_isha", jamaatIsha).apply()
                    gpsMessage = "✅ ${translateText("Jamaat Time", selectedLanguage)} ${translateText("Save", selectedLanguage)}"
                }, modifier = Modifier.fillMaxWidth()) { Text("💾 ${translateText("Jamaat Time", selectedLanguage)} ${translateText("Save", selectedLanguage)}") }
            }

            HorizontalDivider()
           Text(localizeNumbers("${translateText("Next Prayer", selectedLanguage)}: ${translateText(nextPrayer, selectedLanguage)}", selectedLanguage), fontWeight = FontWeight.Bold, color = Color(0xFFD4AF37))
            val nextRowForCountdown = when {
                nextPrayer.contains("फ़ज्र") -> prayerRows.firstOrNull { it.first == "फ़ज्र" }
                nextPrayer.contains("ज़ुहर") -> prayerRows.firstOrNull { it.first == "ज़ुहर" }
                nextPrayer.contains("अस्र") -> prayerRows.firstOrNull { it.first == "अस्र" }
                nextPrayer.contains("मग़रिब") -> prayerRows.firstOrNull { it.first == "मग़रिब" }
                nextPrayer.contains("ईशा") -> prayerRows.firstOrNull { it.first == "ईशा" }
                else -> prayerRows.firstOrNull { it.first == "फ़ज्र" }
            }
            if (nextRowForCountdown != null && nextRowForCountdown.second.isNotBlank()) {
                Spacer(modifier = Modifier.height(8.dp))
               PrayerCountdown(prayerName = translateText(nextRowForCountdown.first, selectedLanguage), prayerTime = nextRowForCountdown.second, selectedLanguage = selectedLanguage)
            Text(if (manual) translateText("Manual", selectedLanguage) else translateText("Automatic", selectedLanguage), color = Color.Gray)
        }
    }
    }

    // 3. NOTIFICATION CARD
    Card(modifier = Modifier.fillMaxWidth()) {
        Row(Modifier.fillMaxWidth().padding(16.dp), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
            Column {
                Text("🔔 ${translateText("Notifications", selectedLanguage)}", fontWeight = FontWeight.Bold)
                Text(if (notificationsEnabled) translateText("Notification ON", selectedLanguage) else translateText("Notification OFF", selectedLanguage), style = MaterialTheme.typography.bodySmall)
            }
            Switch(checked = notificationsEnabled, onCheckedChange = {
                notificationsEnabled = it
                prefs.edit().putBoolean("notifications_enabled", it).apply()
                if (!it) { listOf("फ़ज्र","ज़ुहर","अस्र","मग़रिब","ईशा").forEach { name -> PrayerReminderScheduler.cancel(context, name) } }
            })
        }
    }
    Button(onClick = { if (android.os.Build.VERSION.SDK_INT >= 33) { notificationPermissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS) } }, modifier = Modifier.fillMaxWidth()) { Text(translateText("Turn On Prayer Notification", selectedLanguage)) }
    Button(onClick = { try { showPrayerNotification(context, "Test"); gpsMessage = "✅" } catch (e: SecurityException) { } }, modifier = Modifier.fillMaxWidth()) { Text(translateText("Send Test Notification", selectedLanguage)) }

   InfoCard(translateText("Ishraq", selectedLanguage), localizeNumbers(ishraq, selectedLanguage))
InfoCard(translateText("Tahajjud", selectedLanguage), localizeNumbers(tahajjud, selectedLanguage))

    Button(onClick = { tahajjudManual = !tahajjudManual; prefs.edit().putBoolean("tahajjud_manual", tahajjudManual).apply() }, modifier = Modifier.fillMaxWidth()) {
        Text(if (tahajjudManual) "${translateText("Tahajjud", selectedLanguage)}: ${translateText("Automatic", selectedLanguage)}" else "${translateText("Tahajjud", selectedLanguage)}: ${translateText("Manual", selectedLanguage)}")
    }
    if (tahajjudManual) {
       TimeField("${translateText("Tahajjud", selectedLanguage)}", manualTahajjud, selectedLanguage) { manualTahajjud = it }
        Button(onClick = { prefs.edit().putString("manual_tahajjud", manualTahajjud).putBoolean("tahajjud_manual", true).apply() }, modifier = Modifier.fillMaxWidth()) { Text("${translateText("Tahajjud", selectedLanguage)} ${translateText("Save", selectedLanguage)}") }
    }

    Button(onClick = { manual = !manual; onSaveManual(manual, listOf(manualFajr, manualDhuhr, manualAsr, manualMaghrib, manualIsha)) }, modifier = Modifier.fillMaxWidth()) {
        Text(if (manual) "${translateText("Prayer Times", selectedLanguage)}: ${translateText("Automatic", selectedLanguage)}" else "${translateText("Prayer Times", selectedLanguage)}: ${translateText("Manual", selectedLanguage)}")
    }
   if (manual) {
        TimeField(translateText("Fajr", selectedLanguage), manualFajr, selectedLanguage) { manualFajr = it }
        TimeField(translateText("Dhuhr", selectedLanguage), manualDhuhr, selectedLanguage) { manualDhuhr = it }
        TimeField(translateText("Asr", selectedLanguage), manualAsr, selectedLanguage) { manualAsr = it }
        TimeField(translateText("Maghrib", selectedLanguage), manualMaghrib, selectedLanguage) { manualMaghrib = it }
        TimeField(translateText("Isha", selectedLanguage), manualIsha, selectedLanguage) { manualIsha = it }
        Button(onClick = { onSaveManual(true, listOf(manualFajr, manualDhuhr, manualAsr, manualMaghrib, manualIsha)) }, modifier = Modifier.fillMaxWidth()) { Text("${translateText("Prayer Times", selectedLanguage)} ${translateText("Save", selectedLanguage)}") }
    }
}
            "Quran" -> {
    Text(translateText("Quran", selectedLanguage), style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
    QuranPageViewer()
}

"Tasbih" -> {
    Text(translateText("Digital Tasbih", selectedLanguage), style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
    Card {
        Column(Modifier.fillMaxWidth().padding(20.dp), horizontalAlignment = Alignment.CenterHorizontally) {
            Text("$count", style = MaterialTheme.typography.displayLarge, fontWeight = FontWeight.Bold)
            Text("${translateText("Goal", selectedLanguage)}: $goal")
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                listOf(33, 99, 100).forEach { n -> OutlinedButton(onClick = { goal = n }) { Text("$n") } }
            }
            Button(onClick = { count++; onSaveCount(count) }, modifier = Modifier.fillMaxWidth()) { Text(translateText("Count Tasbih", selectedLanguage)) }
            OutlinedButton(onClick = { count = 0; onSaveCount(0) }, modifier = Modifier.fillMaxWidth()) { Text(translateText("Reset", selectedLanguage)) }
            if (count >= goal) { Text(translateText("MashaAllah Goal Done", selectedLanguage), color = Color(0xFF176B50), fontWeight = FontWeight.Bold) }
        }
    }
}data class RamadanDay(
    val day: Int,
    val sehri: String,
    val iftar: String
)

@Composable
fun RamadanModernScreen(selectedLanguage: String = "Hindi") {
                       
                     "Ramadan" -> {
    RamadanModernScreen(selectedLanguage)
}

                       else -> {
    Text(translateText("Settings", selectedLanguage), style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
    OutlinedTextField(value = citySearchQuery, onValueChange = { citySearchQuery = it }, label = { Text(translateText("Search City", selectedLanguage), color = Color.White) }, placeholder = { Text("Dubai, London, Makkah, Delhi...", color = Color.LightGray) }, modifier = Modifier.fillMaxWidth(), colors = OutlinedTextFieldDefaults.colors(focusedTextColor = Color.White, unfocusedTextColor = Color.White, focusedLabelColor = Color.White, unfocusedLabelColor = Color.White, focusedPlaceholderColor = Color.LightGray, unfocusedPlaceholderColor = Color.LightGray, focusedBorderColor = Color.White, unfocusedBorderColor = Color.LightGray, cursorColor = Color.White))

    Button(onClick = {
        if (citySearchQuery.isNotBlank()) {
            try {
                val geocoder = Geocoder(context, Locale.getDefault())
                val results = geocoder.getFromLocationName(citySearchQuery, 5)
                if (!results.isNullOrEmpty()) { cityResults = results; gpsMessage = "👇 ${translateText("Choose City", selectedLanguage)}" } else { gpsMessage = translateText("City Not Found", selectedLanguage) }
            } catch (e: Exception) { gpsMessage = translateText("City Search Error", selectedLanguage) }
        } else { gpsMessage = translateText("Enter City Name", selectedLanguage) }
    }, modifier = Modifier.fillMaxWidth()) { Text("🌍 ${translateText("Search City", selectedLanguage)}") }

    cityResults.forEach { result ->
        val name = result.locality ?: result.subAdminArea ?: result.featureName ?: citySearchQuery
        val fullName = "$name, ${result.adminArea ?: ""}, ${result.countryName ?: ""}"
        Button(onClick = { latText = result.latitude.toString(); lonText = result.longitude.toString(); city = fullName; onSaveSettings(city, latText, lonText); gpsMessage = "✅ $fullName"; cityResults = emptyList() }, modifier = Modifier.fillMaxWidth()) { Text(fullName) }
    }

    Text(translateText("Calculation method", selectedLanguage), color = Color.White, fontWeight = FontWeight.Bold)
DropdownChoice(
    displayValue = translateText(method, selectedLanguage),
    options = listOf("MUSLIM_WORLD_LEAGUE", "EGYPTIAN", "KARACHI", "UMM_AL_QURA", "DUBAI", "QATAR", "KUWAIT", "SINGAPORE", "NORTH_AMERICA"),
    displayNames = { translateText(it, selectedLanguage) }
) { method = it; prefs.edit().putString("calculation_method", it).apply() }

Text(translateText("Asr method", selectedLanguage), color = Color.White, fontWeight = FontWeight.Bold)
DropdownChoice(
    displayValue = translateText(madhab, selectedLanguage),
    options = listOf("HANAFI", "SHAFI"),
    displayNames = { translateText(it, selectedLanguage) }
) { madhab = it; prefs.edit().putString("madhab", it).apply() }

Text(translateText("Language", selectedLanguage), color = Color.White, fontWeight = FontWeight.Bold)
DropdownChoice(
    displayValue = selectedLanguage,
    options = supportedLanguages,
    displayNames = { it }
) { selectedLanguage = it; prefs.edit().putString("app_language", it).apply() }
    Button(onClick = {
        val fineGranted = ContextCompat.checkSelfPermission(context, Manifest.permission.ACCESS_FINE_LOCATION) == PackageManager.PERMISSION_GRANTED
        val coarseGranted = ContextCompat.checkSelfPermission(context, Manifest.permission.ACCESS_COARSE_LOCATION) == PackageManager.PERMISSION_GRANTED
        if (fineGranted || coarseGranted) { getGpsLocation() } else { locationPermissionLauncher.launch(arrayOf(Manifest.permission.ACCESS_FINE_LOCATION, Manifest.permission.ACCESS_COARSE_LOCATION)) }
    }, modifier = Modifier.fillMaxWidth()) { Text("📍 ${translateText("Auto Location", selectedLanguage)}") }

    if (gpsMessage.isNotEmpty()) { Text(text = gpsMessage, modifier = Modifier.fillMaxWidth(), textAlign = TextAlign.Center) }

    Button(onClick = {
        val latitude = latText.toDoubleOrNull(); val longitude = lonText.toDoubleOrNull()
        if (city.isNotBlank() && latitude != null && longitude != null && latitude in -90.0..90.0 && longitude in -180.0..180.0) { updateLocation(city, latText, lonText); gpsMessage = "✅ $city" } else { gpsMessage = "❌ ${translateText("Enter Valid Lat Lon", selectedLanguage)}" }
    }, modifier = Modifier.fillMaxWidth()) { Text("💾 ${translateText("Save Location", selectedLanguage)}") }

    InfoCard(translateText("Qibla Direction", selectedLanguage), qibla?.let { "${"%.1f".format(it)}°" } ?: translateText("Enter Valid Lat Lon", selectedLanguage))
    if (qibla != null) { QiblaCompass(qiblaBearing = qibla.toFloat()) }
    HijriCalendarCard()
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
fun DropdownChoice(
    displayValue: String,
    options: List<String>,
    displayNames: (String) -> String,
    onSelect: (String) -> Unit
) {
    var expanded by remember { mutableStateOf(false) }
    Box {
        OutlinedButton(onClick = { expanded = true }) {
            Text(displayValue, color = Color.White)
            Icon(Icons.Default.ArrowDropDown, null, tint = Color.White)
        }
        DropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
            options.forEach { opt ->
                DropdownMenuItem(
                    text = { Text(displayNames(opt)) },
                    onClick = { expanded = false; onSelect(opt) }
                )
            }
        }
    }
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
    text = localizeNumbers(time, language),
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
fun TimeField(label: String, value: String, language: String = "Hindi", onChange: (String) -> Unit) {
    val context = androidx.compose.ui.platform.LocalContext.current; val format = java.text.SimpleDateFormat("hh:mm a", java.util.Locale.getDefault()); val calendar = java.util.Calendar.getInstance()
    if (value.isNotBlank()) { try { val parsed = format.parse(value); if (parsed != null) { calendar.time = parsed } } catch (_: Exception) { } }
   OutlinedButton(onClick = { android.app.TimePickerDialog(context, { _, hourOfDay, minute -> val selected = java.util.Calendar.getInstance().apply { set(java.util.Calendar.HOUR_OF_DAY, hourOfDay); set(java.util.Calendar.MINUTE, minute); set(java.util.Calendar.SECOND, 0) }; onChange(format.format(selected.time)) }, calendar.get(java.util.Calendar.HOUR_OF_DAY), calendar.get(java.util.Calendar.MINUTE), false).show() }, modifier = Modifier.fillMaxWidth()) { Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) { Text(label); Text(localizeNumbers(value.ifBlank { translateText("Choose Time", language) }, language)) } } }
@Composable
fun InfoCard(title: String, description: String) { Card(modifier = Modifier.fillMaxWidth()) { Column(modifier = Modifier.padding(16.dp)) { Text(text = title, style = MaterialTheme.typography.titleMedium); Spacer(modifier = Modifier.height(8.dp)); Text(text = description) } } }
@Composable
fun PrayerCountdown(prayerName: String, prayerTime: String, selectedLanguage: String) {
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
            Text("⏳ ${translateText(prayerName, selectedLanguage)} ${translateText("Remaining Time", selectedLanguage)}", fontWeight = FontWeight.Bold)
            Text(localizeNumbers(countdown, selectedLanguage), style = MaterialTheme.typography.headlineLarge, fontWeight = FontWeight.Bold, color = Color(0xFFD4AF37))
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
fun RamadanModernScreen(selectedLanguage: String = "Hindi") {
    val context = LocalContext.current
    val prefs = remember { context.getSharedPreferences("muslim_life", Context.MODE_PRIVATE) }

    var sehriTime by remember { mutableStateOf(prefs.getString("sehri_time", "04:30 AM") ?: "04:30 AM") }
    var iftarTime by remember { mutableStateOf(prefs.getString("iftar_time", "06:30 PM") ?: "06:30 PM") }
    var showSettings by remember { mutableStateOf(false) }
    var showTimetable by remember { mutableStateOf(false) }
    var currentTime by remember { mutableStateOf(System.currentTimeMillis()) }

    LaunchedEffect(Unit) {
        while (true) { currentTime = System.currentTimeMillis(); kotlinx.coroutines.delay(1000) }
    }

    // Countdown Logic - Tumhara purana logic hi hai
    fun parseCal(timeText: String): Calendar {
        val fmt = SimpleDateFormat("hh:mm a", Locale.US)
        val parsed = try { fmt.parse(timeText) } catch(e: Exception){ null }
        return Calendar.getInstance().apply {
            timeInMillis = currentTime
            if(parsed != null){
                val c = Calendar.getInstance(); c.time = parsed
                set(Calendar.HOUR_OF_DAY, c.get(Calendar.HOUR_OF_DAY))
                set(Calendar.MINUTE, c.get(Calendar.MINUTE))
                set(Calendar.SECOND, 0); set(Calendar.MILLISECOND, 0)
            }
        }
    }
    val now = Calendar.getInstance().apply { timeInMillis = currentTime }
    val sehriCal = parseCal(sehriTime)
    val iftarCal = parseCal(iftarTime)
    val target: Calendar
    val targetName: String
    val progress: Float
    if (now.before(sehriCal)) { target = sehriCal; targetName = translateText("Sehri", selectedLanguage); progress = 0.1f }
    else if (now.before(iftarCal)) { target = iftarCal; targetName = translateText("Iftar", selectedLanguage)
        val total = (iftarCal.timeInMillis - sehriCal.timeInMillis).toFloat()
        val done = (now.timeInMillis - sehriCal.timeInMillis).toFloat()
        progress = (done / total).coerceIn(0f, 1f)
    } else { target = sehriCal.clone() as Calendar; target.add(Calendar.DAY_OF_MONTH, 1); targetName = translateText("Sehri", selectedLanguage); progress = 1f }

    val diff = ((target.timeInMillis - now.timeInMillis).coerceAtLeast(0) / 1000)
    val countdownText = String.format(Locale.US, "%02d:%02d:%02d", diff/3600, (diff%3600)/60, diff%60)

    Column(modifier = Modifier.fillMaxWidth()) {
        // === HEADER - Dark Green ===
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = Color(0xFF0D4D3D))
        ) {
            Column(Modifier.padding(20.dp)) {
                Text("🌙 14 ${translateText("Ramadan", selectedLanguage)} 1447", color = Color(0xFFFFE8A0), fontSize = 20.sp, fontWeight = FontWeight.Bold)
                Text(SimpleDateFormat("EEEE, dd MMMM yyyy", Locale.getDefault()).format(Date()), color = Color.White, fontSize = 14.sp)
            }
        }

        Spacer(Modifier.height(12.dp))

        // === LIVE COUNTDOWN CARD - Dusri Photo Jaisa ===
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            elevation = CardDefaults.cardElevation(6.dp)
        ) {
            Column(Modifier.padding(20.dp)) {
                Text("LIVE COUNTDOWN", fontSize = 11.sp, letterSpacing = 3.sp, color = Color(0xFF0D4D3D), fontWeight = FontWeight.Bold)
                Spacer(Modifier.height(6.dp))
                Text(countdownText, fontSize = 40.sp, fontWeight = FontWeight.ExtraBold, color = Color(0xFF0D4D3D))
                Text("${translateText("Remaining Time", selectedLanguage)} ${translateText("for", selectedLanguage)} $targetName", fontSize = 14.sp, color = Color.Gray)
                Spacer(Modifier.height(16.dp))
                LinearProgressIndicator(progress = { progress }, modifier = Modifier.fillMaxWidth().height(10.dp).clip(RoundedCornerShape(10.dp)), color = Color(0xFF0D4D3D), trackColor = Color(0xFFE8D5A3))
                Spacer(Modifier.height(6.dp))
                Text("Fasting Progress ${(progress*100).toInt()}%", fontSize = 13.sp, fontWeight = FontWeight.Bold, color = Color(0xFF0D4D3D))

                Spacer(Modifier.height(18.dp))
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    Card(Modifier.weight(1f), shape = RoundedCornerShape(14.dp), border = BorderStroke(1.dp, Color(0xFFE8D5A3)), colors = CardDefaults.cardColors(containerColor = Color(0xFFFFF8F0))) {
                        Column(Modifier.padding(14.dp).fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally) {
                            Text("☀️", fontSize = 22.sp); Text(translateText("Sehri", selectedLanguage), fontSize = 13.sp); Text(localizeNumbers(sehriTime, selectedLanguage), fontSize = 19.sp, fontWeight = FontWeight.Bold, color = Color(0xFF0D4D3D))
                        }
                    }
                    Card(Modifier.weight(1f), shape = RoundedCornerShape(14.dp), border = BorderStroke(1.dp, Color(0xFFE8D5A3)), colors = CardDefaults.cardColors(containerColor = Color(0xFFFFF8F0))) {
                        Column(Modifier.padding(14.dp).fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally) {
                            Text("🌅", fontSize = 22.sp); Text(translateText("Iftar", selectedLanguage), fontSize = 13.sp); Text(localizeNumbers(iftarTime, selectedLanguage), fontSize = 19.sp, fontWeight = FontWeight.Bold, color = Color(0xFF0D4D3D))
                        }
                    }
                }

                Spacer(Modifier.height(18.dp))
                Text("Today's Reminders", fontSize = 17.sp, fontWeight = FontWeight.Bold, color = Color(0xFF0D4D3D))
                Spacer(Modifier.height(10.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(Modifier.size(36.dp).background(Color(0xFFE8D5A3), CircleShape), contentAlignment = Alignment.Center){ Text("✓", fontWeight = FontWeight.Bold, color = Color(0xFF0D4D3D)) }
                    Spacer(Modifier.width(10.dp)); Column{ Text(translateText("Read Quran", selectedLanguage), fontWeight = FontWeight.Bold); Text("Juz 14 • 2 pages left", fontSize = 12.sp, color = Color.Gray) }
                }
                Spacer(Modifier.height(10.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(Modifier.size(36.dp).background(Color(0xFFFFF8F0), CircleShape), contentAlignment = Alignment.Center){ Text("📿", fontSize = 18.sp) }
                    Spacer(Modifier.width(10.dp)); Column{ Text("Evening Dhikr", fontWeight = FontWeight.Bold); Text("After Asr", fontSize = 12.sp, color = Color.Gray) }
                }
            }
        }

        Spacer(Modifier.height(12.dp))

        // === SETTING BUTTON - Purana wala ab chhota ho gaya ===
        Button(onClick = { showSettings = !showSettings }, modifier = Modifier.fillMaxWidth(), colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF0D4D3D))) { Text("⚙️ ${translateText("Ramadan Settings", selectedLanguage)}") }
        if (showSettings) {
            Card(Modifier.fillMaxWidth().padding(top = 8.dp), colors = CardDefaults.cardColors(containerColor = Color.White)) {
                Column(Modifier.padding(14.dp)) {
                    TimeField(translateText("Sehri Time", selectedLanguage), sehriTime, selectedLanguage) { sehriTime = it }
                    Spacer(Modifier.height(8.dp))
                    TimeField(translateText("Iftar Time", selectedLanguage), iftarTime, selectedLanguage) { iftarTime = it }
                    Spacer(Modifier.height(10.dp))
                    Button(onClick = { prefs.edit().putString("sehri_time", sehriTime).putString("iftar_time", iftarTime).apply() }, modifier = Modifier.fillMaxWidth()) { Text("💾 ${translateText("Save Ramadan Times", selectedLanguage)}") }
                }
            }
        }

        Spacer(Modifier.height(8.dp))
        OutlinedButton(onClick = { showTimetable = !showTimetable }, modifier = Modifier.fillMaxWidth()) { Text("📅 30 Din Ka Timetable") }
        if (showTimetable) { RamadanTimetableNew() }

        Spacer(Modifier.height(12.dp))
        InfoCard("${translateText("Sehri", selectedLanguage)} & ${translateText("Iftar", selectedLanguage)}", translateText("Sehri Iftar Info", selectedLanguage))
        InfoCard(translateText("Niyyat", selectedLanguage), translateText("Niyyat Info", selectedLanguage))
        InfoCard(translateText("Iftar Dua", selectedLanguage), "ذَهَبَ الظَّمَأُ وَابْتَلَّتِ الْعُرُوقُ وَثَبَتَ الْأَجْرُ إِنْ شَاءَ اللّٰهُ")
    }
}

@Composable
fun RamadanTimetableNew() {
    val context = LocalContext.current
    val prefs = remember { context.getSharedPreferences("muslim_life", Context.MODE_PRIVATE) }
    val defaultSehri = prefs.getString("sehri_time", "04:30 AM") ?: "04:30 AM"
    val defaultIftar = prefs.getString("iftar_time", "06:30 PM") ?: "06:30 PM"
   val timetable = remember {
    mutableStateListOf<RamadanDay>().apply {
        for (d in 1..30) {
            val s = prefs.getString("ramadan_sehri_$d", defaultSehri) ?: defaultSehri
            val i = prefs.getString("ramadan_iftar_$d", defaultIftar) ?: defaultIftar
            add(RamadanDay(day = d, sehri = s, iftar = i))
        }
    }
}
    Card(Modifier.fillMaxWidth(), colors = CardDefaults.cardColors(containerColor = Color.White)) {
        Column(Modifier.padding(14.dp)) {
            timetable.forEachIndexed { index, dayData ->
                Text("रोज़ा ${dayData.day}", fontWeight = FontWeight.Bold)
                TimeField("सेहरी", dayData.sehri) { timetable[index] = dayData.copy(sehri = it) }
                TimeField("इफ्तार", dayData.iftar) { timetable[index] = dayData.copy(iftar = it) }
                Divider(Modifier.padding(vertical = 6.dp))
            }
            Button(onClick = { val e = prefs.edit(); timetable.forEach { e.putString("ramadan_sehri_${it.day}", it.sehri); e.putString("ramadan_iftar_${it.day}", it.iftar) }; e.apply() }, modifier = Modifier.fillMaxWidth()) { Text("💾 30 दिन का टाइम टेबल सेव करें") }
        }
    }
}
@Composable
fun QuranPageViewer() {
    val context = LocalContext.current
    var pageNumber by remember { mutableStateOf(1) }
    var zoomLevel by remember { mutableStateOf(1f) }
    var quranType by remember { mutableStateOf("Uthmani") } // Arbi vs IndoPak
    var ayahs by remember { mutableStateOf<List<Ayah>>(emptyList()) }
    var tarjumaList by remember { mutableStateOf<List<String>>(emptyList()) }

    // Page Number se Surah nikalna - abhi ke liye Surah 1 se shuru
    LaunchedEffect(pageNumber, quranType) {
        val all = QuranReader.loadQuran(context, quranType)
        // 604 page wala hisaab baad me, abhi Surah 1 dikhayenge
        ayahs = QuranReader.getSurah(all, 1)
        tarjumaList = QuranReader.loadTranslation(context, "Hindi", 1)
    }

    Column(modifier = Modifier.fillMaxWidth().padding(12.dp)) {
        Text("📖 कुरआन शरीफ – पेज मोड", fontSize = 22.sp, fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(12.dp))

        // 1. ARBI vs INDO-PAK BUTTON - YE NAYA HAI
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.Center) {
            Button(
                onClick = { quranType = "Uthmani" },
                colors = ButtonDefaults.buttonColors(containerColor = if (quranType == "Uthmani") Color(0xFF1A6B54) else Color.LightGray)
            ) { Text("عربي - Uthmani") }
            Spacer(modifier = Modifier.width(8.dp))
            Button(
                onClick = { quranType = "IndoPak" },
                colors = ButtonDefaults.buttonColors(containerColor = if (quranType == "IndoPak") Color(0xFF1A6B54) else Color.LightGray)
            ) { Text("IndoPak - پاکستانی") }
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Quran Page Display
        Box(
            modifier = Modifier.fillMaxWidth().height(480.dp)
                .background(color = Color(0xFFFFF8E7), shape = RoundedCornerShape(12.dp))
                .border(width = 2.dp, color = Color(0xFF176B50), shape = RoundedCornerShape(12.dp))
                .padding(12.dp),
            contentAlignment = Alignment.Center
        ) {
            if (ayahs.isNotEmpty()) {
                LazyColumn(modifier = Modifier.fillMaxSize()) {
                    itemsIndexed(ayahs) { index, ayah ->
                        Column(modifier = Modifier.padding(bottom = 20.dp)) {
                            Text(text = ayah.text, fontSize = (22 * zoomLevel).sp, textAlign = TextAlign.Right, modifier = Modifier.fillMaxWidth())
                            if (tarjumaList.size > index) {
                                Text(text = tarjumaList[index], fontSize = (15 * zoomLevel).sp, color = Color(0xFF666666), modifier = Modifier.padding(top = 8.dp).fillMaxWidth())
                            }
                            Divider(modifier = Modifier.padding(top = 12.dp))
                        }
                    }
                }
            } else {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("القرآن الكريم", fontSize = (24 * zoomLevel).sp, fontWeight = FontWeight.Bold, color = Color(0xFF176B50))
                    Spacer(modifier = Modifier.height(20.dp))
                    Text("कुरआन का पेज $pageNumber", fontSize = (22 * zoomLevel).sp, fontWeight = FontWeight.Bold)
                    Spacer(modifier = Modifier.height(20.dp))
                    Text("Quran load ho raha hai...", fontSize = (18 * zoomLevel).sp, textAlign = TextAlign.Center)
                }
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Zoom Buttons
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.Center) {
            Button(onClick = { if (zoomLevel > 0.8f) zoomLevel -= 0.2f }) { Text("− Zoom") }
            Spacer(modifier = Modifier.width(12.dp))
            Button(onClick = { if (zoomLevel < 2f) zoomLevel += 0.2f }) { Text("+ Zoom") }
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Page Navigation
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Button(onClick = { if (pageNumber > 1) pageNumber-- }, enabled = pageNumber > 1) { Text("◀ पिछला पेज") }
            Text("$pageNumber / 604", fontSize = 18.sp, fontWeight = FontWeight.Bold, modifier = Modifier.padding(top = 12.dp))
            Button(onClick = { if (pageNumber < 604) pageNumber++ }, enabled = pageNumber < 604) { Text("अगला पेज ▶") }
        }
    }
}
@Composable
fun QuranTwoModes(selectedLanguage: String = "Hindi") {
    var selectedMode by remember { mutableStateOf("menu") }
    Column(Modifier.fillMaxWidth().padding(12.dp)) {
        if (selectedMode != "menu") {
            Button(onClick = { selectedMode = "menu" }) { Text("← Back") }
        }
        when (selectedMode) {
            "menu" -> {
                Text("📖 Quran", fontSize = 24.sp, fontWeight = FontWeight.Bold)
                Spacer(modifier = Modifier.height(16.dp))
                Button(onClick = { selectedMode = "page" }, modifier = Modifier.fillMaxWidth()) { Text("📕 Page Quran") }
                Spacer(modifier = Modifier.height(12.dp))
                Button(onClick = { selectedMode = "text" }, modifier = Modifier.fillMaxWidth()) { Text("📝 Text Quran") }
            }
            "page" -> { QuranPageViewer() }
            "text" -> { QuranTextMode() }
        }
    }
}
@Composable
fun QuranTextMode() {
    val context = LocalContext.current
    var selectedSurah by remember { mutableStateOf(1) }
    var quranType by remember { mutableStateOf("Uthmani") }
    var tarjumaLang by remember { mutableStateOf("Hindi") }
    var ayahs by remember { mutableStateOf<List<Ayah>>(emptyList()) }
    var tarjumaList by remember { mutableStateOf<List<String>>(emptyList()) }

    LaunchedEffect(selectedSurah, quranType, tarjumaLang) {
        val all = QuranReader.loadQuran(context, quranType)
        ayahs = QuranReader.getSurah(all, selectedSurah)
        tarjumaList = QuranReader.loadTranslation(context, tarjumaLang, selectedSurah)
    }

    Column(modifier = Modifier.fillMaxWidth().padding(12.dp)) {
        Text("📝 कुरआन टेक्स्ट मोड", fontSize = 22.sp, fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(12.dp))

        // Surah Chunne ke liye
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
            Button(onClick = { if (selectedSurah > 1) selectedSurah-- }, enabled = selectedSurah > 1) { Text("◀") }
            Text("Surah $selectedSurah / 114", fontSize = 18.sp, fontWeight = FontWeight.Bold)
            Button(onClick = { if (selectedSurah < 114) selectedSurah++ }, enabled = selectedSurah < 114) { Text("▶") }
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Arbi vs IndoPak
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.Center) {
            Button(
                onClick = { quranType = "Uthmani" },
                colors = ButtonDefaults.buttonColors(containerColor = if (quranType == "Uthmani") Color(0xFF1A6B54) else Color.LightGray)
            ) { Text("عربي - Uthmani") }
            Spacer(modifier = Modifier.width(8.dp))
            Button(
                onClick = { quranType = "IndoPak" },
                colors = ButtonDefaults.buttonColors(containerColor = if (quranType == "IndoPak") Color(0xFF1A6B54) else Color.LightGray)
            ) { Text("IndoPak") }
        }

        Spacer(modifier = Modifier.height(8.dp))

        // Tarjuma Language
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.Center) {
            Button(onClick = { tarjumaLang = "Hindi" }, colors = ButtonDefaults.buttonColors(containerColor = if (tarjumaLang == "Hindi") Color(0xFF1A6B54) else Color.LightGray)) { Text("हिन्दी") }
            Spacer(modifier = Modifier.width(8.dp))
            Button(onClick = { tarjumaLang = "Urdu" }, colors = ButtonDefaults.buttonColors(containerColor = if (tarjumaLang == "Urdu") Color(0xFF1A6B54) else Color.LightGray)) { Text("اردو") }
            Spacer(modifier = Modifier.width(8.dp))
            Button(onClick = { tarjumaLang = "English" }, colors = ButtonDefaults.buttonColors(containerColor = if (tarjumaLang == "English") Color(0xFF1A6B54) else Color.LightGray)) { Text("English") }
        }

        Spacer(modifier = Modifier.height(16.dp))

        if (ayahs.isNotEmpty()) {
            LazyColumn(modifier = Modifier.fillMaxWidth().weight(1f)) {
                itemsIndexed(ayahs) { index, ayah ->
                    Column(modifier = Modifier.padding(bottom = 20.dp)) {
                        Text(text = ayah.text, fontSize = 22.sp, textAlign = TextAlign.Right, modifier = Modifier.fillMaxWidth())
                        if (tarjumaList.size > index) {
                            Text(text = tarjumaList[index], fontSize = 15.sp, color = Color(0xFF666666), modifier = Modifier.padding(top = 8.dp).fillMaxWidth())
                        }
                        Divider(modifier = Modifier.padding(top = 12.dp))
                    }
                }
            }
        } else {
            Text("Quran load ho raha hai... Surah $selectedSurah", fontSize = 18.sp, textAlign = TextAlign.Center, modifier = Modifier.fillMaxWidth())
        }
    }
}
@Composable
fun AppContent() {
    QuranTwoModes(selectedLanguage = "Hindi")
}
