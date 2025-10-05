package com.example.practica4b.Presentador
import com.example.practica4b.Contrac.ContracCircuito
import com.example.practica4b.Modelo.CircuitoModelo
class CircuitoPresentador(private val vista: ContracCircuito.Vista): ContracCircuito.Presentador
{
    private val modelo: ContracCircuito.Modelo= CircuitoModelo();

    override fun calcularResistencia(resistencias: List<Float>, enSerie: Boolean) {
        if (modelo.validaResistencia(resistencias)) {
            val r = modelo.resistenciaTotal(resistencias, enSerie)
            vista.showResistencia(r)
        } else {
            vista.showError("Resistencias inválidas")
        }
    }

    override fun calcularCorriente(voltaje: Float, resistencia: Float) {
        if (resistencia > 0) {
            val i = modelo.corriente(voltaje, resistencia)
            vista.showCorriente(i)
        } else {
            vista.showError("Resistencia inválida")
        }
    }

    override fun calcularVoltaje(corriente: Float, resistencia: Float) {
        if (resistencia > 0) {
            val v = modelo.voltaje(corriente, resistencia)
            vista.showVoltaje(v)
        } else {
            vista.showError("Resistencia inválida")
        }
    }
}