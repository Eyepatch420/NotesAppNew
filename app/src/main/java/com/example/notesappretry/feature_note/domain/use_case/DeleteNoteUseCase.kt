package com.example.notesappretry.feature_note.domain.use_case

import com.example.notesappretry.feature_note.domain.model.Note // Changed
import com.example.notesappretry.feature_note.domain.repository.NoteRepository // Changed

class DeleteNoteUseCase(
    private val repository: NoteRepository
) {
    suspend operator fun invoke(note: Note){
        repository.deleteNote(note)

    }
}