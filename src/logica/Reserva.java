package logica;

import java.util.Date;

public class Reserva {
    private int idReserva;
    private Date fechaReserva;
    private EstadoReserva estado;
    private Usuario usuario;
    private Libro libro;

    public Reserva() {
    }

    public Reserva(int idReserva, Date fechaReserva, EstadoReserva estado,
                   Usuario usuario, Libro libro) {
        this.idReserva = idReserva;
        this.fechaReserva = fechaReserva;
        this.estado = estado;
        this.usuario = usuario;
        this.libro = libro;
    }

    public int getIdReserva() {
        return idReserva;
    }

    public void setIdReserva(int idReserva) {
        this.idReserva = idReserva;
    }

    public Date getFechaReserva() {
        return fechaReserva;
    }

    public void setFechaReserva(Date fechaReserva) {
        this.fechaReserva = fechaReserva;
    }

    public EstadoReserva getEstado() {
        return estado;
    }

    public void setEstado(EstadoReserva estado) {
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

    public void reservarLibro() {
        this.estado = EstadoReserva.ACTIVA;
        this.fechaReserva = new Date();
    }

    public void cancelarReserva() {
        this.estado = EstadoReserva.CANCELADA;
    }
}
