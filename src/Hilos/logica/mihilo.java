package Hilos.logica;

public class mihilo  extends Thread{
    public void run(){
         for(int i=1;i<11;i++) {
             System.out.println("A");
             try {
                 Thread.sleep(150);
             } catch (InterruptedException e) {
             }


         }

    }


}
