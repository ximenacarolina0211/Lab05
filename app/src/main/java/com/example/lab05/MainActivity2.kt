package com.example.lab05

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class MainActivity2 : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main2)

        val btnCalcular = findViewById<Button>(R.id.calcular)
        val lblResultado = findViewById<TextView>(R.id.lblresultado)

        btnCalcular.setOnClickListener {
            try {
                val teorias = listOf(
                    R.id.lblteo1, R.id.lblteo2, R.id.lblteo3, R.id.lblteo4
                ).map { findViewById<EditText>(it).text.toString().toDouble() }

                val promedioTeoria = teorias.sortedDescending().take(3).average()

                val labs = listOf(
                    R.id.lbllab1, R.id.lbllab2, R.id.lbllab3, R.id.lbllab4,
                    R.id.lbllab5, R.id.lbllab6, R.id.lbllab7, R.id.lbllab8
                ).map { findViewById<EditText>(it).text.toString().toDouble() }

                val promedioLab = labs.average()

                var promedioFinal = (promedioTeoria * 0.30) + (promedioLab * 0.70)

                val estado = if (promedioFinal >= 10.5) "APROBADO " else "DESAPROBADO "

                lblResultado.text = """
                    Promedio Teoría: ${String.format("%.2f", promedioTeoria)}
                    Promedio Lab: ${String.format("%.2f", promedioLab)}
                    Promedio Final: ${String.format("%.2f", promedioFinal)}
                    Estado: $estado
                """.trimIndent()

            } catch (e: Exception) {
                Toast.makeText(this, "Por favor, ingrese todas las notas (0-20)", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
