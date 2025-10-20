package com.denisfernandez.conecta4kotlin

import android.graphics.drawable.GradientDrawable
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TableLayout
import android.widget.TableRow
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private val rows = 6
    private val cols = 7
    private lateinit var tableLayout: TableLayout
    private lateinit var buttonRow: LinearLayout
    private val board = Array(rows) { Array(cols) { 0 } } // 0 = buit, 1 = jugador1, 2 = jugador2
    private val cells = Array(rows) { arrayOfNulls<ImageView>(cols) }
    private var currentPlayer = 1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        tableLayout = findViewById(R.id.tableLayout)
        buttonRow = findViewById(R.id.buttonRow)

        crearBotons()
        crearMatriu()
    }

    private fun crearBotons() {
        for (col in 0 until cols) {
            val button = Button(this)
            button.text = "↓"

            val params = LinearLayout.LayoutParams(
                0,  // amplada = 0 per usar weight
                LinearLayout.LayoutParams.WRAP_CONTENT,
                1f // cada botó ocupa 1 part del LinearLayout
            )
            button.layoutParams = params

            button.setOnClickListener { dropPiece(col) }
            buttonRow.addView(button)
        }
    }


    private fun crearMatriu() {
        for (row in 0 until rows) {
            val tableRow = TableRow(this)
            for (col in 0 until cols) {
                val cell = ImageView(this)
                cell.setImageDrawable(createCircleDrawable(android.R.color.darker_gray))
                cell.layoutParams = TableRow.LayoutParams(100, 100)
                cells[row][col] = cell
                tableRow.addView(cell)
            }
            tableLayout.addView(tableRow)
        }
    }

    private fun dropPiece(col: Int) {
        for (row in rows - 1 downTo 0) {
            if (board[row][col] == 0) {
                board[row][col] = currentPlayer
                cells[row][col]?.setImageDrawable(
                    createCircleDrawable(
                        if (currentPlayer == 1) android.R.color.holo_red_dark
                        else android.R.color.holo_orange_light
                    )
                )
                currentPlayer = if (currentPlayer == 1) 2 else 1
                break
            }
        }
    }

    private fun createCircleDrawable(colorRes: Int): GradientDrawable {
        val drawable = GradientDrawable()
        drawable.shape = GradientDrawable.OVAL
        drawable.setColor(resources.getColor(colorRes, null))
        drawable.setStroke(4, resources.getColor(android.R.color.black, null))
        return drawable
    }
}
