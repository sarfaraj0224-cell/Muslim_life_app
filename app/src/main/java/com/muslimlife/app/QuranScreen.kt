package com.muslimlife.app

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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

data class SurahItem(val number: Int, val name: String, val arabic: String, val ayat: Int, val meaning: String)

val quranSurahs = listOf(
    SurahItem(1, "Al-Fatiha", "الفاتحة", 7, "Khulne Wali"),
    SurahItem(2, "Al-Baqarah", "البقرة", 286, "Gaay"),
    SurahItem(3, "Aal-e-Imran", "آل عمران", 200, "Imran Ka Parivaar"),
    SurahItem(36, "Ya-Sin", "يس", 83, "Quran Ka Dil"),
    SurahItem(55, "Ar-Rahman", "الرحمن", 78, "Bahut Meherban"),
    SurahItem(67, "Al-Mulk", "الملك", 30, "Badshahat"),
    SurahItem(78, "An-Naba", "النبأ", 40, "Khabar"),
    SurahItem(112, "Al-Ikhlas", "الإخلاص", 4, "Shuddhata"),
    SurahItem(113, "Al-Falaq", "الفلق", 5, "Subah"),
    SurahItem(114, "An-Nas", "الناس", 6, "Log")
)

@Composable
fun QuranScreen(onBack: () -> Unit) {
    var search by remember { mutableStateOf("") }
    var selected by remember { mutableStateOf<SurahItem?>(null) }

    Column(modifier = Modifier.fillMaxSize().background(Color(0xFF0D3B2E)).padding(16.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Button(onClick = onBack, colors = ButtonDefaults.buttonColors(containerColor = Color.White)) {
                Text("← Wapas", color = Color.Black)
            }
            Spacer(modifier = Modifier.width(12.dp))
            Text("Quran Shareef", color = Color.White, fontSize = 22.sp, fontWeight = FontWeight.Bold)
        }

        Spacer(modifier = Modifier.height(16.dp))

        if (selected == null) {
            OutlinedTextField(
                value = search,
                onValueChange = { search = it },
                label = { Text("Surah Dhoondo...", color = Color.White) },
                modifier = Modifier.fillMaxWidth(),
                colors = OutlinedTextFieldDefaults.colors(focusedTextColor = Color.White, unfocusedTextColor = Color.White)
            )
            Spacer(modifier = Modifier.height(12.dp))
            LazyColumn {
                items(quranSurahs.filter { it.name.contains(search, ignoreCase = true) }) { surah ->
                    Card(
                        modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp).clickable { selected = surah },
                        colors = CardDefaults.cardColors(containerColor = Color.White),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                            Text("${surah.number}", fontWeight = FontWeight.Bold, fontSize = 18.sp, color = Color(0xFF0D3B2E))
                            Spacer(modifier = Modifier.width(16.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text(surah.name, fontWeight = FontWeight.Bold, fontSize = 18.sp)
                                Text("${surah.meaning} • ${surah.ayat} Ayat", color = Color.Gray, fontSize = 13.sp)
                            }
                            Text(surah.arabic, fontSize = 22.sp, color = Color(0xFF0D3B2E))
                        }
                    }
                }
            }
        } else {
            Card(modifier = Modifier.fillMaxWidth(), colors = CardDefaults.cardColors(containerColor = Color.White)) {
                Column(modifier = Modifier.padding(20.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(selected!!.arabic, fontSize = 32.sp, textAlign = TextAlign.Center)
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(selected!!.name, fontSize = 22.sp, fontWeight = FontWeight.Bold)
                    Text("${selected!!.ayat} Ayat", color = Color.Gray)
                    Spacer(modifier = Modifier.height(16.dp))
                    Text("Bismillah Hir Rahman Nir Raheem", textAlign = TextAlign.Center, fontSize = 16.sp)
                    Spacer(modifier = Modifier.height(12.dp))
                    Text("Is Surah ki poori Ayat jald hi yahan add hogi. Abhi ke liye Surah ko padhne ke liye neeche dua karein.", textAlign = TextAlign.Center, color = Color.DarkGray)
                    Spacer(modifier = Modifier.height(20.dp))
                    Button(onClick = { selected = null }) { Text("Sab Surah Dekho") }
                }
            }
        }
    }
}
