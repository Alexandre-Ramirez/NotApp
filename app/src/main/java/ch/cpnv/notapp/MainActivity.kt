package ch.cpnv.notapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        findViewById<Button>(R.id.btnList).setOnClickListener {
            startActivity(Intent(this, NoteListActivity::class.java))
        }

        findViewById<Button>(R.id.btnAdd).setOnClickListener {
            startActivity(Intent(this, AddEditNoteActivity::class.java))
        }

        // Nouveau bouton pour les statistiques
        findViewById<Button>(R.id.btnStats).setOnClickListener {
            startActivity(Intent(this, StatActivity::class.java))
        }
    }
}