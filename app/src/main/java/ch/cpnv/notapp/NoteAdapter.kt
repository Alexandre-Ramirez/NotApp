package ch.cpnv.notapp

import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import ch.cpnv.comptapp.data.Note


class NoteAdapter(private var notes: List<Note>, private val onDeleteClick: (Note) -> Unit) :
    RecyclerView.Adapter<NoteAdapter.NoteViewHolder>(){
        companion object {
            const val TEXT_LIMIT = 40
        }
    class NoteViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val title: TextView = itemView.findViewById(R.id.tv_title)
        val text: TextView = itemView.findViewById(R.id.tv_text)
        val btnDeleteitem : ImageButton = itemView.findViewById(R.id.btn_deleteitem)
        val btnEditItem : ImageButton = itemView.findViewById(R.id.btn_edititem)

        val container: View = itemView.findViewById(R.id.note_item_Container)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): NoteViewHolder {
        // Create a new view, which defines the UI of the list item
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.note_item, parent, false)

        return NoteViewHolder(view)
    }

    override fun onBindViewHolder(holder: NoteViewHolder, position: Int) {

        val note = notes[position]

        holder.container.setBackgroundColor(note.type.color)

        holder.title.text = note.titre
        var textValue = note.texte
        if (textValue.length > TEXT_LIMIT)
            textValue = note.texte.take(TEXT_LIMIT) + "..."

        holder.text.text = textValue
        holder.btnDeleteitem.setOnClickListener {
            onDeleteClick(note)
        }

        holder.btnEditItem.setOnClickListener {
            val context = holder.itemView.context
            val intent = Intent(context, AddEditNoteActivity::class.java).apply {
                putExtra(AddEditNoteActivity.ID_NOTE, note.id)
            }
            context.startActivity(intent)
        }
    }

    override fun getItemCount() :Int {
        return notes.size
    }

    fun update(newNotes: List<Note>) {
            notes = newNotes
            notifyDataSetChanged()
    }

}