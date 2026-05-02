package com.example.sugary

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import java.time.LocalDate

class SugarTrackerViewModel : ViewModel() {
    private val _entries = MutableStateFlow(
        listOf(
            SugarEntry(
                title = "oatmeal",
                amountGrams = 14.5,
                date = LocalDate.now(),
            ),
        ),
    )
    val entries: StateFlow<List<SugarEntry>> = _entries.asStateFlow()

    fun addEntry(title: String, amountGrams: Double, date: LocalDate = LocalDate.now()) {
        require(amountGrams >= 0.0) { "Sugar grams must be non-negative" }
        _entries.value = _entries.value + SugarEntry(
            title = title.trim(),
            amountGrams = amountGrams,
            date = date,
        )
    }

    fun totalSugarGrams(): Double = _entries.value.sumOf { it.amountGrams }
}
