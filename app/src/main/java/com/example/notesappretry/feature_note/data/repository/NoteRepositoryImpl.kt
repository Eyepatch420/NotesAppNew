package com.example.notesappretry.feature_note.data.repository

import com.example.notesappretry.feature_note.data.data_source.NoteDao // Changed
import com.example.notesappretry.feature_note.domain.model.Note // Changed
import com.example.notesappretry.feature_note.domain.repository.NoteRepository // Changed

class NoteRepositoryImpl(
    private val dao: NoteDao
): NoteRepository {
    override fun getAllNotes() = dao.getAllNotes()
    override suspend fun getNoteById(id: Int) = dao.getNoteById(id)
    override suspend fun insertNote(note: Note) = dao.insertNote(note)
    override suspend fun deleteNote(note: Note) = dao.deleteNote(note)

}