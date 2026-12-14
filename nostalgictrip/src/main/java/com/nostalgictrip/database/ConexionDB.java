package com.nostalgictrip.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionDB {
    //private static final String URL = "jdbc:oracle:thin:@localhost:1521:FREEPDB1";
    //private static final String URL = "jdbc:oracle:thin:@localhost:1521:ORCL";
    private static final String URL = "jdbc:oracle:thin:@//localhost:1521/freepdb1";    
    private static final String USUARIO = "usuario_desarrollador";
    private static final String CONTRASENA = "123456";

    public static Connection obtenerConexion() throws SQLException {
        return DriverManager.getConnection(URL, USUARIO, CONTRASENA);
    }

    public static void main(String[]args){
        try (Connection conn = obtenerConexion()) {
            System.out.println("Conexión exitosa a Oracle.");
            
        } catch (Exception e) {
            System.out.println("Error al conectar a Oracle: " + e.getMessage());
        }
    }
}