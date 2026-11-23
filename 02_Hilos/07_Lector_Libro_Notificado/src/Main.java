public class Main{
    public static void main(){
        Libro libro= new Libro("1984");
        Lector paco=new Lector(libro);
        Lector noelia=new Lector(libro);

        //Generamos los hilos
        Thread pacoHilo= new Thread(paco,"Paco");
        Thread noeliaHilo= new Thread(noelia,"Noelia");

        pacoHilo.start();
        noeliaHilo .start();

        try {
            Thread.sleep(3000);
        } catch (InterruptedException e){
            e.printStackTrace();
        }

        //El escritor comienza a escribir
        Escritor escritor= new Escritor(libro);
        Thread escritorHilo = new Thread(escritor);
        escritorHilo.start();

        try {
            Thread.sleep(4000);
        } catch (InterruptedException e){
            e.printStackTrace();
        }

        //Otro lector quiere leer el libro
        Lector juan=new Lector(libro);
        Thread juanHilo= new Thread(juan,"Juan");
        juanHilo.start();
    }
}
