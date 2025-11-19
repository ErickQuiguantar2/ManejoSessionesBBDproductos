package util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {
    private static String url = "jdbc:mysql://localhost:3306/sistemaventas?useSSL=false&serverTimezone=UTC";
    private static String username = "root";
    private static String password = "";

    // IMPLEMENTAMOS UN MÉTODO PARA OBTENER LA CONEXION
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(url, username, password);
    }
}
