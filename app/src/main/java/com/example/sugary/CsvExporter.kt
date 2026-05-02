package com.example.sugary

import java.time.LocalDate

object CsvExporter {
    fun toCsv(entries: List<SugarEntry>): String {
        val header = "date,title,grams"
        val lines = entries.joinToString("\n") { entry ->
            val date = LocalDate.ofEpochDay(entry.dateEpochDay)
            val safeTitle = entry.title.replace("\"", "\"\"")
            "${date},\"${safeTitle}\",${"%.2f".format(entry.amountGrams)}"
        }
        return if (lines.isBlank()) "$header\n" else "$header\n$lines\n"
    }
}
