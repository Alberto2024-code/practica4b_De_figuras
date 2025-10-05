package com.example.practica4b.Contrac

interface ContracCircuito {
    interface Modelo {
        fun resistenciaTotal(resistencias: List<Float>, enSerie: Boolean): Float
        fun corriente(voltaje: Float, resistencia: Float): Float
        fun voltaje(corriente: Float, resistencia: Float): Float
        fun validaResistencia(resistencias: List<Float>): Boolean
    }

    interface Vista {
        fun showResistencia(resistencia: Float)
        fun showCorriente(corriente: Float)
        fun showVoltaje(voltaje: Float)
        fun showError(msg: String)
    }

    interface Presentador {
        fun calcularResistencia(resistencias: List<Float>, enSerie: Boolean)
        fun calcularCorriente(voltaje: Float, resistencia: Float)
        fun calcularVoltaje(corriente: Float, resistencia: Float)
    }
}