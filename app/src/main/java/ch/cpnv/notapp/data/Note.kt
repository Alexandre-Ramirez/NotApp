package ch.cpnv.comptapp.data

data class Note(
    var id: Long = -1,
    var title: String,
    var text: String,
    var type: NoteType,
    var priority: Int = 5,
    var date: Long = System.currentTimeMillis()
)

