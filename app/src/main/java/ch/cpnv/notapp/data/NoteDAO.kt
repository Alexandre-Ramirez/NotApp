package ch.cpnv.comptapp.data

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.util.Log

class NoteDAO(context: Context){

    private val dbHelper = DatabaseHelper(context)
    private val db: SQLiteDatabase = dbHelper.writableDatabase
    fun add(note: Note): Long {
        val values = ContentValues().apply {
            put(DatabaseHelper.COLUMN_TITLE, note.titre)
            put(DatabaseHelper.COLUMN_TEXT, note.texte)
            put(DatabaseHelper.COLUMN_TYPE, note.type.ordinal)
        }
        return db.insert(DatabaseHelper.TABLE_NOTES
            , null, values)
    }

    fun delete(id: Int) {
        db.delete(DatabaseHelper.TABLE_NOTES
            ,
            "id = ?"
            , arrayOf(id.toString()))
    }

    fun getAll() : List<Note>{
        // Construire la requête SQL
        val sql =  "SELECT * FROM ${DatabaseHelper.TABLE_NOTES}"

        // Exécution de la requête
        val cursor = db.rawQuery(sql, null)

        val result = mutableListOf<Note>()
        while (cursor.moveToNext()) {
            val id = cursor.getInt(cursor.getColumnIndexOrThrow(DatabaseHelper.COLUMN_ID))
            val title = cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COLUMN_TITLE))
            val text = cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COLUMN_TEXT))
            val type = NoteType.entries[cursor.getInt(cursor.getColumnIndexOrThrow(DatabaseHelper.COLUMN_TYPE))]

            result.add(Note(id, title, text, type ))
        }
        cursor.close()

        return result
    }

    fun update(note: Note): Int {
        val values = ContentValues().apply {
            put(DatabaseHelper.COLUMN_TITLE, note.titre)
            put(DatabaseHelper.COLUMN_TEXT, note.texte)
            put(DatabaseHelper.COLUMN_TYPE, note.type.ordinal)
        }

        return db.update(
            DatabaseHelper.TABLE_NOTES,
            values,
            "${DatabaseHelper.COLUMN_ID} = ?",
            arrayOf(note.id.toString())
        )
    }
}