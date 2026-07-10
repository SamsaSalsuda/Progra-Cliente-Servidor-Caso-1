package conexion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {

    private static final String SERVIDOR = "localhost";
    private static final String PUERTO = "3306";
    private static final String BASE_DATOS = "techservice_db";
    private static final String USUARIO = "root";
    private static final String CONTRASENA = "3312";
    private static final String URL = "jdbc:mariadb://" + SERVIDOR + ":" + PUERTO + "/" + BASE_DATOS;

    public static Connection getConnection() {
        Connection con = null;
        try {
            Class.forName("org.mariadb.jdbc.Driver");
            con = DriverManager.getConnection(URL, USUARIO, CONTRASENA);
        } catch (ClassNotFoundException | SQLException e) {
            System.out.println("Error en la conexion: " + e.getMessage());
        }
        return con;
    }
}
