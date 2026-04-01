package ch.cpnv.notapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageButton
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import ch.cpnv.comptapp.data.Note
import ch.cpnv.comptapp.data.NoteDAO
import com.google.android.material.button.MaterialButton

class NoteListActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: NoteAdapter
    private lateinit var noteDAO: NoteDAO
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // enableEdgeToEdge()
        setContentView(R.layout.activity_note_list)

        recyclerView = findViewById(R.id.a2_recycler_notes)
        noteDAO = NoteDAO(this)

        recyclerView.layoutManager = LinearLayoutManager(this)

        adapter = NoteAdapter(noteDAO.getAll(), ::deleteNote)

        recyclerView.adapter = adapter

        val btnNew = this.findViewById<MaterialButton>(R.id.a2_btn_new)
        val btnBack = this.findViewById<MaterialButton>(R.id.a2_btn_back)

        btnBack.setOnClickListener {
            // REMARQUE : juste un finish pas de startActivity(intent)
            finish()
        }

        btnNew.setOnClickListener {
            val intent = Intent(this, AddEditNoteActivity::class.java)
            startActivity(intent)
        }


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    override fun onResume() {
        super.onResume()
        // REMARQUE :
        // remettre la liste à jour
        adapter.update(noteDAO.getAll())
    }

    fun deleteNote(note: Note){
        noteDAO.delete(note.id)
        adapter.update(noteDAO.getAll())
    }
}