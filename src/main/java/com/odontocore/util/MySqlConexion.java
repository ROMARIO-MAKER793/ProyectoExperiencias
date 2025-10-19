package com.odontocore.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class MySqlConexion {

    public static Connection getConexion() {
        Connection conexion = null;
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            conexion = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/OdontoCoreDB?serverTimezone=UTC",
                    "root",
                    "mysql");
            System.out.println("Conexión a la BD exitosa!");
        } catch (ClassNotFoundException e) {
            System.err.println("Error: No se encontró el driver JDBC :c");
            e.printStackTrace();
        } catch (SQLException e) {
            System.err.println("error al conectar a la base de datos.");
            e.printStackTrace();
        }
        return conexion;
    }

    public static void cerrarConexion(Connection conexion) {
        if (conexion != null) {
            try {
                conexion.close();
            } catch (SQLException e) {
                System.err.println("Error al cerrar la conexión");
                e.printStackTrace();
            }
        }
    }

    public static void main(String[] args) {
        Connection cn = MySqlConexion.getConexion();
        if (cn != null) {
            System.out.println("conexion a la bd exitosaaa :)");
            MySqlConexion.cerrarConexion(cn);
        } else {
            System.out.println("ya fuiste, conexion fallida");
        }
    }
}