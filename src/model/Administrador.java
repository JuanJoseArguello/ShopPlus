package model;

import controller.PersistenciaProducto;

public class Administrador extends Usuario {

    public Administrador(String nombre, String email, String contraseña) {
        super(nombre, email, contraseña);
    }

    public void agregarProducto(Producto producto) {
        PersistenciaProducto.guardarProducto(producto);
    }

    public void eliminarProducto(String codigo) throws ProductoNoEncontradoException {
        // Implementación: eliminar línea del CSV
    }
}
