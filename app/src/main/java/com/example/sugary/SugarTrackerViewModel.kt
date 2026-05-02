package com.example.sugary

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.time.LocalDate

class SugarTrackerViewModel(
    private val repository: SugarRepository,
) : ViewModel() {
    val entries: StateFlow<List<SugarEntry>> = repository.observeEntries()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())

    val totalGrams: StateFlow<Double> = entries
        .map { entryList -> entryList.sumOf { it.amountGrams } }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), 0.0)

    private val _lastExport = MutableStateFlow("")
    val lastExport: StateFlow<String> = _lastExport

    fun addEntry(title: String, grams: Double, date: LocalDate = LocalDate.now()) {
        if (title.isBlank() || grams < 0.0) return
        viewModelScope.launch {
            repository.addEntry(title = title, grams = grams, epochDay = date.toEpochDay())
        }
    }

    fun exportCsv() {
        _lastExport.value = CsvExporter.toCsv(entries.value)
    }
}
