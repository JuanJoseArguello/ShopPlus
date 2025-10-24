package model;

import java.util.ArrayList;
import java.util.List;

public class Cliente extends Usuario {
    private List<Pedido> pedidos;

    public Cliente(String nombre, String email, String contraseña) {
        super(nombre, email, contraseña);
        this.pedidos = new ArrayList<>();
    }

    public void realizarCompra(Producto producto, int cantidad) throws ProductoNoEncontradoException {
        if (producto == null || cantidad <= 0)
            throw new ProductoNoEncontradoException("Producto no válido o cantidad incorrecta.");
        pedidos.add(new Pedido(producto, cantidad));
    }

    public void consultarPedidos() {
        for (Pedido p : pedidos)
            System.out.println(p);
    }
}
