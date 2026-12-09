package com.nostalgictrip.model;

public class Recopilatorio extends Cassette{
    private int cantidadaArtistas;
    private String decada;

    public Recopilatorio(String codigo, String titulo, String artista, int anio,
                         int duracionMin, int diasArriendo, double tarifaDiaria, String estado,
                         int cantidadaArtistas, String decada) {
        super(codigo, titulo, artista, anio, duracionMin, diasArriendo, tarifaDiaria, estado);
        this.cantidadaArtistas = cantidadaArtistas;
        this.decada = decada;
    }

    @Override
    public double calcularCostoArriendo(){
        double extraArtistas = Math.max(0, cantidadaArtistas - 5);
        return getDiasArriendo() * (getTarifaDiaria() + 100.0 + extraArtistas);
    }

    @Override
    public double calcularMulta(int diasAtraso) {
        return diasAtraso > 0 ? diasAtraso * 600.0 : 0.0;
    }

    public int getCantidadaArtistas() { return cantidadaArtistas; }
    public void setCantidadaArtistas(int cantidadaArtistas) { this.cantidadaArtistas = cantidadaArtistas; }
    
    public String getDecada() { return decada; }
    public void setDecada(String decada) { this.decada = decada; }


}
