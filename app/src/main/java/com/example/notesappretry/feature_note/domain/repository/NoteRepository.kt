package com.example.notesappretry.feature_note.domain.repository

import com.example.notesappretry.feature_note.domain.model.Note // Changed
import kotlinx.coroutines.flow.Flow

interface NoteRepository {
    fun getAllNotes(): Flow<List<Note>>
    suspend fun getNoteById(id: Int): Note?
    suspend fun insertNote(note: Note)
    suspend fun deleteNote(note: Note)

}