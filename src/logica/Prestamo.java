package logica;

import java.util.Date;

public class Prestamo {
    private int idPrestamo;
    private Date fechaPrestamo;
    private Date fechaDevolucion;
    private EstadoPrestamo estado;
    private Usuario usuario;
    private Libro libro;
    private Multa multa;

    public Prestamo() {
    }

    public Prestamo(int idPrestamo, Date fechaPrestamo, Date fechaDevolucion,
                    EstadoPrestamo estado, Usuario usuario, Libro libro) {
        this.idPrestamo = idPrestamo;
        this.fechaPrestamo = fechaPrestamo;
        this.fechaDevolucion = fechaDevolucion;
        this.estado = estado;
        this.usuario = usuario;
        this.libro = libro;
    }

    public int getIdPrestamo() {
        return idPrestamo;
    }

    public void setIdPrestamo(int idPrestamo) {
        this.idPrestamo = idPrestamo;
    }

    public Date getFechaPrestamo() {
        return fechaPrestamo;
    }

    public void setFechaPrestamo(Date fechaPrestamo) {
        this.fechaPrestamo = fechaPrestamo;
    }

    public Date getFechaDevolucion() {
        return fechaDevolucion;
    }

    public void setFechaDevolucion(Date fechaDevolucion) {
        this.fechaDevolucion = fechaDevolucion;
    }

    public EstadoPrestamo getEstado() {
        return estado;
    }

    public void setEstado(EstadoPrestamo estado) {
        this.estado = estado;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public Libro getLibro() {
        return libro;
    }

    public void setLibro(Libro libro) {
        this.libro = libro;
    }

    public Multa getMulta() {
        return multa;
    }

    public void setMulta(Multa multa) {
        this.multa = multa;
    }

    public void registrarPrestamo() {
        if (libro != null && libro.disponible()) {
            libro.prestar();
            estado = EstadoPrestamo.ACTIVO;
            fechaPrestamo = new Date();
        }
    }

    public void devolverLibro() {
        if (libro != null && estado == EstadoPrestamo.ACTIVO) {
            libro.devolver();
            estado = EstadoPrestamo.DEVUELTO;
            fechaDevolucion = new Date();
        }
    }
}
