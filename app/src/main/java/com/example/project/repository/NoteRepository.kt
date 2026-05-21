package com.example.project.repository

import com.example.project.data.local.NoteDao
import com.example.project.model.Note
import kotlinx.coroutines.flow.Flow

class NoteRepository(private val noteDao: NoteDao) {

    val allNotes: Flow<List<Note>> = noteDao.getAllNotes()

    fun searchNotes(query: String): Flow<List<Note>> {
        return noteDao.searchNotes(query)
    }

    suspend fun insert(note: Note) {
        noteDao.insert(note)
    }

    suspend fun update(note: Note) {
        noteDao.update(note)
    }

    suspend fun delete(id: Int) {
        noteDao.deleteById(id)
    }

    suspend fun updateFavorite(note: Note) {
        noteDao.updateFavorite(note.id, !note.isFavorite)
    }
}