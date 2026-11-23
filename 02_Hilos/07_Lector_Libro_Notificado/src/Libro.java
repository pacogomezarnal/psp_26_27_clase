public class Libro {
    //Propiedades
    String titulo;
    boolean completado;

    public Libro (String titulo){
        this.titulo=titulo;
    }

    //GETTER & SETTER
    public boolean isCompletado() {
        return completado;
    }

    public void setCompletado(boolean completado) {
        this.completado = completado;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }


}
