package model;

/**
 * Clase abstracta que representa un usuario en el sistema ShopPlus.
 * Define la estructura básica y comportamientos comunes para todos los tipos de usuarios.
 * @author Juan José Argüello
 * @version 1.0
 */
public abstract class Usuario {
    protected String nombre;
    protected String email;
    protected String contraseña;
    protected String tipo;  // Para identificar el tipo de usuario en el CSV

    public Usuario(String nombre, String email, String contraseña) {
        this.nombre = nombre;
        this.email = email;
        this.contraseña = contraseña;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getContraseña() {
        return contraseña;
    }

    public void setContraseña(String contraseña) {
        this.contraseña = contraseña;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    

    
    
}
