package com.example.sugary

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(entities = [SugarEntry::class], version = 1, exportSchema = false)
abstract class SugaryDatabase : RoomDatabase() {
    abstract fun sugarEntryDao(): SugarEntryDao
}
