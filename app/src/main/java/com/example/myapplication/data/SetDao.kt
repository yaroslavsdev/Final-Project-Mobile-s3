package com.example.myapplication.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.example.myapplication.ui.components.SetCardData
import kotlinx.coroutines.flow.Flow

@Dao
interface SetDao {
    @Query("SELECT * FROM sets")
    fun getAllSets(): Flow<List<SetCardData>>

    @Query("SELECT COUNT(*) FROM sets")
    suspend fun getCount(): Int

    @Insert
    suspend fun insertSet(set: SetCardData): Long

    @Update
    suspend fun updateSet(set: SetCardData)

    @Query("DELETE FROM sets WHERE id = :id")
    suspend fun deleteSetById(id: Int)
}