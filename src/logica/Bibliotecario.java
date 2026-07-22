package logica;

public class Bibliotecario extends Usuario {
    private String idEmpleado;
    private String turno;

    public Bibliotecario() {
    }

    public Bibliotecario(int idUsuario, String nombre, String correo, String telefono,
                         String idEmpleado, String turno) {
        super(idUsuario, nombre, correo, telefono);
        this.idEmpleado = idEmpleado;
        this.turno = turno;
    }

    @Override
    public String getTipoUsuario() {
        return "Bibliotecario";
    }

    public String getIdEmpleado() {
        return idEmpleado;
    }

    public void setIdEmpleado(String idEmpleado) {
        this.idEmpleado = idEmpleado;
    }

    public String getTurno() {
        return turno;
    }

    public void setTurno(String turno) {
        this.turno = turno;
    }
}

