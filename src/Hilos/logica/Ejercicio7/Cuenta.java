package Hilos.logica.Ejercicio7;

import java.util.concurrent.ThreadLocalRandom;

public class Cuenta {
     public  int cuenta =0;

     public   int random (){
        int numero = ThreadLocalRandom.current().nextInt(1,101);
         System.out.printf(numero+",");
        return  numero+= numero;

    }


}
