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
