package tics.itess.domain;
import java.util.ArrayList;
import java.util.List;

public class Chismoso {
    private int id;
    private String nombre;
    private List<String> comentarios;
    private int reputacion;

    public Chismoso() {
        this.comentarios = new ArrayList<>();
    }

    public Chismoso(int id, String nombre, int reputacion) {
        this.id = id;
        this.nombre = nombre;
        this.reputacion = reputacion;
        this.comentarios = new ArrayList<>();
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public List<String> getComentarios() { return comentarios; }
    public void setComentarios(List<String> comentarios) { this.comentarios = comentarios; }

    public int getReputacion() { return reputacion; }
    public void setReputacion(int reputacion) { this.reputacion = reputacion; }

    public void agregarComentario(String c) { if (c != null) comentarios.add(c);
    }
}
