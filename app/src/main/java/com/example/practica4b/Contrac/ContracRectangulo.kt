package com.example.practica4b.Contrac

interface ContracRectangulo {


    interface Modelo
    {
        fun area(altura: Float,base:Float): Float
        fun perimetro(altura: Float,base: Float): Float
        fun tipo(altura: Float,base: Float): String
        fun valida(altura: Float,base: Float,): Boolean
    }
    interface Vista
    {
        fun showArea(area:Float)
        fun showPerimetro(perimetro: Float)
        fun showTipo(tipo: String)
        fun showError(msg: String)
    }

    interface Presentador
    {
        fun area(altura: Float,base:Float)
        fun perimetro(altura: Float,base: Float)
        fun tipo(altura: Float,base: Float)
    }

}