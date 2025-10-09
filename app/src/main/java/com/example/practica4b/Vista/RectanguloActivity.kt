package com.example.practica4b.Vista

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.practica4b.Contrac.ContracRectangulo
import com.example.practica4b.Presentador.RectanguloPresentador
import com.example.practica4b.R

class RectanguloActivity : AppCompatActivity(), ContracRectangulo.Vista {

    private lateinit var editLado1: EditText
    private lateinit var editLado2: EditText
    private lateinit var btnCalcular: Button
    private lateinit var txtResultado: TextView

    private lateinit var presentador: ContracRectangulo.Presentador

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_rectangulo)

        // Inicializamos componentes
        editLado1 = findViewById(R.id.edtl1)
        editLado2 = findViewById(R.id.edtl2)
        btnCalcular = findViewById(R.id.btnArea)
        txtResultado = findViewById(R.id.txvRes)

        // Instanciamos el presentador
        presentador = RectanguloPresentador(this)

        // Evento del botón
        btnCalcular.setOnClickListener {
            val l1 = editLado1.text.toString()
            val l2 = editLado2.text.toString()

            if (l1.isNotEmpty() && l2.isNotEmpty()) {
                val lado1 = l1.toFloat()
                val lado2 = l2.toFloat()
                presentador.tipo(lado1, lado2) // ahora coincide con el Contrato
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

    // Implementación de la interfaz Vista
    override fun showArea(area: Float) {
        txtResultado.text = "Área: $area"
    }

    override fun showPerimetro(perimetro: Float) {
        txtResultado.text = "Perímetro: $perimetro"
    }

    override fun showTipo(tipo: String) {
        txtResultado.text = "Tipo: $tipo"
    }

    override fun showError(msg: String) {
        txtResultado.text = msg
    }
}

