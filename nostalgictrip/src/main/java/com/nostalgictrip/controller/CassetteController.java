package com.nostalgictrip.controller;

import java.sql.SQLException;
import java.util.List;

import com.nostalgictrip.dao.ICassetteDAO;
import com.nostalgictrip.model.Album;
import com.nostalgictrip.model.Cassette;
import com.nostalgictrip.model.Cliente;
import com.nostalgictrip.model.EdicionColeccion;
import com.nostalgictrip.model.Recopilatorio;

public class CassetteController {
    private final ICassetteDAO cassetteDAO;

    public CassetteController(ICassetteDAO cassetteDAO){
        this.cassetteDAO = cassetteDAO;
    }

    public boolean registrarCassette(Cassette c) throws SQLException{
        if (c == null || 
            c.getCodigo() == null || c.getCodigo().isBlank() || 
            c.getTitulo() == null || c.getTitulo().isBlank() || 
            c.getArtista() == null || c.getArtista().isBlank() || 
            c.getTarifaDiaria() <= 0){
            return false;
        }
        if(c instanceof Album a && a.getCantidadPistas() <= 0){
            return false;
        }
        if(c instanceof Recopilatorio r && r.getCantidadArtistas() <=0){
            return false;
        }
        if(c instanceof EdicionColeccion e && e.getNumeroEdicion() <= 0){
            return false;
        }
        return cassetteDAO.insertar(c);
         
        
    }

    public List<Cassette> listarCassettes() throws SQLException{
        return cassetteDAO.listarTodos();
    }

    public boolean eliminarCassette(String codigo) throws SQLException{
        if(codigo == null || codigo.isBlank()){
            return false;
        }
        return cassetteDAO.eliminar(codigo.trim());
    }

    public boolean arrendarCassette(Cliente cliente, Cassette cassette, int dias) {
        if(cliente == null || cassette == null || dias <=0){
            return false;
        }
        if(!cliente.puedeArrendar()){
            return false;
        }
        if("ARRENDADO".equalsIgnoreCase(cassette.getEstado())){
            return false;
        }
        cassette.setDiasArriendo(dias);
        cassette.setEstado("ARRENDADO");
        return cliente.agregarArriendo(cassette);
    }

    public double devolverCassette(Cliente cliente, Cassette cassette, int diasAtraso){
        if(cliente ==null || cassette == null){
            return 0.0;
        }
        cliente.devolverCassette(cassette);
        cassette.setEstado("DISPONIBLE");
        cassette.setDiasArriendo(0);
        if(diasAtraso <= 0){
            return 0.0;
        }
        return cassette.calcularMulta(diasAtraso);
    }

    public double calcularCostoArriendo(Cassette cassette, int dias){
        if(cassette == null || dias <= 0){
            return 0.0;
        }
        cassette.setDiasArriendo(dias);
        return cassette.calcularCostoArriendo();
    }
}
    

