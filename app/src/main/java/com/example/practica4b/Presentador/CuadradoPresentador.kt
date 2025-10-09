package com.example.practica4b.Presentador
import  com.example.practica4b.Contrac.ContracCuadrado;
import com.example.practica4b.Modelo.CuadradoModelo

class CuadradoPresentador(private val vista: ContracCuadrado.Vista): ContracCuadrado.Presentador
{
    private val modelo: ContracCuadrado.Modelo= CuadradoModelo();

    override fun area(l1: Float, l2: Float, l3: Float, l4: Float) {
        if(modelo.valida(l1, l2, l3, l4))
        {
            val A=modelo.area(l1, l2, l3, l4);
            vista.showArea(A);
        }else
        {
            vista.showError("datos invalidos intenta de nuevo");
        }
    }

    override fun perimetro(l1: Float, l2: Float, l3: Float, l4: Float) {
        if(modelo.valida(l1, l2, l3, l4))
        {
            val P = modelo.perimetro(l1, l2, l3, l4);
            vista.showPerimetro(P);
        }else
        {
            vista.showError("datos invados intenda de nuevo")
        }
    }

    override fun tipo(l1: Float, l2: Float, l3: Float, l4: Float)
    {

        if(modelo.valida(l1, l2, l3, l4))
        {
            val t = modelo.tipo(l1, l2, l3, l4);
            vista.showTipo(t);
        }else
        {
            vista.showError("datos invados intenda de nuevo")
        }
    }

}