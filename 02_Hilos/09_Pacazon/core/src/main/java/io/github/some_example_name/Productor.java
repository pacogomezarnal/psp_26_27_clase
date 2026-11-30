package io.github.some_example_name;

public class Productor implements Runnable{
    private final Almacen almacen;

    public Productor(Almacen almacen){
        this.almacen = almacen;
    }

    @Override
    public void run(){

    }
}
