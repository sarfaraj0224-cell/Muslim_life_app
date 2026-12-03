package com.muslimlife.app

import android.content.Context
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.text.SimpleDateFormat
import java.util.*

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
        Card(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(20.dp), colors = CardDefaults.cardColors(containerColor = Color(0xFF0D4D3D))) {
            Column(Modifier.padding(20.dp)) {
                Text("🌙 14 ${translateText("Ramadan", selectedLanguage)} 1447", color = Color(0xFFFFE8A0), fontSize = 20.sp, fontWeight = FontWeight.Bold)
                Text(SimpleDateFormat("EEEE, dd MMMM yyyy", Locale.getDefault()).format(Date()), color = Color.White, fontSize = 14.sp)
            }
        }
        Spacer(Modifier.height(12.dp))
        Card(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(20.dp), colors = CardDefaults.cardColors(containerColor = Color.White), elevation = CardDefaults.cardElevation(6.dp)) {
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
