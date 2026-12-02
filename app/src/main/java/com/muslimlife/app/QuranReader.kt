package com.muslimlife.app

import android.content.Context

data class Ayah(
    val surah: Int,
    val ayah: Int,
    val text: String
)

object QuranReader {
    // Tumhara quran-uthmani.txt - Format: Surah|Ayah|Text
    fun loadQuran(context: Context): List<Ayah> {
        val list = mutableListOf<Ayah>()
        try {
            val lines = context.assets.open("quran-uthmani.txt").bufferedReader().readLines()
            for (line in lines) {
                val parts = line.split("|", limit = 3)
                if (parts.size == 3) {
                    list.add(
                        Ayah(
                            surah = parts[0].toIntOrNull() ?: 0,
                            ayah = parts[1].toIntOrNull() ?: 0,
                            text = parts[2]
                        )
                    )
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
}
