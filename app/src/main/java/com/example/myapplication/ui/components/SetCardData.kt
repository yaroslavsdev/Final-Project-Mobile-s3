package com.example.myapplication.ui.components

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "sets")
data class SetCardData(
    val label: String,
    val options: List<String>,
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0
)