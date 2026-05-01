package util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionBD {
    
    // ==========================================
    // 1. Variables de entorno
    // ==========================================
    private static final String URL = System.getenv("DB_URL");
    private static final String USER = System.getenv("DB_USER");
    private static final String PASSWORD = System.getenv("DB_PASSWORD");

    // ==========================================
    // 2. Método de conexión
    // ==========================================
    public static Connection conectar() {
        Connection conexion = null;
        try {
            if (URL == null || USER == null || PASSWORD == null) {
                System.err.println("Error crítico de configuración: Las variables de entorno de la base de datos no están definidas.");
                return null;
            }
            conexion = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("¡Conexión segura establecida con éxito usando Variables de Entorno!");    
        } catch (SQLException e) {
            System.err.println("Error crítico: No se pudo establecer comunicación con el servidor de datos.");
        }
        return conexion;
    }
}