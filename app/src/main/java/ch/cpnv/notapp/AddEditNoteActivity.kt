package ch.cpnv.notapp

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.Spinner
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import ch.cpnv.comptapp.data.Note
import ch.cpnv.comptapp.data.NoteDAO
import ch.cpnv.comptapp.data.NoteType

class AddEditNoteActivity : AppCompatActivity() {
    companion object {
        const val ID_NOTE = "ID_NOTE"
    }
    private lateinit var noteDAO: NoteDAO

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_add_note)
        //Remarque : n'est pas idéal car démultiplie les conneyion vers la db!
        noteDAO = NoteDAO(this)

        val et_title = this.findViewById<EditText>(R.id.a3_et_title)
        val et_text = this.findViewById<EditText>(R.id.a3_et_text)

        val spinner = this.findViewById<Spinner>(R.id.a3_spinner)

        val bnt_cancel = this.findViewById<Button>(R.id.a3_btn_cancel)
        val bnt_save = this.findViewById<Button>(R.id.a3_btn_save)


        val categories = NoteType.values()
        val spinnerAdapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, categories)
        spinnerAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinner.adapter = spinnerAdapter

        bnt_cancel.setOnClickListener {
            finish()
        }

        val idnote = intent.getIntExtra(ID_NOTE, -1)

        val editNote = noteDAO.getAll().filter{it.id == idnote}.firstOrNull()
        if (editNote != null) {
            et_title.setText(editNote.titre)
            et_text.setText(editNote.texte)
            spinner.setSelection(editNote.type.ordinal)
        }

        bnt_save.setOnClickListener {

            val title = et_title.text.toString()
            if (title.isEmpty()) {
                Toast.makeText(this, "Veuillez entrer un titre", Toast.LENGTH_SHORT).show()
            }

            val text = et_text.text.toString()

        if (editNote != null) {
            noteDAO.update(Note(editNote.id, title,  text, spinner.selectedItem as NoteType))
        } else {
            noteDAO.add(Note(titre = title, texte = text, type = spinner.selectedItem as NoteType))
        }
            finish()
            // Remarque : pourquoi on ne fait pas de clear ici?
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}