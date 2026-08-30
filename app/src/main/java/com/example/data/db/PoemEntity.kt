package com.example.data.db

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "poems")
data class PoemEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0L,
    val originalInput: String,
    val poeticProse: String,
    val moodStyle: String,
    val cardTheme: String = "Starlight",
    val isFavorite: Boolean = false,
    val timestamp: Long = System.currentTimeMillis()
)
