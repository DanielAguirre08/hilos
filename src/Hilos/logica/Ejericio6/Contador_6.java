package Hilos.logica.Ejericio6;

public  class  Contador_6 {
    // se utiliza sttaic en si para que ambas utilicen una misma varibal ey no se cree otra asi es compartida
    public static   int  contador = 0;
    public  static synchronized void aumentar(){
        contador++;
    }

}
