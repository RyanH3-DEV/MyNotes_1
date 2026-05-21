package com.example.project

import android.app.Application
import com.example.project.data.local.NoteDatabase
import com.example.project.repository.NoteRepository

class NoteApplication : Application() {

    // J'instancie la base de données de manière paresseuse (lazy)
    val database by lazy { NoteDatabase.getDatabase(this) }

    // J'instancie le repository en lui passant le DAO de la base
    val repository by lazy { NoteRepository(database.noteDao()) }
}