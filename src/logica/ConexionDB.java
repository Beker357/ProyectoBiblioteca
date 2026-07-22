package logica;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionDB {
    // Datos de tu base de datos en XAMPP
    private static final String URL = "jdbc:mysql://localhost:3306/sistema_biblioteca";
    private static final String USUARIO = "root";
    private static final String PASSWORD = ""; // En XAMPP la contraseña viene vacía por defecto

    // Función mágica para conectar
    public static Connection conectar() {
        Connection conexion = null;
        try {
            // Cargamos el puente (Driver)
            Class.forName("com.mysql.cj.jdbc.Driver");
            // Intentamos conectar
            conexion = DriverManager.getConnection(URL, USUARIO, PASSWORD);
            System.out.println("¡Conexión a MySQL exitosa, mi crack!");
        } catch (ClassNotFoundException e) {
            System.out.println("Error: No se encontró el Driver. Revisa la carpeta Libraries.");
        } catch (SQLException e) {
            System.out.println("Error de conexión a la base de datos: " + e.getMessage());
        }
        return conexion;
    }
}