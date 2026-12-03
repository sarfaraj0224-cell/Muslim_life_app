package com.muslimlife.app

import android.content.Context
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

data class SurahInfo(val number: Int, val name: String, val arabic: String, val verses: Int, val meaning: String)

val allSurahs = listOf(
    SurahInfo(1, "Al-Fatiha", "الفاتحة", 7, "The Opening"),
    SurahInfo(2, "Al-Baqarah", "البقرة", 286, "The Cow"),
    SurahInfo(3, "Aal-e-Imran", "آل عمران", 200, "Family of Imran"),
    SurahInfo(4, "An-Nisa", "النساء", 176, "The Women"),
    SurahInfo(5, "Al-Ma'idah", "المائدة", 120, "The Table"),
    SurahInfo(6, "Al-An'am", "الأنعام", 165, "The Cattle"),
    SurahInfo(7, "Al-A'raf", "الأعراف", 206, "The Heights"),
    SurahInfo(8, "Al-Anfal", "الأنفال", 75, "The Spoils"),
    SurahInfo(9, "At-Tawbah", "التوبة", 129, "The Repentance"),
    SurahInfo(10, "Yunus", "يونس", 109, "Jonah"),
    SurahInfo(11, "Hud", "هود", 123, "Hud"),
    SurahInfo(12, "Yusuf", "يوسف", 111, "Joseph"),
    SurahInfo(13, "Ar-Ra'd", "الرعد", 43, "The Thunder"),
    SurahInfo(14, "Ibrahim", "إبراهيم", 52, "Abraham"),
    SurahInfo(15, "Al-Hijr", "الحجر", 99, "The Rocky Tract"),
    SurahInfo(16, "An-Nahl", "النحل", 128, "The Bee"),
    SurahInfo(17, "Al-Isra", "الإسراء", 111, "The Night Journey"),
    SurahInfo(18, "Al-Kahf", "الكهف", 110, "The Cave"),
    SurahInfo(19, "Maryam", "مريم", 98, "Mary"),
    SurahInfo(20, "Taha", "طه", 135, "Taha"),
    SurahInfo(21, "Al-Anbiya", "الأنبياء", 112, "The Prophets"),
    SurahInfo(22, "Al-Hajj", "الحج", 78, "The Pilgrimage"),
    SurahInfo(23, "Al-Mu'minun", "المؤمنون", 118, "The Believers"),
    SurahInfo(24, "An-Nur", "النور", 64, "The Light"),
    SurahInfo(25, "Al-Furqan", "الفرقان", 77, "The Criterion"),
    SurahInfo(26, "Ash-Shu'ara", "الشعراء", 227, "The Poets"),
    SurahInfo(27, "An-Naml", "النمل", 93, "The Ant"),
    SurahInfo(28, "Al-Qasas", "القصص", 88, "The Stories"),
    SurahInfo(29, "Al-Ankabut", "العنكبوت", 69, "The Spider"),
    SurahInfo(30, "Ar-Rum", "الروم", 60, "The Romans"),
    SurahInfo(31, "Luqman", "لقمان", 34, "Luqman"),
    SurahInfo(32, "As-Sajdah", "السجدة", 30, "The Prostration"),
    SurahInfo(33, "Al-Ahzab", "الأحزاب", 73, "The Combined Forces"),
    SurahInfo(34, "Saba", "سبأ", 54, "Sheba"),
    SurahInfo(35, "Fatir", "فاطر", 45, "Originator"),
    SurahInfo(36, "Ya-Sin", "يس", 83, "Ya-Sin"),
    SurahInfo(37, "As-Saffat", "الصافات", 182, "Those who set the Ranks"),
    SurahInfo(38, "Sad", "ص", 88, "The Letter Sad"),
    SurahInfo(39, "Az-Zumar", "الزمر", 75, "The Troops"),
    SurahInfo(40, "Ghafir", "غافر", 85, "The Forgiver"),
    SurahInfo(41, "Fussilat", "فصلت", 54, "Explained in Detail"),
    SurahInfo(42, "Ash-Shura", "الشورى", 53, "The Consultation"),
    SurahInfo(43, "Az-Zukhruf", "الزخرف", 89, "The Gold Adornments"),
    SurahInfo(44, "Ad-Dukhan", "الدخان", 59, "The Smoke"),
    SurahInfo(45, "Al-Jathiyah", "الجاثية", 37, "The Crouching"),
    SurahInfo(46, "Al-Ahqaf", "الأحقاف", 35, "The Wind-Curved Sandhills"),
    SurahInfo(47, "Muhammad", "محمد", 38, "Muhammad"),
    SurahInfo(48, "Al-Fath", "الفتح", 29, "The Victory"),
    SurahInfo(49, "Al-Hujurat", "الحجرات", 18, "The Rooms"),
    SurahInfo(50, "Qaf", "ق", 45, "The Letter Qaf"),
    SurahInfo(51, "Adh-Dhariyat", "الذاريات", 60, "The Winnowing Winds"),
    SurahInfo(52, "At-Tur", "الطور", 49, "The Mount"),
    SurahInfo(53, "An-Najm", "النجم", 62, "The Star"),
    SurahInfo(54, "Al-Qamar", "القمر", 55, "The Moon"),
    SurahInfo(55, "Ar-Rahman", "الرحمن", 78, "The Beneficent"),
    SurahInfo(56, "Al-Waqi'ah", "الواقعة", 96, "The Inevitable"),
    SurahInfo(57, "Al-Hadid", "الحديد", 29, "The Iron"),
    SurahInfo(58, "Al-Mujadila", "المجادلة", 22, "The Pleading Woman"),
    SurahInfo(59, "Al-Hashr", "الحشر", 24, "The Exile"),
    SurahInfo(60, "Al-Mumtahanah", "الممتحنة", 13, "She that is to be examined"),
    SurahInfo(61, "As-Saff", "الصف", 14, "The Ranks"),
    SurahInfo(62, "Al-Jumu'ah", "الجمعة", 11, "The Congregation"),
    SurahInfo(63, "Al-Munafiqun", "المنافقون", 11, "The Hypocrites"),
    SurahInfo(64, "At-Taghabun", "التغابن", 18, "The Mutual Disillusion"),
    SurahInfo(65, "At-Talaq", "الطلاق", 12, "The Divorce"),
    SurahInfo(66, "At-Tahrim", "التحريم", 12, "The Prohibition"),
    SurahInfo(67, "Al-Mulk", "الملك", 30, "The Sovereignty"),
    SurahInfo(68, "Al-Qalam", "القلم", 52, "The Pen"),
    SurahInfo(69, "Al-Haqqah", "الحاقة", 52, "The Reality"),
    SurahInfo(70, "Al-Ma'arij", "المعارج", 44, "The Ascending Stairways"),
    SurahInfo(71, "Nuh", "نوح", 28, "Noah"),
    SurahInfo(72, "Al-Jinn", "الجن", 28, "The Jinn"),
    SurahInfo(73, "Al-Muzzammil", "المزمل", 20, "The Enshrouded One"),
    SurahInfo(74, "Al-Muddaththir", "المدثر", 56, "The Cloaked One"),
    SurahInfo(75, "Al-Qiyamah", "القيامة", 40, "The Resurrection"),
    SurahInfo(76, "Al-Insan", "الإنسان", 31, "The Man"),
    SurahInfo(77, "Al-Mursalat", "المرسلات", 50, "The Emissaries"),
    SurahInfo(78, "An-Naba", "النبأ", 40, "The Tidings"),
    SurahInfo(79, "An-Nazi'at", "النازعات", 46, "Those who drag forth"),
    SurahInfo(80, "Abasa", "عبس", 42, "He Frowned"),
    SurahInfo(81, "At-Takwir", "التكوير", 29, "The Overthrowing"),
    SurahInfo(82, "Al-Infitar", "الإنفطار", 19, "The Cleaving"),
    SurahInfo(83, "Al-Mutaffifin", "المطففين", 36, "The Defrauding"),
    SurahInfo(84, "Al-Inshiqaq", "الإنشقاق", 25, "The Sundering"),
    SurahInfo(85, "Al-Buruj", "البروج", 22, "The Mansions of the Stars"),
    SurahInfo(86, "At-Tariq", "الطارق", 17, "The Nightcomer"),
    SurahInfo(87, "Al-A'la", "الأعلى", 19, "The Most High"),
    SurahInfo(88, "Al-Ghashiyah", "الغاشية", 26, "The Overwhelming"),
    SurahInfo(89, "Al-Fajr", "الفجر", 30, "The Dawn"),
    SurahInfo(90, "Al-Balad", "البلد", 20, "The City"),
    SurahInfo(91, "Ash-Shams", "الشمس", 15, "The Sun"),
    SurahInfo(92, "Al-Layl", "الليل", 21, "The Night"),
    SurahInfo(93, "Ad-Duha", "الضحى", 11, "The Morning Hours"),
    SurahInfo(94, "Ash-Sharh", "الشرح", 8, "The Relief"),
    SurahInfo(95, "At-Tin", "التين", 8, "The Fig"),
    SurahInfo(96, "Al-Alaq", "العلق", 19, "The Clot"),
    SurahInfo(97, "Al-Qadr", "القدر", 5, "The Power"),
    SurahInfo(98, "Al-Bayyinah", "البينة", 8, "The Clear Proof"),
    SurahInfo(99, "Az-Zalzalah", "الزلزلة", 8, "The Earthquake"),
    SurahInfo(100, "Al-Adiyat", "العاديات", 11, "The Courser"),
    SurahInfo(101, "Al-Qari'ah", "القارعة", 101, "The Calamity"),
    SurahInfo(102, "At-Takathur", "التكاثر", 8, "The Rivalry in world increase"),
    SurahInfo(103, "Al-Asr", "العصر", 3, "The Declining Day"),
    SurahInfo(104, "Al-Humazah", "الهمزة", 9, "The Traducer"),
    SurahInfo(105, "Al-Fil", "الفيل", 5, "The Elephant"),
    SurahInfo(106, "Quraysh", "قريش", 4, "Quraysh"),
    SurahInfo(107, "Al-Ma'un", "الماعون", 7, "The Small Kindnesses"),
    SurahInfo(108, "Al-Kawthar", "الكوثر", 3, "The Abundance"),
    SurahInfo(109, "Al-Kafirun", "الكافرون", 6, "The Disbelievers"),
    SurahInfo(110, "An-Nasr", "النصر", 3, "The Divine Support"),
    SurahInfo(111, "Al-Masad", "المسد", 5, "The Palm Fibre"),
    SurahInfo(112, "Al-Ikhlas", "الإخلاص", 4, "The Sincerity"),
    SurahInfo(113, "Al-Falaq", "الفلق", 5, "The Daybreak"),
    SurahInfo(114, "An-Nas", "الناس", 6, "The Mankind")
)

@Composable
fun QuranModernScreen(selectedLanguage: String = "Hindi") {
    var search by remember { mutableStateOf("") }
    var selectedSurah by remember { mutableStateOf<SurahInfo?>(null) }
    var mode by remember { mutableStateOf("IndoPak") }

    Column(Modifier.fillMaxWidth()) {
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Button(onClick = { mode = "IndoPak" }, modifier = Modifier.weight(1f), colors = ButtonDefaults.buttonColors(containerColor = if (mode=="IndoPak") Color(0xFF0D4D3D) else Color.LightGray)) { Text("IndoPak") }
            Button(onClick = { mode = "Uthmani" }, modifier = Modifier.weight(1f), colors = ButtonDefaults.buttonColors(containerColor = if (mode=="Uthmani") Color(0xFF0D4D3D) else Color.LightGray)) { Text("Uthmani") }
        }
        Spacer(Modifier.height(10.dp))
        OutlinedTextField(value = search, onValueChange = { search = it }, label = { Text("Search Surah...") }, modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(12.dp))
        Spacer(Modifier.height(10.dp))
        if (selectedSurah == null) {
            val filtered = if (search.isBlank()) allSurahs else allSurahs.filter { it.name.contains(search, true) || it.number.toString() == search }
            LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                items(filtered) { s ->
                    Card(Modifier.fillMaxWidth().clickable { selectedSurah = s }, colors = CardDefaults.cardColors(containerColor = Color.White), shape = RoundedCornerShape(12.dp)) {
                        Row(Modifier.padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
                            Box(Modifier.size(44.dp).background(Color(0xFF0D4D3D), RoundedCornerShape(8.dp)), contentAlignment = Alignment.Center) { Text("${s.number}", color = Color.White, fontWeight = FontWeight.Bold) }
                            Spacer(Modifier.width(12.dp))
                            Column(Modifier.weight(1f)) { Text(s.name, fontWeight = FontWeight.Bold, fontSize = 16.sp); Text("${s.meaning} • ${s.verses} Ayahs", fontSize = 12.sp, color = Color.Gray) }
                            Text(s.arabic, fontSize = 22.sp, color = Color(0xFF0D4D3D))
                        }
                    }
                }
            }
        } else {
            QuranSurahDetail(surah = selectedSurah!!, mode = mode, onBack = { selectedSurah = null })
        }
    }
}

@Composable
fun QuranSurahDetail(surah: SurahInfo, mode: String, onBack: () -> Unit) {
    val context = LocalContext.current
    var ayahs by remember { mutableStateOf<List<String>>(emptyList()) }
    var loading by remember { mutableStateOf(false) }

    LaunchedEffect(surah.number, mode) {
        loading = true
        try {
            val fileName = if (mode == "IndoPak") "quran_indopak/${surah.number}.txt" else "quran_uthmani/${surah.number}.txt"
            val text = try { context.assets.open(fileName).bufferedReader().use { it.readText() } } catch(e: Exception) { "" }
            if (text.isNotBlank()) { ayahs = text.split("\n").filter { it.isNotBlank() } }
            else {
                ayahs = when(surah.number) {
                    1 -> listOf("بِسْمِ اللَّهِ الرَّحْمَٰنِ الرَّحِيمِ", "الْحَمْدُ لِلَّهِ رَبِّ الْعَالَمِينَ", "الرَّحْمَٰنِ الرَّحِيمِ", "مَالِكِ يَوْمِ الدِّينِ", "إِيَّاكَ نَعْبُدُ وَإِيَّاكَ نَسْتَعِينُ", "اهْدِنَا الصِّرَاطَ الْمُسْتَقِيمَ", "صِرَاطَ الَّذِينَ أَنْعَمْتَ عَلَيْهِمْ غَيْرِ الْمَغْضُوبِ عَلَيْهِمْ وَلَا الضَّالِّينَ")
                    112 -> listOf("قُلْ هُوَ اللَّهُ أَحَدٌ", "اللَّهُ الصَّمَدُ", "لَمْ يَلِدْ وَلَمْ يُولَدْ", "وَلَمْ يَكُن لَّهُ كُفُوًا أَحَدٌ")
                    113 -> listOf("قُلْ أَعُوذُ بِرَبِّ الْفَلَقِ", "مِن شَرِّ مَا خَلَقَ", "وَمِن شَرِّ غَاسِقٍ إِذَا وَقَبَ", "وَمِن شَرِّ النَّفَّاثَاتِ فِي الْعُقَدِ", "وَمِن شَرِّ حَاسِدٍ إِذَا حَسَدَ")
                    114 -> listOf("قُلْ أَعُوذُ بِرَبِّ النَّاسِ", "مَلِكِ النَّاسِ", "إِلَٰهِ النَّاسِ", "مِن شَرِّ الْوَسْوَاسِ الْخَنَّاسِ", "الَّذِي يُوَسْوِسُ فِي صُدُورِ النَّاسِ", "مِنَ الْجِنَّةِ وَالنَّاسِ")
                    else -> listOf("بِسْمِ اللَّهِ الرَّحْمَٰنِ الرَّحِيمِ", "Ayah text is loading from assets. Agar file assets me nahi hai to yahan sample dikhega. File ka naam ${surah.number}.txt hona chahiye.")
                }
            }
        } catch(e: Exception) { ayahs = listOf("Error: ${e.message}") }
        loading = false
    }

    Column {
        Button(onClick = onBack, colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF0D4D3D))) { Text("← Back to List") }
        Spacer(Modifier.height(12.dp))
        Card(Modifier.fillMaxWidth(), colors = CardDefaults.cardColors(containerColor = Color(0xFF0D4D3D)), shape = RoundedCornerShape(16.dp)) {
            Column(Modifier.padding(20.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                Text(surah.arabic, color = Color.White, fontSize = 28.sp)
                Text(surah.name, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 20.sp)
                Text("${surah.meaning} • ${surah.verses} Ayahs • Mode: $mode", color = Color(0xFFFFE8A0), fontSize = 13.sp)
            }
        }
        Spacer(Modifier.height(12.dp))
        if (loading) { CircularProgressIndicator(Modifier.align(Alignment.CenterHorizontally)) }
        else {
            ayahs.forEachIndexed { i, ayah ->
                Card(Modifier.fillMaxWidth().padding(bottom = 8.dp), colors = CardDefaults.cardColors(containerColor = Color.White)) {
                    Column(Modifier.padding(16.dp)) {
                        Text(ayah, fontSize = 22.sp, textAlign = TextAlign.End, modifier = Modifier.fillMaxWidth(), lineHeight = 36.sp)
                        Text("Ayah ${i+1}", fontSize = 12.sp, color = Color.Gray)
                    }
                }
            }
        }
    }
}
