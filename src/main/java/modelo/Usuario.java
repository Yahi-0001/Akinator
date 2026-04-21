package modelo;

import java.io.Serializable;

public class Usuario implements Serializable {

    private static final long serialVersionUID = 1L;
    private int idUs;
    private String nombreUsuario;
    private String correo;
    private String contrasena;

    public Usuario() {
    }

    // Constructor para login
    public Usuario(int idUs, String nombreUsuario, String correo) {
        this.idUs = idUs;
        this.nombreUsuario = nombreUsuario;
        this.correo = correo;
    }

    // Constructor para registro
    public Usuario(String nombreUsuario, String correo, String contrasena) {
        this.nombreUsuario = nombreUsuario;
        this.correo = correo;
        this.contrasena = contrasena;
    }

    // Getters y Setters
    public int getIdUs() {

        return idUs;
    }

    public void setIdUs(int idUs) {

        this.idUs = idUs;
    }

    public String getNombreUsuario() {
        return nombreUsuario;
    }

    public void setNombreUsuario(String nombreUsuario) {
        this.nombreUsuario = nombreUsuario;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getContrasena() {
        return contrasena;
    }

    public void setContrasena(String contrasena)    {
        this.contrasena = contrasena;
    }

    @Override
    public String toString() {
        return "Usuario: " + nombreUsuario + " (" + correo + ")";
    }
}