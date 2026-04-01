package ch.cpnv.notapp.data

import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class DatabaseHelper(context: Context) : SQLiteOpenHelper(context, DATABASE_NAME, null, DATABASE_VERSION) {

    companion object {
        const val DATABASE_NAME = "notes.db"
        const val DATABASE_VERSION = 2 // Mise à jour de la version
        const val TABLE_NOTES = "notes"

        const val COLUMN_ID = "id"
        const val COLUMN_TITLE = "title"
        const val COLUMN_TEXT = "text"
        const val COLUMN_TYPE = "type"
        const val COLUMN_PRIORITY = "priority"
        const val COLUMN_DATE = "date"
    }

    override fun onCreate(db: SQLiteDatabase) {
        val createTable = """
            CREATE TABLE $TABLE_NOTES (
                $COLUMN_ID INTEGER PRIMARY KEY AUTOINCREMENT,
                $COLUMN_TITLE TEXT NOT NULL,
                $COLUMN_TEXT TEXT,
                $COLUMN_TYPE INTEGER NOT NULL,
                $COLUMN_PRIORITY INTEGER NOT NULL,
                $COLUMN_DATE INTEGER NOT NULL
            )
        """.trimIndent()
        db.execSQL(createTable)
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        if (oldVersion < 2) {
            val currentDate = System.currentTimeMillis()
            db.execSQL("ALTER TABLE $TABLE_NOTES ADD COLUMN $COLUMN_PRIORITY INTEGER NOT NULL DEFAULT 5")
            db.execSQL("ALTER TABLE $TABLE_NOTES ADD COLUMN $COLUMN_DATE INTEGER NOT NULL DEFAULT $currentDate")
        }
    }
}