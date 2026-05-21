package com.example.project.model

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.io.Serializable

@Entity(tableName = "notes_table")
data class Note(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val title: String,
    val module: String,
    val content: String,
    val category: String,
    val isFavorite: Boolean = false,
    val createdAt: String
) : Serializable