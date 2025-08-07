package Hilos.logica.Ejericio6;

import Hilos.logica.Ejercicio5.Contador;

public class Hilo1_6 extends Thread {

     public void run(){
         for(int i =1; i<=1000; i++) {
             Contador_6.aumentar();
         }
     }



}
