package com.nostalgictrip.model;

public class EdicionColeccion extends Cassette {
    private int numeroEdicion;
    private String conservacion;

    public EdicionColeccion(String codigo, String titulo, String artista, int anio,
                            int duracionMin, int diasArriendo, double tarifaDiaria, String estado,
                            int numeroEdicion, String conservacion) {
        super(codigo, titulo, artista, anio, duracionMin, diasArriendo, tarifaDiaria, estado);
        this.numeroEdicion = numeroEdicion;
        this.conservacion = conservacion;
    }

    @Override
    public double calcularCostoArriendo() {
        double extraEdicion = numeroEdicion < 50 ? 2000.0 : 0.0;
        return (getDiasArriendo() * (getTarifaDiaria() + extraEdicion)) + 10000.0;
    }

    @Override
    public double calcularMulta(int diasAtraso) {
        return diasAtraso > 0 ? diasAtraso * 1500.0 : 0.0;
    }

    public int getNumeroEdicion() {
         return numeroEdicion;
    }

    public void setNumeroEdicion(int numeroEdicion) {
         this.numeroEdicion = numeroEdicion; 
    }

    public String getConservacion() { 
        return conservacion; 
    }

    public void setConservacion(String conservacion) { 
        this.conservacion = conservacion; 
    }
}