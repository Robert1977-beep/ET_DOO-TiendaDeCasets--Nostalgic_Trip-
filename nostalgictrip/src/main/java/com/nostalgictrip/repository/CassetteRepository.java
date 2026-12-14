package com.nostalgictrip.repository;

import com.nostalgictrip.dao.CassetteDAOOracle;
import com.nostalgictrip.dao.ICassetteDAO;
import com.nostalgictrip.model.Cassette;

import java.sql.SQLException;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

public class CassetteRepository {

    private final ICassetteDAO cassetteDAO;
    private String ultimoError;

    public CassetteRepository() {
        this.cassetteDAO = new CassetteDAOOracle();
    }

    public CassetteRepository(ICassetteDAO cassetteDAO) {
        this.cassetteDAO = cassetteDAO;
    }

    public String getUltimoError() {
        return ultimoError;
    }

    public boolean guardar(Cassette cassette) {
        ultimoError = null;
        if (cassette == null) {
            return false;
        }
        try {
            return cassetteDAO.insertar(cassette);
        } catch (SQLException e) {
            ultimoError = e.getMessage();
            System.out.println("Error al guardar cassette en BD: " + e.getMessage());
            return false;
        }
    }

    public List<Cassette> listarTodos() {
        try {
            return cassetteDAO.listarTodos();
        } catch (SQLException e) {
            System.out.println("Error al listar cassettes desde BD: " + e.getMessage());
            return Collections.emptyList();
        }
    }

    public Optional<Cassette> buscarPorCodigo(String codigo) {
        if (codigo == null || codigo.isBlank()) {
            return Optional.empty();
        }
        try {
            return cassetteDAO.buscarPorCodigo(codigo.trim());
        } catch (SQLException e) {
            System.out.println("Error al buscar cassette por código: " + e.getMessage());
            return Optional.empty();
        }
    }

    public boolean actualizar(Cassette cassette) {
        ultimoError = null;
        if (cassette == null) {
            return false;
        }
        try {
            return cassetteDAO.actualizar(cassette);
        } catch (SQLException e) {
            ultimoError = e.getMessage();
            System.out.println("Error al actualizar cassette en BD: " + e.getMessage());
            return false;
        }
    }

    public boolean eliminar(String codigo) {
        if (codigo == null || codigo.isBlank()) {
            return false;
        }
        try {
            return cassetteDAO.eliminar(codigo.trim());
        } catch (SQLException e) {
            System.out.println("Error al eliminar cassette de BD: " + e.getMessage());
            return false;
        }
    }
}