package com.example.lab05

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val txtMonto = findViewById<EditText>(R.id.txtMonto)
        val txtPropina = findViewById<EditText>(R.id.txtPropina)
        val txtPersona = findViewById<EditText>(R.id.txtpersona)
        val btnCalcular = findViewById<Button>(R.id.calcular)
        val lblResultado = findViewById<TextView>(R.id.lblresultado)

        btnCalcular.setOnClickListener {
            try {
                val monto = txtMonto.text.toString().toDouble()
                val propinaPorcentaje = txtPropina.text.toString().toDouble()
                val personas = txtPersona.text.toString().toInt()

                val montoPropina = monto * propinaPorcentaje
                val totalPagar = monto + montoPropina
                val montoPorPersona = totalPagar / personas

                val resultado = """
                    Monto Propina: $montoPropina
                    Total a Pagar: $totalPagar
                    Monto por Persona: $montoPorPersona
                """.trimIndent()

                lblResultado.text = resultado

            } catch (e: Exception) {
                Toast.makeText(this, "Por favor, ingrese valores válidos", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
