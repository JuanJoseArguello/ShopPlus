package model;

/**
 * Clase que representa un pedido en el sistema ShopPlus
 */
public class Pedido {
    private Producto producto;
    private int cantidad;
    private double total;
    private String estado;  // PENDIENTE, ENTREGADO, CANCELADO

    /**
     * Constructor para crear un nuevo pedido
     * @param producto Producto del pedido
     * @param cantidad Cantidad solicitada
     */
    public Pedido(Producto producto, int cantidad) {
        this.producto = producto;
        this.cantidad = cantidad;
        this.total = producto.getPrecio() * cantidad;
        this.estado = "PENDIENTE";
    }

    public Producto getProducto() {
        return producto;
    }

    public int getCantidad() {
        return cantidad;
    }

    public double getTotal() {
        return total;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    @Override
    public String toString() {
        return producto.getNombre() + " x" + cantidad + " = $" + total + " [" + estado + "]";
    }
}
