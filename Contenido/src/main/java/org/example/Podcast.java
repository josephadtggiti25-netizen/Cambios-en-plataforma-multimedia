package org.example;

public class Podcast extends Contenido {
    String nombrePresentador;

    public Podcast() {
    }

    public Podcast(String titulo, String genero, double duracion, String nombrePresentador) {
        super(titulo, genero, duracion);
        this.nombrePresentador = nombrePresentador;
    }

    public String getNombrePresentador() {
        return nombrePresentador;
    }

    public void setNombrePresentador(String nombrePresentador) {
        this.nombrePresentador = nombrePresentador;
    }

    @Override
    public String obtenerTipoContenido() { return "Podcast"; }
    @Override
    public int numeroEpisodios() { return 0; }
    @Override
    public String obtenerDatosParticulares() { return "Presentador: " + nombrePresentador; }

    @Override
    public String toString() {
        return super.toString()+
                "Presentador: "+getNombrePresentador();
    }
}
