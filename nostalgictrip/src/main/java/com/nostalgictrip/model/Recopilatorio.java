package com.nostalgictrip.model;

public class Recopilatorio extends Cassette {
    private int cantidadArtistas;
    private String decada;

    public Recopilatorio(String codigo, String titulo, String artista, int anio,
                         int duracionMin, int diasArriendo, double tarifaDiaria, String estado,
                         int cantidadArtistas, String decada) {
        super(codigo, titulo, artista, anio, duracionMin, diasArriendo, tarifaDiaria, estado);
        this.cantidadArtistas = cantidadArtistas;
        this.decada = decada;
    }

    @Override
    public double calcularCostoArriendo() {
        double extraArtistas = Math.max(0, cantidadArtistas - 5);
        return getDiasArriendo() * (getTarifaDiaria() + 100.0 + extraArtistas);
    }

    @Override
    public double calcularMulta(int diasAtraso) {
        return diasAtraso > 0 ? diasAtraso * 600.0 : 0.0;
    }

    public int getCantidadArtistas() {
        return cantidadArtistas;
    }

    public void setCantidadArtistas(int cantidadArtistas) {
        this.cantidadArtistas = cantidadArtistas;
    }

    public String getDecada() {
        return decada;
    }

    public void setDecada(String decada) {
        this.decada = decada;
    }
}