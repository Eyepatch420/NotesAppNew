package com.example.notesappretry.feature_note.data.data_source

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.notesappretry.feature_note.domain.model.Note // Changed this line

@Database(
    entities = [Note::class],
    version = 1
)
abstract class NoteDatabase: RoomDatabase() {

    abstract val noteDao: NoteDao

    companion object{
        const val DATABASE_NAME = "notes_db"

    }
}