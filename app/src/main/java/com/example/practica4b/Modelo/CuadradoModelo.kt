package com.example.practica4b.Modelo
import com.example.practica4b.Contrac.ContracCuadrado
class CuadradoModelo: ContracCuadrado.Modelo
{
     override fun area(l1:Float,l2:Float,l3:Float,l4:Float): Float
     {
         return l1*l2*l3*l4;
     }
   override fun perimetro(l1:Float,l2:Float,l3:Float,l4:Float): Float
   {
       return l1+l2+l3+l4;
   }
   override fun tipo(l1:Float,l2:Float,l3:Float,l4:Float): String
   {   val perimetro:String;
       if(l1==l2 && l3==l4) perimetro= "es un cueadrado"
       else perimetro="no es un vuadrado";

       return perimetro;
   }
    override fun valida(l1:Float,l2:Float,l3:Float,l4:Float): Boolean
    {
        return l1>0 && l2>0 && l3>0 && l4>0;
    }
}