package com.nostalgictrip.controller;

import com.nostalgictrip.model.Album;
import com.nostalgictrip.model.Cassette;
import com.nostalgictrip.model.EdicionColeccion;
import com.nostalgictrip.model.Recopilatorio;
import com.nostalgictrip.repository.CassetteRepository;

import java.util.List;

public class CassetteController {

    private final CassetteRepository repository;
    private static final java.util.regex.Pattern Patron_codigo = java.util.regex.Pattern.compile("^CAS-\\d{3}$");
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
                                  String genero, String pistasTxt, String rutCliente) {
        if (esVacio(codigo) || esVacio(titulo) || esVacio(artista) || esVacio(estado) || esVacio(genero)) {
            ultimoMensaje = "Completa todos los campos obligatorios del álbum.";
            return false;
        }
        if(!codigoValido(codigo)){
            ultimoMensaje = "El codigo debe tener CAS-### (ej: CAS-001)";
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
            if(pistas < 4 || pistas > 40) {
                ultimoMensaje = "La cantidad debe ser entre 4 y 40.";
                return false;
            }

            Cassette album = new Album(
                codigo.trim().toUpperCase(), titulo.trim(), artista.trim(),
                anio, duracion, dias, tarifa, estado.trim(),
                genero.trim(), pistas
            );
            if (!esVacio(rutCliente)) {
                album.setRutCliente(rutCliente.trim());
            }else{
                album.setRutCliente(null);
            }

            boolean guardado = repository.guardar(album);
            if (guardado) {
                ultimoMensaje = "Álbum guardado correctamente.";
            } else {
                ultimoMensaje = repository.getUltimoError() != null ? repository.getUltimoError() : "No se pudo guardar el álbum.";
            }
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
                                          String cantidadArtistasTxt, String decada, String rutCliente) {
        if (esVacio(codigo) || esVacio(titulo) || esVacio(artista) || esVacio(estado) || esVacio(decada)) {
            ultimoMensaje = "Completa todos los campos obligatorios del recopilatorio.";
            return false;
        }
        if(!codigoValido(codigo)){
            ultimoMensaje = "El codigo debe tener CAS-### (ej: CAS-001)";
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
            if(artistas < 2 || artistas > 20){
                ultimoMensaje = "La cantidad de artistas debe estar entre 2 y 20";
                return false;
            }

            Cassette rec = new Recopilatorio(
                codigo.trim().toUpperCase(), titulo.trim(), artista.trim(),
                anio, duracion, dias, tarifa, estado.trim(),
                artistas, decada.trim()
            );
            if (!esVacio(rutCliente)) {
                rec.setRutCliente(rutCliente.trim());
            }else{
                rec.setRutCliente(null);
            }
            
            boolean guardado = repository.guardar(rec); 
            if (guardado) {
                ultimoMensaje = "Recopilatorio guardado correctamente."; 
            } else {
                ultimoMensaje = repository.getUltimoError() != null
                        ? repository.getUltimoError()
                        : "No se pudo guardar el recopilatorio."; 
            }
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
                                             String numeroEdicionTxt, String conservacion, String rutCliente) {
        if (esVacio(codigo) || esVacio(titulo) || esVacio(artista) || esVacio(estado) || esVacio(conservacion)) {
            ultimoMensaje = "Completa todos los campos obligatorios de la edición de colección.";
            return false;
        }
        if(!codigoValido(codigo)){
            ultimoMensaje = "El codigo debe tener CAS-### (ej: CAS-001)";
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
            if(numEdicion < 1 || numEdicion > 500){
                ultimoMensaje = "El numero de edicion debe ser entre 1 y 500";
                return false;
            }

            Cassette ed = new EdicionColeccion(
                codigo.trim().toUpperCase(), titulo.trim(), artista.trim(),
                anio, duracion, dias, tarifa, estado.trim(),
                numEdicion, conservacion.trim()
            );
            if (!esVacio(rutCliente)) {
                ed.setRutCliente(rutCliente.trim());
            }else{
                ed.setRutCliente(null);
            }

            boolean guardado = repository.guardar(ed); 
            if (guardado) {
                ultimoMensaje = "Edicion guardada correctamente."; 
            } else {
                ultimoMensaje = repository.getUltimoError() != null
                        ? repository.getUltimoError()
                        : "No se pudo guardar la edicion."; 
            }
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
        if(!codigoValido(cassette.getCodigo())){
            ultimoMensaje = "El codigo debe tener CAS-### (ej: CAS-001)";
            return false;
        }
        cassette.setCodigo(cassette.getCodigo().trim().toUpperCase());
        boolean actualizado = repository.actualizar(cassette);
        if (actualizado) {
            ultimoMensaje = "Cassette actualizado correctamente.";
        } else {
            ultimoMensaje = repository.getUltimoError() != null
                    ? repository.getUltimoError()
                    : "No se pudo actualizar el cassette.";
        }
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

    private boolean codigoValido(String codigo){
        return codigo != null && Patron_codigo.matcher(codigo.trim().toUpperCase()).matches();
    }
}
