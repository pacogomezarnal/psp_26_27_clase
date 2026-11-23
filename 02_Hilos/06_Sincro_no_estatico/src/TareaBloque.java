public class TareaBloque {
    //Monitor que lo utilizaremos para el bloqueo
    private final Object monitor = new Object();
    private final String nombre;

    public String getNombre() {
        return nombre;
    }

    TareaBloque(String nombre){
        this.nombre = nombre;
    }

    public void ejecutar(){
        String hilo = Thread.currentThread().getName();
        System.out.printf("%s>>> Entra en %s y adquiere el monitor.%n",hilo, this.nombre);

        synchronized (monitor) {
            try {
                for (int paso = 1; paso <= 3; paso++) {
                    System.out.printf("%s>>> trabaja en %s: paso %d%n", hilo, this.nombre, paso);
                    Thread.sleep(500);
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            } finally {
                System.out.printf("%s>>> SALE de %s y devuelve el monitor.%n", hilo, this.nombre);
            }
        }
    }
}

