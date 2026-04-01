package ch.cpnv.notapp

import android.os.Bundle
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.Spinner
import android.widget.Switch
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import ch.cpnv.notapp.data.Note
import ch.cpnv.notapp.data.NoteDAO

class NoteListActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: NoteAdapter
    private lateinit var noteDAO: NoteDAO
    private var notesList: List<Note> = emptyList()

    private lateinit var switchSort: Switch
    private lateinit var spinnerSort: Spinner

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_note_list)

        noteDAO = NoteDAO(this)

        recyclerView = findViewById(R.id.recyclerViewNotes)
        recyclerView.layoutManager = LinearLayoutManager(this)

        switchSort = findViewById(R.id.switchSort)
        spinnerSort = findViewById(R.id.spinnerSort)

        // Configuration du spinner
        val sortOptions = arrayOf("Date (plus récent en haut)", "Priorité (de 1 à 5)")
        spinnerSort.adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, sortOptions)

        // Gestion du Switch
        switchSort.setOnCheckedChangeListener { _, _ -> updateListDisplay() }

        // Gestion du Spinner
        spinnerSort.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>?, view: View?, position: Int, id: Long) {
                if (switchSort.isChecked) {
                    updateListDisplay()
                }
            }
            override fun onNothingSelected(parent: AdapterView<*>?) {}
        }
    }

    override fun onResume() {
        super.onResume()
        notesList = noteDAO.getAllNotes()
        updateListDisplay()
    }

    private fun updateListDisplay() {
        var displayList = notesList

        if (switchSort.isChecked) {
            displayList = when (spinnerSort.selectedItemPosition) {
                0 -> notesList.sortedByDescending { it.date } // Date
                1 -> notesList.sortedBy { it.priority } // Priorité
                else -> notesList
            }
        }

        if (!::adapter.isInitialized) {
            adapter = NoteAdapter(displayList) { note ->
            }
            recyclerView.adapter = adapter
        } else {
            adapter.updateData(displayList)
        }
    }
}