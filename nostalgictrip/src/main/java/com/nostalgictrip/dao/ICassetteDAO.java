package com.nostalgictrip.dao;

import com.nostalgictrip.model.Cassette;
import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public interface ICassetteDAO {
    boolean insertar(Cassette cassette) throws SQLException;
    Optional<Cassette> buscarPorCodigo(String codigo) throws SQLException;
    List<Cassette> listarTodos() throws SQLException;
    boolean actualizar(Cassette cassette) throws SQLException;
    boolean eliminar(String codigo) throws SQLException;
}