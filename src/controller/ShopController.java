package controller;

import model.*;
import java.util.List;
import javax.swing.JOptionPane;

/**
 * Controlador principal del sistema ShopPlus
 */
public class ShopController{
    private List<Producto> productos;
    private List<Usuario> usuarios;

    public ShopController() {
        productos = PersistenciaProducto.cargarProductos();
        usuarios = PersistenciaUsuario.cargarUsuarios();
    }

    public Usuario login(String email, String contraseña) throws UsuarioInvalidoException {
        for (Usuario u : usuarios) {
            if (u.getEmail().equals(email) && u.getContraseña().equals(contraseña)) {
                JOptionPane.showMessageDialog(null, "Bienvenido " + u.getNombre());
                return u;
            }
        }
        throw new UsuarioInvalidoException("Credenciales inválidas.");
    }

    public void registrarUsuario(String nombre, String email, String contraseña, String tipo) {
        Usuario nuevoUsuario;
        switch (tipo) {
            case "CLIENTE":
                nuevoUsuario = new Cliente(nombre, email, contraseña);
                break;
            case "PROVEEDOR":
                nuevoUsuario = new Proveedor(nombre, email, contraseña);
                break;
            default:
                throw new IllegalArgumentException("Tipo de usuario no válido");
        }
        usuarios.add(nuevoUsuario);
        PersistenciaUsuario.guardarUsuario(nuevoUsuario);
    }

    public void listarProductos() {
        StringBuilder lista = new StringBuilder("Productos disponibles:\n");
        for (Producto p : productos) {
            lista.append(p.getCodigo()).append(" - ")
                 .append(p.getNombre()).append(" - $")
                 .append(p.getPrecio()).append(" (Stock: ")
                 .append(p.getStock()).append(")\n");
        }
        JOptionPane.showMessageDialog(null, lista.toString());
    }

    public void comprar(Cliente cliente, String codigo, int cantidad) throws ProductoNoEncontradoException {
        Producto producto = buscarProducto(codigo);
        if (producto.getStock() < cantidad) {
            throw new ProductoNoEncontradoException("Stock insuficiente");
        }
        cliente.realizarCompra(producto, cantidad);
        producto.setStock(producto.getStock() - cantidad);
        PersistenciaProducto.guardarProducto(producto);
    }

    public void agregarProducto(Producto producto) {
        productos.add(producto);
        PersistenciaProducto.guardarProducto(producto);
    }

    public void eliminarProducto(String codigo) throws ProductoNoEncontradoException {
        Producto producto = buscarProducto(codigo);
        productos.remove(producto);
    }

    public void listarUsuarios() {
        StringBuilder lista = new StringBuilder("Usuarios registrados:\n\n");
        for (Usuario u : usuarios) {
            lista.append(u.getNombre()).append(" (").append(u.getEmail()).append(")\n");
        }
        JOptionPane.showMessageDialog(null, lista.toString());
    }

    public void eliminarUsuario(String email) throws UsuarioInvalidoException {
        boolean encontrado = usuarios.removeIf(u -> u.getEmail().equals(email));
        if (!encontrado) {
            throw new UsuarioInvalidoException("Usuario no encontrado");
        }
    }

    public void registrarInventario(Proveedor proveedor, String codigo, int cantidad) throws ProductoNoEncontradoException {
        Producto producto = buscarProducto(codigo);
        proveedor.registrarInventario(producto, cantidad);
        PersistenciaProducto.guardarProducto(producto);
    }

    public void actualizarPrecio(Proveedor proveedor, String codigo, double nuevoPrecio) throws ProductoNoEncontradoException {
        Producto producto = buscarProducto(codigo);
        proveedor.actualizarPrecio(producto, nuevoPrecio);
        PersistenciaProducto.guardarProducto(producto);
    }

    public Producto buscarProducto(String codigo) throws ProductoNoEncontradoException {
        for (Producto p : productos) {
            if (p.getCodigo().equals(codigo)) {
                return p;
            }
        }
        throw new ProductoNoEncontradoException("Producto con código " + codigo + " no encontrado.");
    }
}
