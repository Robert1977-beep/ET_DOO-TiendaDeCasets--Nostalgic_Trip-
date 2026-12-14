package com.nostalgictrip.model;

public abstract class Cassette implements Multable {
    private String codigo;
    private String titulo;
    private String artista;
    private int anio;
    private int duracionMin;
    private int diasArriendo;
    private double tarifaDiaria;
    private String estado;

    public Cassette(String codigo, String titulo, String artista, int anio,
                    int duracionMin, int diasArriendo, double tarifaDiaria, String estado) {
        this.codigo = codigo;
        this.titulo = titulo;
        this.artista = artista;
        this.anio = anio;
        this.duracionMin = duracionMin;
        this.diasArriendo = diasArriendo;
        this.tarifaDiaria = tarifaDiaria;
        this.estado = estado;
    }

    public abstract double calcularCostoArriendo();

    public String getCodigo() { 
        return codigo; 
    }
    public void setCodigo(String codigo) { 
        this.codigo = codigo;
    }

    public String getTitulo() { 
        return titulo;
    }
    public void setTitulo(String titulo) { 
        this.titulo = titulo;
    }

    public String getArtista() { 
        return artista;
    }

    public void setArtista(String artista) { 
        this.artista = artista;
    }

    public int getAnio() { 
        return anio;
    }
    public void setAnio(int anio) { 
        this.anio = anio;
    }

    public int getDuracionMin() { 
        return duracionMin;
    }
    public void setDuracionMin(int duracionMin) { 
        this.duracionMin = duracionMin;
    }

    public int getDiasArriendo() { 
        return diasArriendo;
    }
    public void setDiasArriendo(int diasArriendo) { 
        this.diasArriendo = diasArriendo; 
    }

    public double getTarifaDiaria() { 
        return tarifaDiaria;
    }

    public void setTarifaDiaria(double tarifaDiaria) { 
        this.tarifaDiaria = tarifaDiaria;
    }

    public String getEstado() { 
        return estado;
    }

    public void setEstado(String estado) { this.estado = estado; }

    private String rutCliente;

    public String getRutCliente() {
        return rutCliente;
    }

    public void setRutCliente(String rutCliente) {
        this.rutCliente = rutCliente;
    }
}
