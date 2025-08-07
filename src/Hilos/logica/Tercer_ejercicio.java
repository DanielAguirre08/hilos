package Hilos.logica;

import java.util.TreeMap;

public class Tercer_ejercicio extends Thread {
     public void run(){
         for(int i=1;i<11;i++) {

             System.out.println("B");
///  pala asu mare
             try {
                 Thread.sleep(100);
             }catch (InterruptedException e){
                 System.out.printf("Hilo interrumpido");

             }

         }


     }


}
