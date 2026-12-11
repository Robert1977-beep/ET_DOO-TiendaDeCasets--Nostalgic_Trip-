package com.nostalgictrip.controller;

import com.nostalgictrip.model.Album;
import com.nostalgictrip.model.Cassette;
import com.nostalgictrip.model.EdicionColeccion;
import com.nostalgictrip.model.Recopilatorio;
import com.nostalgictrip.repository.CassetteRepository;

import java.util.List;

public class CassetteController {

    private final CassetteRepository repository;
    private String ultimoMensaje;

    public CassetteController() {
        this.repository = new CassetteRepository();
    }

    public CassetteController(CassetteRepository repository) {
        this.repository = repository;
    }

    public String getUltimoMensaje() {
        return ultimoMensaje;
    }

    public List<Cassette> obtenerCassettes() {
        return repository.listarTodos();
    }

    public boolean registrarAlbum(String codigo, String titulo, String artista,
                                  String anioTxt, String duracionTxt, String diasTxt,
                                  String tarifaTxt, String estado,
                                  String genero, String pistasTxt) {
        if (esVacio(codigo) || esVacio(titulo) || esVacio(artista) || esVacio(estado) || esVacio(genero)) {
            ultimoMensaje = "Completa todos los campos obligatorios del álbum.";
            return false;
        }

        try {
            int anio = Integer.parseInt(anioTxt.trim());
            int duracion = Integer.parseInt(duracionTxt.trim());
            int dias = Integer.parseInt(diasTxt.trim());
            double tarifa = Double.parseDouble(tarifaTxt.trim());
            int pistas = Integer.parseInt(pistasTxt.trim());

            if (anio <= 0 || duracion <= 0 || dias <= 0 || tarifa <= 0 || pistas <= 0) {
                ultimoMensaje = "Año, duración, días, tarifa y pistas deben ser mayores que cero.";
                return false;
            }

            Cassette album = new Album(
                codigo.trim(), titulo.trim(), artista.trim(),
                anio, duracion, dias, tarifa, estado.trim(),
                genero.trim(), pistas
            );

            boolean guardado = repository.guardar(album);
            ultimoMensaje = guardado ? "Álbum guardado correctamente." : "No se pudo guardar el álbum.";
            return guardado;
        } catch (NumberFormatException e) {
            ultimoMensaje = "Revisa los campos numéricos: ingresaste texto donde va un número.";
            return false;
        } catch (Exception e) {
            ultimoMensaje = "Error al registrar álbum: " + e.getMessage();
            return false;
        }
    }

    public boolean registrarRecopilatorio(String codigo, String titulo, String artista,
                                          String anioTxt, String duracionTxt, String diasTxt,
                                          String tarifaTxt, String estado,
                                          String cantidadArtistasTxt, String decada) {
        if (esVacio(codigo) || esVacio(titulo) || esVacio(artista) || esVacio(estado) || esVacio(decada)) {
            ultimoMensaje = "Completa todos los campos obligatorios del recopilatorio.";
            return false;
        }

        try {
            int anio = Integer.parseInt(anioTxt.trim());
            int duracion = Integer.parseInt(duracionTxt.trim());
            int dias = Integer.parseInt(diasTxt.trim());
            double tarifa = Double.parseDouble(tarifaTxt.trim());
            int artistas = Integer.parseInt(cantidadArtistasTxt.trim());

            if (anio <= 0 || duracion <= 0 || dias <= 0 || tarifa <= 0 || artistas <= 0) {
                ultimoMensaje = "Año, duración, días, tarifa y cantidad de artistas deben ser mayores que cero.";
                return false;
            }

            Cassette rec = new Recopilatorio(
                codigo.trim(), titulo.trim(), artista.trim(),
                anio, duracion, dias, tarifa, estado.trim(),
                artistas, decada.trim()
            );

            boolean guardado = repository.guardar(rec);
            ultimoMensaje = guardado ? "Recopilatorio guardado correctamente." : "No se pudo guardar el recopilatorio.";
            return guardado;
        } catch (NumberFormatException e) {
            ultimoMensaje = "Revisa los campos numéricos del recopilatorio.";
            return false;
        } catch (Exception e) {
            ultimoMensaje = "Error al registrar recopilatorio: " + e.getMessage();
            return false;
        }
    }

    public boolean registrarEdicionColeccion(String codigo, String titulo, String artista,
                                             String anioTxt, String duracionTxt, String diasTxt,
                                             String tarifaTxt, String estado,
                                             String numeroEdicionTxt, String conservacion) {
        if (esVacio(codigo) || esVacio(titulo) || esVacio(artista) || esVacio(estado) || esVacio(conservacion)) {
            ultimoMensaje = "Completa todos los campos obligatorios de la edición de colección.";
            return false;
        }

        try {
            int anio = Integer.parseInt(anioTxt.trim());
            int duracion = Integer.parseInt(duracionTxt.trim());
            int dias = Integer.parseInt(diasTxt.trim());
            double tarifa = Double.parseDouble(tarifaTxt.trim());
            int numEdicion = Integer.parseInt(numeroEdicionTxt.trim());

            if (anio <= 0 || duracion <= 0 || dias <= 0 || tarifa <= 0 || numEdicion <= 0) {
                ultimoMensaje = "Año, duración, días, tarifa y número de edición deben ser mayores que cero.";
                return false;
            }

            Cassette ed = new EdicionColeccion(
                codigo.trim(), titulo.trim(), artista.trim(),
                anio, duracion, dias, tarifa, estado.trim(),
                numEdicion, conservacion.trim()
            );

            boolean guardado = repository.guardar(ed);
            ultimoMensaje = guardado ? "Edición de colección guardada correctamente." : "No se pudo guardar la edición.";
            return guardado;
        } catch (NumberFormatException e) {
            ultimoMensaje = "Revisa los campos numéricos de la edición de colección.";
            return false;
        } catch (Exception e) {
            ultimoMensaje = "Error al registrar edición de colección: " + e.getMessage();
            return false;
        }
    }

    public boolean actualizarCassette(Cassette cassette) {
        if (cassette == null || esVacio(cassette.getCodigo())) {
            ultimoMensaje = "Selecciona un cassette válido para actualizar.";
            return false;
        }
        boolean actualizado = repository.actualizar(cassette);
        ultimoMensaje = actualizado ? "Cassette actualizado correctamente." : "No se pudo actualizar el cassette.";
        return actualizado;
    }

    public boolean eliminarCassette(String codigo) {
        if (esVacio(codigo)) {
            ultimoMensaje = "Selecciona primero un cassette para eliminar.";
            return false;
        }
        boolean eliminado = repository.eliminar(codigo);
        ultimoMensaje = eliminado ? "Cassette eliminado correctamente." : "No se pudo eliminar el cassette.";
        return eliminado;
    }

    public double calcularCostoArriendo(Cassette cassette) {
        if (cassette == null) {
            return 0.0;
        }
        return cassette.calcularCostoArriendo();
    }

    public double calcularMulta(Cassette cassette, String diasAtrasoTxt) {
        if (cassette == null) {
            ultimoMensaje = "Selecciona un cassette para calcular la multa.";
            return 0.0;
        }
        try {
            int diasAtraso = Integer.parseInt(diasAtrasoTxt.trim());
            if (diasAtraso < 0) {
                ultimoMensaje = "Los días de atraso no pueden ser negativos.";
                return 0.0;
            }
            return cassette.calcularMulta(diasAtraso);
        } catch (NumberFormatException e) {
            ultimoMensaje = "Ingresa un número válido de días de atraso.";
            return 0.0;
        }
    }

    private boolean esVacio(String valor) {
        return valor == null || valor.isBlank();
    }
}