public class TareaEstatica {

    public static synchronized void ejecutar(){
        String hilo = Thread.currentThread().getName();
        System.out.printf("%s>>> Entra y adquiere el monitor de LA TAREA ESTATICA.%n",hilo);
        try{
            for(int paso=1;paso<=3;paso++){
                System.out.printf("%s>>> trabaja en el paso %d DE LA TAREA ESTATICA%n",hilo, paso);
                Thread.sleep(500);
            }
        }catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }finally {
            System.out.printf("%s>>> SALE y devuelve el monitor.%n",hilo);
        }
    }
}