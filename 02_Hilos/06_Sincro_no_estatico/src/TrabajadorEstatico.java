public class TrabajadorEstatico implements Runnable{

    @Override
    public void run() {
        System.out.println(">>> Comienza a trabajar "
                + Thread.currentThread().getName());
        TareaEstatica.ejecutar();
    }
}
