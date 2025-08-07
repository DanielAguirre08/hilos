package Hilos.logica;

public class Mihilo_interfaz implements Runnable{
@Override
    public void run(){
        for(int i=0;i<5;i++) {
            System.out.println("Hola desde el hilo ");
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                System.out.printf("Hubo un error en el hilo ");
            }
        }
    }


}
