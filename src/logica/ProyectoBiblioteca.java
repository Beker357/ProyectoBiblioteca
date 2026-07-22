package logica;

public class ProyectoBiblioteca {

    public static Biblioteca biblioteca = new Biblioteca();
    
public static void main(String[] args) {
    
 
        // Hacemos el test de conexión a la Base de Datos
        logica.ConexionDB.conectar();
        
        // ... (aquí abajo dejas el código que ya tenías para abrir tu ventana)
    Estudiante estudiantePrueba = new Estudiante(1, "Juan Pérez", "juan@correo.com", "987654321", "COD-777", "Ingeniería");
    biblioteca.agregarUsuario(estudiantePrueba);

  
    igu.Login login = new igu.Login();
    login.setVisible(true);
    login.setLocationRelativeTo(null);
}
}