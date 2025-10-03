package tics.itess.domain;
import java.util.ArrayList;
import java.util.List;

public class Portafolio {
        private int id;
    private int alumnoId;
    private List<Logro> listaLogros;
    private List<String> proyectos;
    private double promedioProgramacion;
    private boolean certificacionJava;

    public Portafolio() {
        this.listaLogros = new ArrayList<>();
        this.proyectos = new ArrayList<>();
    }

    public Portafolio(int id, int alumnoId, double promedioProgramacion, boolean certificacionJava) {
        this.id = id;
        this.alumnoId = alumnoId;
        this.promedioProgramacion = promedioProgramacion;
        this.certificacionJava = certificacionJava;
        this.listaLogros = new ArrayList<>();
        this.proyectos = new ArrayList<>();
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getAlumnoId() { return alumnoId; }
    public void setAlumnoId(int alumnoId) { this.alumnoId = alumnoId; }

    public List<Logro> getListaLogros() { return listaLogros; }
    public void setListaLogros(List<Logro> listaLogros) { this.listaLogros = listaLogros; }

    public List<String> getProyectos() { return proyectos; }
    public void setProyectos(List<String> proyectos) { this.proyectos = proyectos; }

    public double getPromedioProgramacion() { return promedioProgramacion; }
    public void setPromedioProgramacion(double promedioProgramacion) { this.promedioProgramacion = promedioProgramacion; }

    public boolean isCertificacionJava() { return certificacionJava; }
    public void setCertificacionJava(boolean certificacionJava) { this.certificacionJava = certificacionJava; }

    public void agregarLogro(Logro l) { if (l != null) listaLogros.add(l); }
    public void agregarProyecto(String p) { if (p != null) proyectos.add(p); }

    public String resumenPortafolio() {
        StringBuilder sb = new StringBuilder();
        sb.append("Portafolio ID: ").append(id).append("\n");
        sb.append("Proyectos: ").append(proyectos.size()).append("\n");
        sb.append("Logros: ").append(listaLogros.size()).append("\n");
        return sb.toString();
    }
}
