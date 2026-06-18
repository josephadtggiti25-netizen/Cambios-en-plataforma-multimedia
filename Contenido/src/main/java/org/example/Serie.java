package org.example;

public class Serie extends Contenido{
    int numeroTemporadas;

    public Serie() {
    }

    public Serie(String titulo, String genero, double duracion, int numeroTemporadas) {
        super(titulo, genero, duracion);
        this.numeroTemporadas = numeroTemporadas;
    }

    public int getNumeroTemporadas() {
        return numeroTemporadas;
    }

    public void setNumeroTemporadas(int numeroTemporadas) {
        this.numeroTemporadas = numeroTemporadas;
    }

    @Override
    public String obtenerTipoContenido() { return "Serie"; }
    @Override
    public int numeroEpisodios() { return numeroTemporadas * 10; }
    @Override
    public String obtenerDatosParticulares() { return "Temporadas: " + numeroTemporadas; }

    @Override
    public String toString() {
        return super.toString()+
                "Temporadas: "+getNumeroTemporadas();
    }
}
