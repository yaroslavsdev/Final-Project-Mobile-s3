package com.example.myapplication.data

import androidx.room.TypeConverter

class Convert {
    @TypeConverter
    fun fromList(list: List<String>): String {
        return list.joinToString("\n")
    }

    @TypeConverter
    fun toList(data: String): List<String> {
        if (data.isEmpty()) return emptyList()
        return data.split("\n")
    }
}