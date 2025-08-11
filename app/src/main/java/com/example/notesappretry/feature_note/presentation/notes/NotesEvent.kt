package com.example.notesappretry.feature_note.presentation.notes

import com.example.notesappretry.feature_note.domain.model.Note
import com.example.notesappretry.feature_note.domain.util.NoteOrder

sealed class NotesEvent {
    data class Order(val noteOrder: NoteOrder): NotesEvent() //we can now just send the note order to the view model when the user clicks on a radio button
    data class DeleteNote(val note: Note): NotesEvent() //we can now just send the note to the view model when the user clicks on the delete button
    object RestoreNote: NotesEvent()//we can now just send the note to the view model when the user clicks on the undo button
    object ToggleOrderSection: NotesEvent()//we can now just send the note to the view model when the user clicks on the toggle button

}