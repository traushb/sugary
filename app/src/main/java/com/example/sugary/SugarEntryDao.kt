package com.example.sugary

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface SugarEntryDao {
    @Query("SELECT * FROM sugar_entries ORDER BY dateEpochDay ASC, id ASC")
    fun observeAll(): Flow<List<SugarEntry>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(entry: SugarEntry)

    @Query("DELETE FROM sugar_entries")
    suspend fun clearAll()
}
