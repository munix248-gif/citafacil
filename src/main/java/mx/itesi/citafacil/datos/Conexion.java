package mx.itesi.citafacil.datos;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public final class Conexion {
    private static final String URL = System.getenv().getOrDefault(
            "CITAFACIL_DB_URL", "jdbc:mysql://localhost:3306/citafacil?serverTimezone=America/Mexico_City");
    private static final String USUARIO = System.getenv().getOrDefault("CITAFACIL_DB_USER", "citafacil");
    private static final String CLAVE = System.getenv().getOrDefault("CITAFACIL_DB_PASSWORD", "");

    private Conexion() {
    }

    public static Connection obtener() throws SQLException {
        return DriverManager.getConnection(URL, USUARIO, CLAVE);
    }
}
