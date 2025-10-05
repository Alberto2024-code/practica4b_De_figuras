package com.example.practica4b.Presentador
import com.example.practica4b.Contrac.ContracRectangulo
import  com.example.practica4b.Modelo.RectanguloModelo
class RectanguloPresentador( private val vista :ContracRectangulo.Vista): ContracRectangulo.Presentador
{
    private  val modelo: ContracRectangulo.Modelo= RectanguloModelo();

    override fun area(altura: Float,base:Float)
    {
        if(modelo.valida(altura,base)==true)
        {
            val a=modelo.area(altura,base );
            vista.showArea(a);
        }else{
            vista.showError("datos invalidos intenta de nuevo")
        }

    }
    override fun perimetro(altura: Float,base: Float)
    {
        if(modelo.valida(altura,base)==true)
        {
            val p = modelo.perimetro(altura,base);
            vista.showPerimetro(p);
        }else {
            vista.showError("datos no validos intenta de nuevo ")
        }

    }
    override  fun tipo(altura: Float,base: Float)
    {
        if(modelo.valida(altura,base)==true)
        {
            val t = modelo.tipo(altura,base);
            vista.showTipo(t);
        }
        else{
            vista.showError("no se encontro el tipo");
        }
    }
}