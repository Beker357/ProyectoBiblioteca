package logica;

public class Estudiante extends Usuario {
    private String codigoEstudiante;
    private String carrera;

    public Estudiante() {
    }

    public Estudiante(int idUsuario, String nombre, String correo, String telefono,
                      String codigoEstudiante, String carrera) {
        super(idUsuario, nombre, correo, telefono);
        this.codigoEstudiante = codigoEstudiante;
        this.carrera = carrera;
    }

    @Override
    public String getTipoUsuario() {
        return "Estudiante";
    }

    public String getCodigoEstudiante() {
        return codigoEstudiante;
    }

    public void setCodigoEstudiante(String codigoEstudiante) {
        this.codigoEstudiante = codigoEstudiante;
    }

    public String getCarrera() {
        return carrera;
    }

    public void setCarrera(String carrera) {
        this.carrera = carrera;
    }
}

