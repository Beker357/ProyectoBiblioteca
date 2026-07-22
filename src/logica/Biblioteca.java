package logica;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Biblioteca {
    private String nombre;
    private String direccion;

    private List<Libro> libros;
    private Map<Integer, Usuario> usuarios;
    private List<Prestamo> prestamos;
    private List<Reserva> reservas;

    public Biblioteca() {
        this.libros = new ArrayList<>();
        this.usuarios = new HashMap<>();
        this.prestamos = new ArrayList<>();
        this.reservas = new ArrayList<>();
    }

    public Biblioteca(String nombre, String direccion) {
        this();
        this.nombre = nombre;
        this.direccion = direccion;
    }

    public void agregarLibro(Libro libro) {
        libros.add(libro);
    }

    public void actualizarLibro(Libro libro) {
        for (int i = 0; i < libros.size(); i++) {
            if (libros.get(i).getIdLibro() == libro.getIdLibro()) {
                libros.set(i, libro);
                return;
            }
        }
    }

    public Libro buscarLibroPorId(int idLibro) {
        for (Libro libro : libros) {
            if (libro.getIdLibro() == idLibro) {
                return libro;
            }
        }
        return null;
    }

    public void agregarUsuario(Usuario usuario) {
        usuarios.put(usuario.getIdUsuario(), usuario);
    }

    public Usuario buscarUsuarioPorId(int idUsuario) {
        return usuarios.get(idUsuario);
    }

    public void registrarPrestamo(Prestamo prestamo) {
        prestamo.registrarPrestamo();
        prestamos.add(prestamo);
    }

    public void registrarReserva(Reserva reserva) {
        reserva.reservarLibro();
        reservas.add(reserva);
    }

    public List<Libro> getLibros() {
        return libros;
    }

    public Map<Integer, Usuario> getUsuarios() {
        return usuarios;
    }

    public List<Prestamo> getPrestamos() {
        return prestamos;
    }

    public List<Reserva> getReservas() {
        return reservas;
    }
    
    
    public boolean eliminarLibro(int idLibro) {

        for (Libro libro : libros) {

            if (libro.getIdLibro() == idLibro) {

                libros.remove(libro);
                return true;
            }
        }

        return false;
    }
    

    public boolean actualizarLibro(int idLibro,
                                String titulo,
                                String autor,
                                String categoria,
                                int stock) {

        Libro libro = buscarLibroPorId(idLibro);

        if (libro != null) {

            libro.setTitulo(titulo);
            libro.setAutor(autor);
            libro.setCategoria(categoria);
            libro.setStock(stock);

            return true;
        }

        return false;
    }    
    public void mostrarUsuarios() {

        for (Usuario usuario : usuarios.values()) {

            System.out.println(
                    usuario.getIdUsuario() + " - " +
                    usuario.getNombre() + " - " +
                    usuario.getTipoUsuario());
        }
    }
    
    
    
    public Prestamo buscarPrestamoActivo(int idLibro) {

        for (Prestamo prestamo : prestamos) {

            if (prestamo.getLibro().getIdLibro() == idLibro &&
                prestamo.getEstado() == EstadoPrestamo.ACTIVO) {

                return prestamo;
            }
        }

        return null;
    }
    
    
    
    
    public boolean registrarPrestamo(int idUsuario, int idLibro) {

        Usuario usuario = buscarUsuarioPorId(idUsuario);

        Libro libro = buscarLibroPorId(idLibro);

        if(usuario == null || libro == null) {
            return false;
        }

        if(!libro.disponible()) {
            return false;
        }

        Prestamo prestamo = new Prestamo(
                prestamos.size() + 1,
                null,
                null,
                EstadoPrestamo.ACTIVO,
                usuario,
                libro);

        prestamo.registrarPrestamo();

        prestamos.add(prestamo);

        return true;
    }
    
    
    public boolean devolverLibro(int idLibro) {

        Prestamo prestamo = buscarPrestamoActivo(idLibro);

        if(prestamo == null) {
            return false;
        }

        prestamo.devolverLibro();

        return true;
    }    
    
    public void mostrarPrestamos() {

        for(Prestamo prestamo : prestamos) {

            System.out.println(
                    "Prestamo #" + prestamo.getIdPrestamo()
                    + " | Libro: " + prestamo.getLibro().getTitulo()
                    + " | Usuario: " + prestamo.getUsuario().getNombre()
                    + " | Estado: " + prestamo.getEstado());
        }
    }    
    
}


