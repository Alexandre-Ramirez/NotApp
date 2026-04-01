package ch.cpnv.notapp

import android.app.DatePickerDialog
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.Spinner
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import ch.cpnv.notapp.data.Note
import ch.cpnv.notapp.data.NoteDAO
import ch.cpnv.notapp.data.NoteType
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale

class AddEditNoteActivity : AppCompatActivity() {

    private lateinit var noteDAO: NoteDAO
    private var noteId: Long = -1
    private var selectedDate: Long = System.currentTimeMillis()

    private lateinit var etTitle: EditText
    private lateinit var etText: EditText
    private lateinit var spinnerType: Spinner
    private lateinit var spinnerPriority: Spinner
    private lateinit var tvDate: TextView
    private lateinit var btnPickDate: Button
    private lateinit var btnSave: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_edit_note)

        noteDAO = NoteDAO(this)

        etTitle = findViewById(R.id.etTitle)
        etText = findViewById(R.id.etText)
        spinnerType = findViewById(R.id.spinnerType)
        spinnerPriority = findViewById(R.id.spinnerPriority)
        tvDate = findViewById(R.id.tvDate)
        btnPickDate = findViewById(R.id.btnPickDate)
        btnSave = findViewById(R.id.btnSave)

        spinnerType.adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, NoteType.values().map { it.name })

        // Spinner Priorités (1 à 5)
        val priorities = arrayOf(1, 2, 3, 4, 5)
        spinnerPriority.adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, priorities)
        spinnerPriority.setSelection(4)

        updateDateText()

        btnPickDate.setOnClickListener {
            val calendar = Calendar.getInstance()
            DatePickerDialog(this, { _, year, month, dayOfMonth ->
                val cal = Calendar.getInstance()
                cal.set(year, month, dayOfMonth)
                selectedDate = cal.timeInMillis
                updateDateText()
            }, calendar.get(Calendar.YEAR), calendar.get(Calendar.MONTH), calendar.get(Calendar.DAY_OF_MONTH)).show()
        }

        btnSave.setOnClickListener {
            val title = etTitle.text.toString()
            val text = etText.text.toString()
            val type = NoteType.values()[spinnerType.selectedItemPosition]
            val priority = spinnerPriority.selectedItem as Int

            val note = Note(
                id = if (noteId == -1L) -1 else noteId,
                title = title,
                text = text,
                type = type,
                priority = priority,
                date = selectedDate
            )

            if (noteId == -1L) {
                noteDAO.insert(note)
            } else {
                noteDAO.update(note)
            }
            finish()
        }
    }

    private fun updateDateText() {
        val sdf = SimpleDateFormat("dd.MM.yyyy", Locale.getDefault())
        tvDate.text = sdf.format(Date(selectedDate))
    }
}