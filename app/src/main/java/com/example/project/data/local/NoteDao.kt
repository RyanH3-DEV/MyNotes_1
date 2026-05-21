package com.example.project.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.project.model.Note
import kotlinx.coroutines.flow.Flow

@Dao
interface NoteDao {

    @Query("SELECT * FROM notes_table ORDER BY id DESC")
    fun getAllNotes(): Flow<List<Note>>

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    fun insert(note: Note)

    @Update
    fun update(note: Note)

    @Query("DELETE FROM notes_table WHERE id = :id")
    fun deleteById(id: Int)

    @Query("SELECT * FROM notes_table WHERE title LIKE :searchQuery OR module LIKE :searchQuery ORDER BY id DESC")
    fun searchNotes(searchQuery: String): Flow<List<Note>>

    @Query("UPDATE notes_table SET isFavorite = :isFavorite WHERE id = :id")
    fun updateFavorite(id: Int, isFavorite: Boolean)
}