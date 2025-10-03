
package tics.itess.domain;

public class Logro {
    private int id;
    private String categoria;  // Ej: Proyecto, Certificación
    private String descripcion;
    private String fecha;
    private String tipo;       // Ej: Académico, Extraacadémico

    public Logro() { }

    public Logro(int id, String categoria, String descripcion, String fecha, String tipo) {
        this.id = id;
        this.categoria = categoria;
        this.descripcion = descripcion;
        this.fecha = fecha;
        this.tipo = tipo;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getCategoria() { return categoria; }
    public void setCategoria(String categoria) { this.categoria = categoria; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public String getFecha() { return fecha; }
    public void setFecha(String fecha) { this.fecha = fecha; }

    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }

    public String mostrarDetalles() {
        return tipo + " - " + categoria + ": " + descripcion + " (" + fecha + ")";
    }
}
