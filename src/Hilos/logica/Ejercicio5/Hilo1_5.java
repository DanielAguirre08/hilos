package Hilos.logica.Ejercicio5;

public class Hilo1_5 extends Thread {
    public void run( ) {
        for (int i = 1; i <= 1000; i++) {
            Contador.contador++;
        }
    }

}
