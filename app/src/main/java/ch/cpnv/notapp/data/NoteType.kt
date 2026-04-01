package ch.cpnv.comptapp.data


import android.graphics.Color

enum class NoteType(val displayName: String, val color: Int) {
    Maison("Maison", Color.parseColor("#72A5F5")),
    Ecole("Ecole", Color.parseColor("#FFCA78")),
    Divers("Divers", Color.parseColor("#81B181"))
} 