package tics.itess.domain;

public class Usuario {
   private int id;
    private String username;
    private String password;
    private String rol; // alumno o administrador
    private String email;

    public Usuario() { }

    public Usuario(int id, String username, String password, String rol, String email) {
        this.id = id;
        this.username = username;
        this.password = password;
        this.rol = rol;
        this.email = email;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public String getRol() { return rol; }
    public void setRol(String rol) { this.rol = rol; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; } 
}
