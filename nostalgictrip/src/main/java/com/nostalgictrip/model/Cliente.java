package com.nostalgictrip.model;

import java.util.ArrayList;
import java.util.List;

public class Cliente {
    private String rut;
    private String nombre;
    private String apellido;
    private String telefono;
    private String correo;
    private List<Cassette> arriendosActivos;

    public Cliente() {
        this.arriendosActivos = new ArrayList<>();
    }

    public Cliente(String rut, String nombre, String apellido, String telefono, String correo) {
        this.rut = rut;
        this.nombre = nombre;
        this.apellido = apellido;
        this.telefono = telefono;
        this.correo = correo;
        this.arriendosActivos = new ArrayList<>();
    }

    public boolean puedeArrendar() {
        return arriendosActivos.size() < 3;
    }

    public boolean agregarArriendo(Cassette cassette) {
        if (cassette == null || !puedeArrendar()) {
            return false;
        }
        return arriendosActivos.add(cassette);
    }

    public boolean devolverCassette(Cassette cassette) {
        return arriendosActivos.remove(cassette);
    }

    public String getRut() {
     return rut; 
    }

    public void setRut(String rut) { 
        this.rut = rut; 
    }

    public String getNombre() { 
        return nombre; 
    }


    public void setNombre(String nombre) { 
        this.nombre = nombre; 
    }

    public String getApellido(){
        return apellido;
    }

    public void setApellido(String apellido){
        this.apellido = apellido;
    }

    public String getTelefono() {
         return telefono;
    }
    public void setTelefono(String telefono) { 
        this.telefono = telefono;
    }

    public String getCorreo() { 
        return correo; 
    }

    public void setCorreo(String correo) { 
        this.correo = correo; 
    }

    public List<Cassette> getArriendosActivos() { 
        return arriendosActivos; 
    }

    public void setArriendosActivos(List<Cassette> arriendosActivos) {
        this.arriendosActivos = arriendosActivos != null ? arriendosActivos : new ArrayList<>();
    }
}