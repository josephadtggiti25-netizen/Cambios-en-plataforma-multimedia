package org.example;

public class Pelicula extends Contenido{
    String director;

    public Pelicula(){

    }

    public Pelicula(String titulo, String genero, double duracion, String director) {
        super(titulo, genero, duracion);
        this.director = director;
    }

    public String getDirector() {
        return director;
    }

    public void setDirector(String director) {
        this.director = director;
    }

    @Override
    public String obtenerTipoContenido() { return "Película"; }
    @Override
    public int numeroEpisodios() { return 0; }
    @Override
    public String obtenerDatosParticulares() { return "Director: " + director; }

    @Override
    public String toString() {
        return super.toString()+
                "Director: "+getDirector();
    }
}
