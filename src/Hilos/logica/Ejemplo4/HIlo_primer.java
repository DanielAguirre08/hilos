package Hilos.logica.Ejemplo4;

public class HIlo_primer extends Thread{

    public void run(){
        for(int j=1;j<11;j++) {

            System.out.println(j);
            try {
                Thread.sleep(1000);
            }catch(InterruptedException e){
                System.out.println("Interrupted");
            }
        }

    }

}
