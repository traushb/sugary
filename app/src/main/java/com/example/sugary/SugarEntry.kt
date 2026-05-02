package com.example.sugary

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "sugar_entries")
data class SugarEntry(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val title: String,
    val amountGrams: Double,
    val dateEpochDay: Long,
)
