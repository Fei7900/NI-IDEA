package tics.itess.domain;

public class Alumno {
    private int id;
    private String nombre;
    private String matricula;
    private String carrera;
    private int semestre;
    private double promedioGeneral;
    private String kardex;
    private Portafolio portafolio;

    public Alumno() { }

    public Alumno(int id, String nombre, String matricula, String carrera, int semestre, double promedioGeneral, String kardex, Portafolio portafolio) {
        this.id = id;
        this.nombre = nombre;
        this.matricula = matricula;
        this.carrera = carrera;
        this.semestre = semestre;
        this.promedioGeneral = promedioGeneral;
        this.kardex = kardex;
        this.portafolio = portafolio;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getMatricula() { return matricula; }
    public void setMatricula(String matricula) { this.matricula = matricula; }

    public String getCarrera() { return carrera; }
    public void setCarrera(String carrera) { this.carrera = carrera; }

    public int getSemestre() { return semestre; }
    public void setSemestre(int semestre) { this.semestre = semestre; }

    public double getPromedioGeneral() { return promedioGeneral; }
    public void setPromedioGeneral(double promedioGeneral) { this.promedioGeneral = promedioGeneral; }

    public String getKardex() { return kardex; }
    public void setKardex(String kardex) { this.kardex = kardex; }

    public Portafolio getPortafolio() { return portafolio; }
    public void setPortafolio(Portafolio portafolio) { this.portafolio = portafolio; }

    public String mostrarInfoAlumno() {
        return nombre + " (" + matricula + ") - Carrera: " + carrera;
    }
}
