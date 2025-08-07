package Hilos.logica.Ejericio6;

public class Hilo2_6  extends Thread{
    public void run (){
        for(int i =1; i<=1000; i++){

            Contador_6.aumentar();
        }


    }
}
