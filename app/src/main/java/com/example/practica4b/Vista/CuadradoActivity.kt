package com.example.practica4b.Vista

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.example.practica4b.Contrac.ContracCuadrado
import com.example.practica4b.Presentador.CuadradoPresentador
import com.example.practica4b.R

class CuadradoActivity : AppCompatActivity(), ContracCuadrado.Vista {

    // Variables de interfaz
    private lateinit var etLado: EditText
    private lateinit var btnCalcular: Button
    private lateinit var tvResultado: TextView
    private lateinit var bntVover: Button
    // Presentador
    private lateinit var presentador: ContracCuadrado.Presentador

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_cuadrado)

        // 🔹 Inicializar vistas
        etLado = findViewById(R.id.etLado)
        btnCalcular = findViewById(R.id.btnCalcular)
        tvResultado = findViewById(R.id.tvResultado)
        

        // 🔹 Crear presentador
        presentador = CuadradoPresentador(this)

        // 🔹 Acción del botón
        btnCalcular.setOnClickListener {
            val texto = etLado.text.toString()
            val lado = texto.toFloatOrNull()

            if (lado != null) {
                // Si tu función area espera 4 parámetros de tipo Float
                presentador.area(lado, lado, lado, lado)
            } else {
                showError("Ingrese un valor válido")
            }
        }
        val btnVolver = findViewById<Button>(R.id.btnVolver)

        btnVolver.setOnClickListener {
            // Cierra esta pantalla y regresa al menú principal
            finish()
        }

    }

    // 🔹 Implementación de la interfaz Vista
    override fun showArea(area: Float) {
        tvResultado.text = "Área: $area"
    }

    override fun showPerimetro(perimetro: Float) {
        tvResultado.text = "Perímetro: $perimetro"
    }

    override fun showTipo(tipo: String) {
        tvResultado.text= "$tipo";
    }

    override fun showError(msg: String) {
        tvResultado.text = msg
    }
}