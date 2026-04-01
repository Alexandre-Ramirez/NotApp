package ch.cpnv.comptapp.data

data class Note(
    val id: Int = 0,
    val titre: String,
    val texte: String,
    val type : NoteType
)

