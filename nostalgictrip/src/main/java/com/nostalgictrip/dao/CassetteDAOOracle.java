package com.nostalgictrip.dao;

import com.nostalgictrip.database.ConexionDB;
import com.nostalgictrip.model.Album;
import com.nostalgictrip.model.Cassette;
import com.nostalgictrip.model.EdicionColeccion;
import com.nostalgictrip.model.Recopilatorio;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class CassetteDAOOracle implements ICassetteDAO {

    @Override
    public boolean insertar(Cassette c) throws SQLException {
        String sql = "INSERT INTO CASSETTE (CODIGO, TITULO, ARTISTA, ANIO, DURACION_MIN, DIAS_ARRIENDO, " +
                     "TARIFA_DIARIA, ESTADO, TIPO_CASSETTE, GENERO, CANTIDAD_PISTAS, CANTIDAD_ARTISTAS, DECADA, " +
                     "NUMERO_EDICION, CONSERVACION) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = ConexionDB.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, c.getCodigo());
            ps.setString(2, c.getTitulo());
            ps.setString(3, c.getArtista());
            ps.setInt(4, c.getAnio());
            ps.setInt(5, c.getDuracionMin());
            ps.setInt(6, c.getDiasArriendo());
            ps.setDouble(7, c.getTarifaDiaria());
            ps.setString(8, c.getEstado());

            ps.setNull(10, Types.VARCHAR);
            ps.setNull(11, Types.INTEGER);
            ps.setNull(12, Types.INTEGER);
            ps.setNull(13, Types.VARCHAR);
            ps.setNull(14, Types.INTEGER);
            ps.setNull(15, Types.VARCHAR);

            if (c instanceof Album) {
                Album a = (Album) c;
                ps.setString(9, "Album");
                ps.setString(10, a.getGenero());
                ps.setInt(11, a.getCantidadPistas());
            } else if (c instanceof Recopilatorio) {
                Recopilatorio r = (Recopilatorio) c;
                ps.setString(9, "Recopilatorio");
                ps.setInt(12, r.getCantidadArtistas());
                ps.setString(13, r.getDecada());
            } else if (c instanceof EdicionColeccion) {
                EdicionColeccion e = (EdicionColeccion) c;
                ps.setString(9, "EdicionColeccion");
                ps.setInt(14, e.getNumeroEdicion());
                ps.setString(15, e.getConservacion());
            }

            return ps.executeUpdate() > 0;
        }
    }

    @Override
    public List<Cassette> listarTodos() throws SQLException {
        List<Cassette> lista = new ArrayList<>();
        String sql = "SELECT * FROM CASSETTE";

        try (Connection conn = ConexionDB.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                String tipo = rs.getString("TIPO_CASSETTE");
                Cassette c = null;

                if ("Album".equalsIgnoreCase(tipo)) {
                    c = new Album(
                        rs.getString("CODIGO"), rs.getString("TITULO"), rs.getString("ARTISTA"),
                        rs.getInt("ANIO"), rs.getInt("DURACION_MIN"), rs.getInt("DIAS_ARRIENDO"),
                        rs.getDouble("TARIFA_DIARIA"), rs.getString("ESTADO"),
                        rs.getString("GENERO"), rs.getInt("CANTIDAD_PISTAS")
                    );
                } else if ("Recopilatorio".equalsIgnoreCase(tipo)) {
                    c = new Recopilatorio(
                        rs.getString("CODIGO"), rs.getString("TITULO"), rs.getString("ARTISTA"),
                        rs.getInt("ANIO"), rs.getInt("DURACION_MIN"), rs.getInt("DIAS_ARRIENDO"),
                        rs.getDouble("TARIFA_DIARIA"), rs.getString("ESTADO"),
                        rs.getInt("CANTIDAD_ARTISTAS"), rs.getString("DECADA")
                    );
                } else if ("EdicionColeccion".equalsIgnoreCase(tipo)) {
                    c = new EdicionColeccion(
                        rs.getString("CODIGO"), rs.getString("TITULO"), rs.getString("ARTISTA"),
                        rs.getInt("ANIO"), rs.getInt("DURACION_MIN"), rs.getInt("DIAS_ARRIENDO"),
                        rs.getDouble("TARIFA_DIARIA"), rs.getString("ESTADO"),
                        rs.getInt("NUMERO_EDICION"), rs.getString("CONSERVACION")
                    );
                }

                if (c != null) {
                    lista.add(c);
                }
            }
        }
        return lista;
    }

    @Override
    public boolean eliminar(String codigo) throws SQLException {
        String sql = "DELETE FROM CASSETTE WHERE CODIGO = ?";

        try (Connection conn = ConexionDB.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, codigo);
            return ps.executeUpdate() > 0;
        }
    }

    @Override
    public Optional<Cassette> buscarPorCodigo(String codigo) throws SQLException {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'buscarPorCodigo'");
    }

    @Override
    public boolean actualizar(Cassette c) throws SQLException {
        String sql ="UPDATE CASSETTE SET TITULO = ?, ARTISTA = ?, ANIO = ?, DURACION_MIN = ?, " +
                 "DIAS_ARRIENDO = ?, TARIFA_DIARIA = ?, ESTADO = ?, TIPO_CASSETTE = ?, " +
                 "GENERO = ?, CANTIDAD_PISTAS = ?, CANTIDAD_ARTISTAS = ?, DECADA = ?, " +
                 "NUMERO_EDICION = ?, CONSERVACION = ? WHERE CODIGO = ?";

    try (Connection conn = ConexionDB.obtenerConexion();
         PreparedStatement ps = conn.prepareStatement(sql)) {

        ps.setString(1, c.getTitulo());
        ps.setString(2, c.getArtista());
        ps.setInt(3, c.getAnio());
        ps.setInt(4, c.getDuracionMin());
        ps.setInt(5, c.getDiasArriendo());
        ps.setDouble(6, c.getTarifaDiaria());
        ps.setString(7, c.getEstado());

        ps.setNull(9, Types.VARCHAR);
        ps.setNull(10, Types.INTEGER);
        ps.setNull(11, Types.INTEGER);
        ps.setNull(12, Types.VARCHAR);
        ps.setNull(13, Types.INTEGER);
        ps.setNull(14, Types.VARCHAR);

        if (c instanceof Album a) {
            ps.setString(8, "Album");
            ps.setString(9, a.getGenero());
            ps.setInt(10, a.getCantidadPistas());
        } else if (c instanceof Recopilatorio r) {
            ps.setString(8, "Recopilatorio");
            ps.setInt(11, r.getCantidadArtistas());
            ps.setString(12, r.getDecada());
        } else if (c instanceof EdicionColeccion e) {
            ps.setString(8, "EdicionColeccion");
            ps.setInt(13, e.getNumeroEdicion());
            ps.setString(14, e.getConservacion());
        }

        ps.setString(15, c.getCodigo());

        return ps.executeUpdate() > 0;
    }
    }
}