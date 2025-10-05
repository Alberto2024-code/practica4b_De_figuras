package com.example.practica4b.Modelo

import com.example.practica4b.Contrac.ContracCircuito

class CircuitoModelo: ContracCircuito.Modelo {
    override fun resistenciaTotal(resistencias: List<Float>, enSerie: Boolean): Float {
        return if (enSerie) {
            resistencias.sum()
        } else {
            // Paralelo: 1/Rtotal = 1/R1 + 1/R2 + ...
            resistencias.map { 1 / it }.sum().let { 1 / it }
        }
    }

    override fun corriente(voltaje: Float, resistencia: Float): Float {
        return voltaje / resistencia
    }

    override fun voltaje(corriente: Float, resistencia: Float): Float {
        return corriente * resistencia
    }

    override fun validaResistencia(resistencias: List<Float>): Boolean {
        return resistencias.all { it > 0 }
    }
}