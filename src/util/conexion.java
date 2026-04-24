package util;

import java.sql.Connection;
import java.sql.DriverManager;

public class conexion {

    public static Connection getConexion() {
        try {
            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/mydb",
                    "root",
                    ""
            );
            System.out.println("Conexión exitosa");
            return con;

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
            return null;
        }
    }

    public static void main(String[] args) {
        getConexion();
    }
}