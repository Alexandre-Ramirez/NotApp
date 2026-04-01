package ch.cpnv.notapp

import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.RectF
import android.os.Bundle
import android.view.View
import android.widget.FrameLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import ch.cpnv.notapp.data.Note
import ch.cpnv.notapp.data.NoteDAO

class StatActivity : AppCompatActivity() {

    private lateinit var noteDAO: NoteDAO

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_stat)

        noteDAO = NoteDAO(this)
        val notes = noteDAO.getAllNotes()

        val tvTotalNotes = findViewById<TextView>(R.id.tvTotalNotes)
        val tvAvgPriority = findViewById<TextView>(R.id.tvAvgPriority)
        val chartContainer = findViewById<FrameLayout>(R.id.chartContainer)

        // Statistiques globales
        tvTotalNotes.text = "Nombre total de notes : ${notes.size}"

        val avg = if (notes.isNotEmpty()) notes.map { it.priority }.average() else 0.0
        tvAvgPriority.text = "Valeur moyenne des priorités : ${String.format("%.2f", avg)}"

        // Ajout du PieChart via une vue personnalisée
        if (notes.isNotEmpty()) {
            val pieChartView = PieChartView(this, notes)
            chartContainer.addView(pieChartView)
        }
    }
}

// Vue Custom pour dessiner le diagramme circulaire sans librairie tierce
class PieChartView(context: Context, private val notes: List<Note>) : View(context) {
    private val paint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        style = Paint.Style.FILL
    }
    private val rectF = RectF()
    // Couleurs simples pour la séparation (à ajuster selon les types)
    private val colors = listOf(Color.RED, Color.GREEN, Color.BLUE, Color.YELLOW, Color.MAGENTA)

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)

        val w = width.toFloat()
        val h = height.toFloat()
        val radius = Math.min(w, h) / 2.5f

        rectF.set(w / 2 - radius, h / 2 - radius, w / 2 + radius, h / 2 + radius)

        val typeCounts = notes.groupingBy { it.type }.eachCount()
        val totalNotes = notes.size.toFloat()
        var startAngle = 0f

        var colorIndex = 0
        for ((_, count) in typeCounts) {
            val sweepAngle = (count / totalNotes) * 360f
            paint.color = colors[colorIndex % colors.size]
            canvas.drawArc(rectF, startAngle, sweepAngle, true, paint)
            startAngle += sweepAngle
            colorIndex++
        }
    }
}