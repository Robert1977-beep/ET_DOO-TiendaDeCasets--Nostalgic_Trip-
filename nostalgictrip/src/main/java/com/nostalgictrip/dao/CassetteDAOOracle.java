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
        String estado = c.getEstado() != null ? c.getEstado().trim() : "";
        String rutLimpio = (c.getRutCliente() == null || c.getRutCliente().isBlank())
                ? null
                : c.getRutCliente().trim();
        boolean esActivo = "Reserva".equalsIgnoreCase(estado) || "Arrendado".equalsIgnoreCase(estado);

        if (esActivo && rutLimpio != null) {
            String sqlC = "SELECT COUNT(*) FROM CASSETTE " +
                          "WHERE RUT_CLIENTE = ? AND UPPER(ESTADO) IN ('RESERVA', 'ARRENDADO')";
            try (Connection connC = ConexionDB.obtenerConexion();
                 PreparedStatement psC = connC.prepareStatement(sqlC)) {
                psC.setString(1, rutLimpio);
                try (ResultSet rs = psC.executeQuery()) {
                    if (rs.next() && rs.getInt(1) >= 3) {
                        throw new SQLException("El cliente alcanzó el límite máximo de 3 arriendos activos.");
                    }
                }
            }
        }

        String sql = "INSERT INTO CASSETTE (CODIGO, TITULO, ARTISTA, ANIO, DURACION_MIN, DIAS_ARRIENDO, " +
                     "TARIFA_DIARIA, ESTADO, TIPO_CASSETTE, GENERO, CANTIDAD_PISTAS, CANTIDAD_ARTISTAS, DECADA, " +
                     "NUMERO_EDICION, CONSERVACION, RUT_CLIENTE) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = ConexionDB.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, c.getCodigo());
            ps.setString(2, c.getTitulo());
            ps.setString(3, c.getArtista());
            ps.setInt(4, c.getAnio());
            ps.setInt(5, c.getDuracionMin());
            ps.setInt(6, c.getDiasArriendo());
            ps.setDouble(7, c.getTarifaDiaria());
            ps.setString(8, estado.isEmpty() ? c.getEstado() : estado);

            ps.setNull(10, Types.VARCHAR);
            ps.setNull(11, Types.INTEGER);
            ps.setNull(12, Types.INTEGER);
            ps.setNull(13, Types.VARCHAR);
            ps.setNull(14, Types.INTEGER);
            ps.setNull(15, Types.VARCHAR);

            if (c instanceof Album a) {
                ps.setString(9, "Album");
                ps.setString(10, a.getGenero());
                ps.setInt(11, a.getCantidadPistas());
            } else if (c instanceof Recopilatorio r) {
                ps.setString(9, "Recopilatorio");
                ps.setInt(12, r.getCantidadArtistas());
                ps.setString(13, r.getDecada());
            } else if (c instanceof EdicionColeccion e) {
                ps.setString(9, "EdicionColeccion");
                ps.setInt(14, e.getNumeroEdicion());
                ps.setString(15, e.getConservacion());
            }

            ps.setString(16, rutLimpio);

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
                    c.setRutCliente(rs.getString("RUT_CLIENTE"));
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
        String sql = "SELECT * FROM CASSETTE WHERE CODIGO = ?";

        try (Connection conn = ConexionDB.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, codigo);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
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
                        c.setRutCliente(rs.getString("RUT_CLIENTE"));
                    }
                    return Optional.ofNullable(c);
                }
            }
        }
        return Optional.empty();
    }

    @Override
    public boolean actualizar(Cassette c) throws SQLException {
        String estado = c.getEstado() != null ? c.getEstado().trim() : "";
        String rutLimpio = (c.getRutCliente() == null || c.getRutCliente().isBlank())
                ? null
                : c.getRutCliente().trim();
        boolean esActivo = "Reserva".equalsIgnoreCase(estado) || "Arrendado".equalsIgnoreCase(estado);

        if (esActivo && rutLimpio != null) {
            String sqlC = "SELECT COUNT(*) FROM CASSETTE " +
                          "WHERE RUT_CLIENTE = ? AND CODIGO <> ? " +
                          "AND UPPER(ESTADO) IN ('RESERVA', 'ARRENDADO')";
            try (Connection connC = ConexionDB.obtenerConexion();
                 PreparedStatement psCheck = connC.prepareStatement(sqlC)) {
                psCheck.setString(1, rutLimpio);
                psCheck.setString(2, c.getCodigo());
                try (ResultSet rs = psCheck.executeQuery()) {
                    if (rs.next() && rs.getInt(1) >= 3) {
                        throw new SQLException("El cliente alcanzó el límite máximo de 3 arriendos activos.");
                    }
                }
            }
        }

        String sql = "UPDATE CASSETTE SET TITULO = ?, ARTISTA = ?, ANIO = ?, DURACION_MIN = ?, " +
                     "DIAS_ARRIENDO = ?, TARIFA_DIARIA = ?, ESTADO = ?, TIPO_CASSETTE = ?, " +
                     "GENERO = ?, CANTIDAD_PISTAS = ?, CANTIDAD_ARTISTAS = ?, DECADA = ?, " +
                     "NUMERO_EDICION = ?, CONSERVACION = ?, RUT_CLIENTE = ? WHERE CODIGO = ?";

        try (Connection conn = ConexionDB.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, c.getTitulo());
            ps.setString(2, c.getArtista());
            ps.setInt(3, c.getAnio());
            ps.setInt(4, c.getDuracionMin());
            ps.setInt(5, c.getDiasArriendo());
            ps.setDouble(6, c.getTarifaDiaria());
            ps.setString(7, estado.isEmpty() ? c.getEstado() : estado);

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

            ps.setString(15, rutLimpio);
            ps.setString(16, c.getCodigo());

            return ps.executeUpdate() > 0;
        }
    }

}