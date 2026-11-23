public class Main{
    public static void main(String[] args) throws InterruptedException{
        System.out.println(
          "CASO 1: MISMO OBJETO -> UN MONITOR COMPARTIDO (TAREA)"
        );

        Tarea tarecompartida = new Tarea("Tarea compartida");

        Thread trabajador1 = new Thread(new Trabajador("Trabajador 1", tarecompartida));
        Thread trabajador2 = new Thread(new Trabajador("Trabajador 2", tarecompartida));

        trabajador1.start();
        trabajador2.start();

        trabajador1.join();
        trabajador2.join();

        System.out.println(
                "CASO 2: METODO ESTATICO, MONITOR TB COMPARTIDO, PERO EN ESTE CASO ES ESTATICO"
        );

        Thread trabajador3 = new Thread(new TrabajadorEstatico());
        Thread trabajador4 = new Thread(new TrabajadorEstatico());

        trabajador3.start();
        trabajador4.start();

        trabajador3.join();
        trabajador4.join();
    }
}
