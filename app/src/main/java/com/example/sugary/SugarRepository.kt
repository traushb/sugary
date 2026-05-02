package com.example.sugary

import kotlinx.coroutines.flow.Flow

class SugarRepository(private val dao: SugarEntryDao) {
    fun observeEntries(): Flow<List<SugarEntry>> = dao.observeAll()

    suspend fun addEntry(title: String, grams: Double, epochDay: Long) {
        dao.insert(
            SugarEntry(
                title = title.trim(),
                amountGrams = grams,
                dateEpochDay = epochDay,
            ),
        )
    }

    suspend fun clearAll() = dao.clearAll()
}
