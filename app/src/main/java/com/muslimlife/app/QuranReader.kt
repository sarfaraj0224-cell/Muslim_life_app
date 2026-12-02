package com.muslimlife.app

import android.content.Context

data class Ayah(
    val surah: Int,
    val ayah: Int,
    val text: String
)

object QuranReader {

    fun loadQuran(context: Context, type: String = "Uthmani"): List<Ayah> {
        val fileName = if (type == "IndoPak") "quran-indopak.txt" else "quran-uthmani.txt"
        val list = mutableListOf<Ayah>()
        try {
            val lines = context.assets.open(fileName).bufferedReader().readLines()
            for (line in lines) {
                if (line.isBlank()) continue
                val parts = line.split("|", limit = 3)
                if (parts.size == 3) {
                    val s = parts[0].trim().toIntOrNull() ?: continue
                    val a = parts[1].trim().toIntOrNull() ?: continue
                    list.add(Ayah(s, a, parts[2]))
                }
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
        return list
    }

    fun getSurah(all: List<Ayah>, surahNumber: Int): List<Ayah> {
        return all.filter { it.surah == surahNumber }
    }

    fun loadTranslation(context: Context, lang: String, surahNumber: Int): List<String> {
        val fileName = when (lang.lowercase()) {
            "hindi" -> "translation-hindi.txt"
            "urdu" -> "translation-urdu.txt"
            "english" -> "translation-english.txt"
            else -> "translation-hindi.txt"
        }
        val list = mutableListOf<String>()
        try {
            val lines = context.assets.open(fileName).bufferedReader().readLines()
            for (line in lines) {
                if (line.isBlank()) continue
                val parts = line.split("|", limit = 3)
                if (parts.size == 3) {
                    val s = parts[0].trim().toIntOrNull() ?: continue
                    if (s == surahNumber) list.add(parts[2])
                } else {
                    list.add(line)
                }
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
        return list
    }
}
