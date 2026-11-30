package io.github.some_example_name;

import java.util.Queue;

public class Logistica implements Runnable{
    private final Almacen almacen;
    private final Queue<Boolean> avisosPaquetes;

    public Logistica(Almacen almacen, Queue<Boolean> avisosPaquetes){
        this.almacen = almacen;
        this.avisosPaquetes = avisosPaquetes;
    }

    @Override
    public void run(){
        try{
            while(!Thread.currentThread().isInterrupted()) {
                Thread.sleep(2500);
                almacen.servir();
                //AVISAR AL JUEGO QUE HAY UN PAQUETE
                avisosPaquetes.offer(Boolean.TRUE);
            }
        }catch (InterruptedException e){
            Thread.currentThread().interrupt();
        }
    }
}
