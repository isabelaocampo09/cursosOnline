package db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {

    private static final String URL = "jdbc:mysql://localhost:3306/cursos_online?useSSL=false&serverTimezone=UTC";
    private static final String USER = "root";
    private static final String PASSWORD = "";

    public Connection getConnection() {
        Connection conn = null;

        try {
            // Cargar el driver JDBC de MySQL
            Class.forName("com.mysql.cj.jdbc.Driver");

            conn = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("Conexión exitosa a la base de datos cursos_online.");

        } catch (ClassNotFoundException e) {
            System.out.println("Error: No se encontró el Driver JDBC -> " + e.getMessage());
        } catch (SQLException e) {
            System.out.println("Error al conectar a la base de datos -> " + e.getMessage());
        }

        return conn;
    }
}
