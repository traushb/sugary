package com.example.sugary

import java.time.LocalDate

data class SugarEntry(
    val title: String,
    val amountGrams: Double,
    val date: LocalDate,
)
