package tics.itess.domain;
import java.util.ArrayList;
import java.util.List;

public class FJMP {
    private int id;
    private String nombre;
    private String rol;
    private String asignatura;
    private List<String> observaciones;

    public FJMP() {
        this.observaciones = new ArrayList<>();
    }

    public FJMP(int id, String nombre, String rol, String asignatura) {
        this.id = id;
        this.nombre = nombre;
        this.rol = rol;
        this.asignatura = asignatura;
        this.observaciones = new ArrayList<>();
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getRol() { return rol; }
    public void setRol(String rol) { this.rol = rol; }

    public String getAsignatura() { return asignatura; }
    public void setAsignatura(String asignatura) { this.asignatura = asignatura; }

    public List<String> getObservaciones() { return observaciones; }
    public void setObservaciones(List<String> observaciones) { this.observaciones = observaciones; }

    public void agregarObservacion(String obs) { if (obs != null) observaciones.add(obs); }
}
