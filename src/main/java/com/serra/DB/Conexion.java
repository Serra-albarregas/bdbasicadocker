package com.serra.DB;

import java.sql.Connection;
import java.sql.DriverManager;

public class Conexion {

    private static final String URL = "jdbc:mysql://localhost:3306/super_mario";
    private static final String USER = "root";
    private static final String PASSWORD = "1234";
    private static Connection conexion = null;

    public static Connection getConexion() {
        try {
            if (conexion==null || conexion.isClosed()){
                conexion = DriverManager.getConnection(URL, USER, PASSWORD);
            }
        } catch(Exception e) {
            System.err.println("Error al conectar con la base de datos: " + e.getMessage());
        }
        return conexion;
    }

    public static void cerrarConexion(){
        try {
            if (conexion != null || !conexion.isClosed()){
                conexion.close();
            }
        } catch (Exception e) {
            System.err.println("Error al cerrar la conexión: " + e.getMessage());
        }
    }
}
