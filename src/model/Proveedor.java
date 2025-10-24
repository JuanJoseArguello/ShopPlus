package model;

import javax.swing.JOptionPane;

import controller.PersistenciaProducto;

public class Proveedor extends Usuario {

    public Proveedor(String nombre, String email, String contraseña) {
        super(nombre, email, contraseña);
    }

    public void registrarInventario(Producto producto, int cantidad) {
        producto.setStock(producto.getStock() + cantidad);
        PersistenciaProducto.guardarProducto(producto);
    }

    public void confirmarEntrega(String idPedido) {
        JOptionPane.showMessageDialog(null, "Pedido " + idPedido + " entregado con éxito.");
    }

    /**
     * Actualiza el precio de un producto
     * @param producto Producto a actualizar
     * @param nuevoPrecio Nuevo precio del producto
     * @throws ProductoNoEncontradoException si el producto no existe
     */
    public void actualizarPrecio(Producto producto, double nuevoPrecio) throws ProductoNoEncontradoException {
        if (producto == null) {
            throw new ProductoNoEncontradoException("Producto no válido");
        }
        if (nuevoPrecio <= 0) {
            throw new IllegalArgumentException("El precio debe ser mayor a 0");
        }
        producto.setPrecio(nuevoPrecio);
        PersistenciaProducto.guardarProducto(producto);
    }
}
