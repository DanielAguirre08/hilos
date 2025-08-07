package Hilos;

import Hilos.logica.Ejercicio7.Cuenta;

import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicBoolean;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) throws InterruptedException, ExecutionException {

     /*;
      Thread mihilo = new Thread(new Mihilo_interfaz());
        mihilo.start();
        mihilo hil=new mihilo();
        hil.start();

        Tercer_ejercicio te = new Tercer_ejercicio();
       te.start();
 //4to ejercicio
        HIlo_primer hil= new HIlo_primer();
        Hilo_segundo hil2= new Hilo_segundo();
        hil.start();
        try {
            hil.join();
        }catch(InterruptedException e){
            System.out.printf("error");
        }
        hil2.start();


//EJEMLO5
        Hilo1_5 hilo1_5 = new Hilo1_5();
        Hilo2_5 hilo2_5 = new Hilo2_5();
        hilo1_5.start();
        hilo2_5.start();

        hilo1_5.join();
        hilo2_5.join();

        System.out.printf("Valor final del contador es "+ Contador.contador);
*/

        /*Hilo1_6 hilo1_6 = new Hilo1_6();
        hilo1_6.start();
        Hilo2_6 hilo2_6 = new Hilo2_6();
         hilo2_6.start();

         hilo1_6.join();
         hilo2_6.join();
        System.out.printf("Valor final del contador es "+ Contador_6.contador);



        Cuenta cu = new Cuenta();
        ExecutorService executor = Executors.newFixedThreadPool(2);

        Runnable tarea1 = cu::cuenta;

        Runnable tarea2 = cu::cuenta;

        executor.execute(tarea1);
        executor.execute(tarea2);

        executor.shutdown();
      executor.awaitTermination(5, TimeUnit.SECONDS);
        System.out.printf(cu.getCuenta()+"");
         */
             Cuenta cuenta = new Cuenta();
             AtomicBoolean af= new AtomicBoolean(false);
             ExecutorService executor = Executors.newFixedThreadPool(3);


            Callable <Boolean> tarea = () ->{int a=0;
        while (a<101){
            a=cuenta.random();
        };
                System.out.println("");
                if(!af.get()) {
                    af.set(true);
                }
         return af.get();
            };

Future <Boolean> f1 =executor.submit(tarea);
Future <Boolean> f2 =executor.submit(tarea);
Future <Boolean> f3 =executor.submit(tarea);
if (f1.get()){
    System.out.println("La primera linea gano ");
}else if (f2.get()){
    System.out.println("La segunda linea gano ");
}else {
    System.out.println("La tercera  linea gano ");
}
 executor.shutdown();

    }
}