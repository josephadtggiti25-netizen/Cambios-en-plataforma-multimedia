package org.example;

public abstract class Contenido {
private String titulo;
private String genero;
private double duracion;

public Contenido(){

}
    public void reproducir() {
        System.out.println("Reproduciendo contenido genérico...");
    }

    public abstract String obtenerTipoContenido();
    public abstract int numeroEpisodios();
    public abstract String obtenerDatosParticulares();

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public double getDuracion() {
        return duracion;
    }

    public void setDuracion(double duracion) {
        this.duracion = duracion;
    }

    public Contenido(String titulo, String genero, double duracion) {
        this.titulo = titulo;
        this.genero = genero;
        this.duracion = duracion;
    }


    @Override
    public String toString() {
        return "Titulo: "+getTitulo()+"\n"+
                "Genero: "+getGenero()+"\n"+
                "Duracion: "+getDuracion()+"\n";

    }
}

