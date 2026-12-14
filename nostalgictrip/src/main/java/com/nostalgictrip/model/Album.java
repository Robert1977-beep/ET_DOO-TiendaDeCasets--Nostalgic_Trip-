package com.nostalgictrip.model;

public class Album extends Cassette {
    private String genero;
    private int cantidadPistas;

    public Album(String codigo, String titulo, String artista, int anio,
                 int duracionMin, int diasArriendo, double tarifaDiaria, String estado,
                 String genero, int cantidadPistas) {
        super(codigo, titulo, artista, anio, duracionMin, diasArriendo, tarifaDiaria, estado);
        this.genero = genero;
        this.cantidadPistas = cantidadPistas;
    }

    @Override
    public double calcularCostoArriendo() {
        double extra = cantidadPistas > 12 ? 200.0 : 0.0;
        return getDiasArriendo() * (getTarifaDiaria() + extra);
    }

    public String getGenero() {
     return genero;
    }

    public void setGenero(String genero) { 
        this.genero = genero;
    }

    public int getCantidadPistas() { 
        return cantidadPistas;
    }

    public void setCantidadPistas(int cantidadPistas) { 
        this.cantidadPistas = cantidadPistas; 
    }
}