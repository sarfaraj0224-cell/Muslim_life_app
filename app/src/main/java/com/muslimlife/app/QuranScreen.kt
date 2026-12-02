package com.muslimlife.app

import androidx.compose.foundation.background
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
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun QuranScreen(surahNumber: Int = 1) {
    val context = LocalContext.current
    var script by remember { mutableStateOf("Uthmani") }
    var tarjumaLang by remember { mutableStateOf("Urdu") }
    var ayahs by remember { mutableStateOf<List<Ayah>>(emptyList()) }

    // Quran load - Tumhare txt se, bina internet ke
    LaunchedEffect(surahNumber) {
        val all = QuranReader.loadQuran(context)
        ayahs = QuranReader.getSurah(all, surahNumber)
    }

    val languages = listOf("English","Hindi","Urdu","Arabic","Bengali","Indonesian","Turkish","Malay","French")

    Column(modifier = Modifier.fillMaxSize().background(Color(0xFFFFF8E7))) {

        // --- 2 OPTION QURAN ---
        Row(modifier = Modifier.fillMaxWidth().padding(12.dp), horizontalArrangement = Arrangement.Center) {
            FilterChip(selected = script == "Uthmani", onClick = { script = "Uthmani" }, label = { Text("Uthmani") })
            Spacer(modifier = Modifier.width(8.dp))
            FilterChip(selected = script == "IndoPak", onClick = { script = "IndoPak" }, label = { Text("IndoPak") })
        }

        // --- 9 BHASHA TARJUMA ---
        Row(modifier = Modifier.fillMaxWidth().padding(horizontal = 12.dp), verticalAlignment = Alignment.CenterVertically) {
            Text("Tarjuma: ")
            var expanded by remember { mutableStateOf(false) }
            Box {
                Button(onClick = { expanded = true }) { Text(tarjumaLang) }
                DropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
                    languages.forEach { lang ->
                        DropdownMenuItem(text = { Text(lang) }, onClick = { tarjumaLang = lang; expanded = false })
                    }
                }
            }
            Spacer(modifier = Modifier.weight(1f))
            Text("✓ Offline", color = Color(0xFF1B5E20))
        }

        // --- GOLDEN HEADER ---
        Card(modifier = Modifier.fillMaxWidth().padding(12.dp), colors = CardDefaults.cardColors(containerColor = Color(0xFF1B5E20)), shape = RoundedCornerShape(16.dp)) {
            Column(modifier = Modifier.padding(16.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                Text("SURAH ${surahNumber}", color = Color(0xFFFFD700), fontSize = 20.sp)
                Text("بِسْمِ اللَّهِ الرَّحْمَٰنِ الرَّحِيمِ", color = Color(0xFFFFD700), fontSize = 26.sp, textAlign = TextAlign.Center)
            }
        }

        // --- AYAT LIST - COLOURFUL TAJWEED 2 NO ---
        LazyColumn(modifier = Modifier.padding(horizontal = 12.dp)) {
            items(ayahs) { ayah ->
                Card(modifier = Modifier.fillMaxWidth().padding(vertical = 6.dp), colors = CardDefaults.cardColors(containerColor = Color.White), shape = RoundedCornerShape(12.dp)) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        Text(
                            text = buildAnnotatedString {
                                for (char in ayah.text) {
                                    val color = when (char) {
                                        'ۜ', 'ۛ' -> Color.Red
                                        'ٰ', 'ٓ' -> Color.Blue
                                        'ّ' -> Color(0xFF2E7D32)
                                        else -> Color.Black
                                    }
                                    withStyle(SpanStyle(color = color)) { append(char) }
                                }
                            },
                            fontSize = 28.sp,
                            textAlign = TextAlign.Right,
                            modifier = Modifier.fillMaxWidth(),
                            lineHeight = 48.sp
                        )
                        Box(modifier = Modifier.background(Color(0xFFFFD700), RoundedCornerShape(50)).padding(horizontal = 10.dp, vertical = 2.dp).align(Alignment.End)) {
                            Text(" ${ayah.ayah} ", color = Color.Black)
                        }
                    }
                }
            }
        }
    }
}
