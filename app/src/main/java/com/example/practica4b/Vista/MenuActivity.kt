package com.example.practica4b.Vista

import android.content.Intent
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.Spinner
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.practica4b.R

class MenuActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_menu)

        val spinnerFiguras = findViewById<Spinner>(R.id.spinnerFiguras)
        val btnIr = findViewById<Button>(R.id.btnIr)

        // Lista de figuras
        val figuras = listOf("Selecciona una figura", "Rectángulo", "Triángulo", "Cuadrado", "Círculo")

        val adaptador = ArrayAdapter(this, android.R.layout.simple_spinner_item, figuras)
        adaptador.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinnerFiguras.adapter = adaptador

        btnIr.setOnClickListener {
            val seleccion = spinnerFiguras.selectedItem.toString()

            when (seleccion) {
                "Rectángulo" -> startActivity(Intent(this, RectanguloActivity::class.java))
                "Triángulo" -> startActivity(Intent(this, MainActivity::class.java))
                "Cuadrado" -> startActivity(Intent(this, CuadradoActivity::class.java))
                "Círculo" -> startActivity(Intent(this, CircuitoActivity::class.java))
                else -> Toast.makeText(this, "Seleccione una figura válida", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
