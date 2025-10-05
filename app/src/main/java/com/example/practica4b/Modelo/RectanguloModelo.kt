package com.example.practica4b.Modelo
import com.example.practica4b.Contrac.ContracRectangulo
class RectanguloModelo: ContracRectangulo.Modelo {

    override fun area(altura: Float, base: Float): Float
    {
        return base*altura;
    }


    override fun perimetro(altura: Float, base: Float): Float
    {
        return 2 *(base+altura);
    }
    override fun tipo(altura: Float, base: Float): String
    {
        val tipo: String;

        if(altura== base) tipo= "cuadrado"
        else tipo= "Rectangulo normal"

        return tipo;

    }
    override fun valida(altura: Float, base: Float,): Boolean
    {
        return base>0 && altura>0;
    }
}