package ch.cpnv.notapp.data

import android.content.ContentValues
import android.content.Context
import android.database.Cursor

class NoteDAO(context: Context) {
    private val dbHelper = DatabaseHelper(context)

    fun insert(note: Note): Long {
        val db = dbHelper.writableDatabase
        val values = ContentValues().apply {
            put(DatabaseHelper.COLUMN_TITLE, note.title)
            put(DatabaseHelper.COLUMN_TEXT, note.text)
            put(DatabaseHelper.COLUMN_TYPE, note.type.ordinal)
            put(DatabaseHelper.COLUMN_PRIORITY, note.priority)
            put(DatabaseHelper.COLUMN_DATE, note.date)
        }
        return db.insert(DatabaseHelper.TABLE_NOTES, null, values)
    }

    fun update(note: Note): Int {
        val db = dbHelper.writableDatabase
        val values = ContentValues().apply {
            put(DatabaseHelper.COLUMN_TITLE, note.title)
            put(DatabaseHelper.COLUMN_TEXT, note.text)
            put(DatabaseHelper.COLUMN_TYPE, note.type.ordinal)
            put(DatabaseHelper.COLUMN_PRIORITY, note.priority)
            put(DatabaseHelper.COLUMN_DATE, note.date)
        }
        return db.update(DatabaseHelper.TABLE_NOTES, values, "${DatabaseHelper.COLUMN_ID} = ?", arrayOf(note.id.toString()))
    }

    fun delete(id: Long) {
        val db = dbHelper.writableDatabase
        db.delete(DatabaseHelper.TABLE_NOTES, "${DatabaseHelper.COLUMN_ID} = ?", arrayOf(id.toString()))
    }

    fun getAllNotes(): List<Note> {
        val notes = mutableListOf<Note>()
        val db = dbHelper.readableDatabase
        val cursor: Cursor = db.rawQuery("SELECT * FROM ${DatabaseHelper.TABLE_NOTES}", null)

        if (cursor.moveToFirst()) {
            do {
                val id = cursor.getLong(cursor.getColumnIndexOrThrow(DatabaseHelper.COLUMN_ID))
                val title = cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COLUMN_TITLE))
                val text = cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COLUMN_TEXT))
                val typeOrdinal = cursor.getInt(cursor.getColumnIndexOrThrow(DatabaseHelper.COLUMN_TYPE))
                val priority = cursor.getInt(cursor.getColumnIndexOrThrow(DatabaseHelper.COLUMN_PRIORITY))
                val date = cursor.getLong(cursor.getColumnIndexOrThrow(DatabaseHelper.COLUMN_DATE))

                val type = NoteType.values().getOrElse(typeOrdinal) { NoteType.WORK }

                notes.add(Note(id, title, text, type, priority, date))
            } while (cursor.moveToNext())
        }
        cursor.close()
        return notes
    }
}