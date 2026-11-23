public class Trabajador implements Runnable{
    private final Tarea tarea;
    private final String nombre;

    public Trabajador(String nombre, Tarea tarea){
        this.tarea = tarea;
        this.nombre = nombre;
    }
    @Override
    public void run() {
        System.out.println(this.nombre + ">>> Comienza a trabajar e intenta ejecutar la tarea "
                + tarea.getNombre());
        tarea.ejecutar();
    }
}
