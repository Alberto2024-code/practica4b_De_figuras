package com.example.practica4b.Vista

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.practica4b.Contrac.ContracCircuito
import com.example.practica4b.Presentador.CircuitoPresentador
import com.example.practica4b.R

class CircuitoActivity : AppCompatActivity(), ContracCircuito.Vista {

    private lateinit var edtRes1: EditText
    private lateinit var edtRes2: EditText
    private lateinit var btnCalcular: Button
    private lateinit var txtResultado: TextView
    private lateinit var btnVolver: Button

    private lateinit var presentador: ContracCircuito.Presentador

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_circuito) // XML que creamos antes

        // Inicializamos componentes
        edtRes1 = findViewById(R.id.edtParametro1)
        edtRes2 = findViewById(R.id.edtParametro2)
        btnCalcular = findViewById(R.id.btnCalcularCircuito)
        txtResultado = findViewById(R.id.txtResultadoCircuito)

        // Instanciamos el Presentador
        presentador = CircuitoPresentador(this)

        // Evento del botón
        btnCalcular.setOnClickListener {
            val r1 = edtRes1.text.toString()
            val r2 = edtRes2.text.toString()

            if (r1.isNotEmpty() && r2.isNotEmpty()) {
                val resistencias = listOf(r1.toFloat(), r2.toFloat())
                presentador.calcularResistencia(resistencias, true) // ejemplo: en serie
            } else {
                showError("Por favor llena ambos campos.")
            }
        }
        val btnVolver = findViewById<Button>(R.id.btnVolver)

        btnVolver.setOnClickListener {
            // Cierra esta pantalla y regresa al menú principal
            finish()
        }

    }

    // Métodos de la interfaz Vista
    override fun showResistencia(resistencia: Float) {
        txtResultado.text = "Resistencia total: $resistencia Ω"
    }

    override fun showCorriente(corriente: Float) {
        txtResultado.text = "Corriente: $corriente A"
    }

    override fun showVoltaje(voltaje: Float) {
        txtResultado.text = "Voltaje: $voltaje V"
    }

    override fun showError(msg: String) {
        txtResultado.text = msg
    }
}
