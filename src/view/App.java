package view;

import javax.swing.JOptionPane;
import controller.ShopController;
import model.*;

/**
 * Clase principal que maneja la interfaz de usuario del sistema ShopPlus
 */
public class App {
    private static ShopController controller = new ShopController();
    private static Usuario usuarioActual = null;
    private static final String MENU_PRINCIPAL = 
        "SHOPPLUS - MENÚ PRINCIPAL\n\n" +
        "1. Iniciar Sesión\n" +
        "2. Registrarse\n" +
        "3. Salir\n\n" +
        "Seleccione una opción:";
        
    private static final String MENU_CLIENTE = 
        "MENÚ CLIENTE\n\n" +
        "1. Ver Productos\n" +
        "2. Realizar Compra\n" +
        "3. Consultar Pedidos\n" +
        "4. Cerrar Sesión\n\n" +
        "Seleccione una opción:";
        
    private static final String MENU_ADMIN = 
        "MENÚ ADMINISTRADOR\n\n" +
        "1. Ver Productos\n" +
        "2. Agregar Producto\n" +
        "3. Eliminar Producto\n" +
        "4. Ver Usuarios\n" +
        "5. Eliminar Usuario\n" +
        "6. Cerrar Sesión\n\n" +
        "Seleccione una opción:";
        
    private static final String MENU_PROVEEDOR = 
        "MENÚ PROVEEDOR\n\n" +
        "1. Ver Productos\n" +
        "2. Registrar Inventario\n" +
        "3. Actualizar Precios\n" +
        "4. Confirmar Entregas\n" +
        "5. Cerrar Sesión\n\n" +
        "Seleccione una opción:";

    public static void main(String[] args) {
        while (true) {
            try {
                if (usuarioActual == null) {
                    String opcion = JOptionPane.showInputDialog(null, MENU_PRINCIPAL);
                    if (opcion == null) break;
                    
                    switch (opcion) {
                        case "1": // Iniciar Sesión
                            String email = JOptionPane.showInputDialog("Ingrese su email:");
                            String contraseña = JOptionPane.showInputDialog("Ingrese su contraseña:");
                            if (email != null && contraseña != null) {
                                usuarioActual = controller.login(email, contraseña);
                            }
                            break;
                        case "2": // Registrarse
                            String tipo = JOptionPane.showInputDialog("Tipo de usuario (1: Cliente, 2: Proveedor):");
                            if (tipo != null) {
                                String nombre = JOptionPane.showInputDialog("Ingrese su nombre:");
                                email = JOptionPane.showInputDialog("Ingrese su email:");
                                contraseña = JOptionPane.showInputDialog("Ingrese su contraseña:");
                                if (nombre != null && email != null && contraseña != null) {
                                    controller.registrarUsuario(nombre, email, contraseña, 
                                        tipo.equals("1") ? "CLIENTE" : "PROVEEDOR");
                                    JOptionPane.showMessageDialog(null, "Usuario registrado exitosamente");
                                }
                            }
                            break;
                        case "3": // Salir
                            return;
                        default:
                            JOptionPane.showMessageDialog(null, "Opción inválida");
                    }
                } else if (usuarioActual instanceof Cliente) {
                    String opcion = JOptionPane.showInputDialog(null, MENU_CLIENTE);
                    if (opcion == null) {
                        usuarioActual = null;
                        continue;
                    }
                    
                    switch (opcion) {
                        case "1": // Ver Productos
                            controller.listarProductos();
                            break;
                        case "2": // Realizar Compra
                            controller.listarProductos();
                            String codigo = JOptionPane.showInputDialog("Ingrese el código del producto:");
                            if (codigo != null) {
                                String cantStr = JOptionPane.showInputDialog("Ingrese la cantidad:");
                                if (cantStr != null) {
                                    controller.comprar((Cliente)usuarioActual, codigo, Integer.parseInt(cantStr));
                                    JOptionPane.showMessageDialog(null, "Compra realizada exitosamente");
                                }
                            }
                            break;
                        case "3": // Consultar Pedidos
                            ((Cliente)usuarioActual).consultarPedidos();
                            break;
                        case "4": // Cerrar Sesión
                            usuarioActual = null;
                            break;
                        default:
                            JOptionPane.showMessageDialog(null, "Opción inválida");
                    }
                } else if (usuarioActual instanceof Administrador) {
                    String opcion = JOptionPane.showInputDialog(null, MENU_ADMIN);
                    if (opcion == null) {
                        usuarioActual = null;
                        continue;
                    }
                    
                    switch (opcion) {
                        case "1": // Ver Productos
                            controller.listarProductos();
                            break;
                        case "2": // Agregar Producto
                            String codigo = JOptionPane.showInputDialog("Ingrese código del producto:");
                            if (codigo != null) {
                                String nombre = JOptionPane.showInputDialog("Ingrese nombre del producto:");
                                String precioStr = JOptionPane.showInputDialog("Ingrese precio:");
                                String stockStr = JOptionPane.showInputDialog("Ingrese stock inicial:");
                                if (nombre != null && precioStr != null && stockStr != null) {
                                    Producto nuevo = new Producto(codigo, nombre, 
                                        Double.parseDouble(precioStr), Integer.parseInt(stockStr));
                                    controller.agregarProducto(nuevo);
                                    JOptionPane.showMessageDialog(null, "Producto agregado exitosamente");
                                }
                            }
                            break;
                        case "3": // Eliminar Producto
                            controller.listarProductos();
                            codigo = JOptionPane.showInputDialog("Ingrese código del producto a eliminar:");
                            if (codigo != null) {
                                controller.eliminarProducto(codigo);
                                JOptionPane.showMessageDialog(null, "Producto eliminado exitosamente");
                            }
                            break;
                        case "4": // Ver Usuarios
                            controller.listarUsuarios();
                            break;
                        case "5": // Eliminar Usuario
                            String email = JOptionPane.showInputDialog("Ingrese email del usuario a eliminar:");
                            if (email != null) {
                                controller.eliminarUsuario(email);
                                JOptionPane.showMessageDialog(null, "Usuario eliminado exitosamente");
                            }
                            break;
                        case "6": // Cerrar Sesión
                            usuarioActual = null;
                            break;
                        default:
                            JOptionPane.showMessageDialog(null, "Opción inválida");
                    }
                } else if (usuarioActual instanceof Proveedor) {
                    String opcion = JOptionPane.showInputDialog(null, MENU_PROVEEDOR);
                    if (opcion == null) {
                        usuarioActual = null;
                        continue;
                    }
                    
                    Proveedor proveedor = (Proveedor)usuarioActual;
                    switch (opcion) {
                        case "1": // Ver Productos
                            controller.listarProductos();
                            break;
                        case "2": // Registrar Inventario
                            controller.listarProductos();
                            String codigo = JOptionPane.showInputDialog("Ingrese código del producto:");
                            if (codigo != null) {
                                String cantStr = JOptionPane.showInputDialog("Ingrese cantidad a agregar:");
                                if (cantStr != null) {
                                    Producto prod = controller.buscarProducto(codigo);
                                    proveedor.registrarInventario(prod, Integer.parseInt(cantStr));
                                    JOptionPane.showMessageDialog(null, "Inventario actualizado exitosamente");
                                }
                            }
                            break;
                        case "3": // Actualizar Precios
                            controller.listarProductos();
                            codigo = JOptionPane.showInputDialog("Ingrese código del producto:");
                            if (codigo != null) {
                                String precioStr = JOptionPane.showInputDialog("Ingrese nuevo precio:");
                                if (precioStr != null) {
                                    Producto prod = controller.buscarProducto(codigo);
                                    proveedor.actualizarPrecio(prod, Double.parseDouble(precioStr));
                                    JOptionPane.showMessageDialog(null, "Precio actualizado exitosamente");
                                }
                            }
                            break;
                        case "4": // Confirmar Entregas
                            String idPedido = JOptionPane.showInputDialog("Ingrese ID del pedido a confirmar:");
                            if (idPedido != null) {
                                proveedor.confirmarEntrega(idPedido);
                            }
                            break;
                        case "5": // Cerrar Sesión
                            usuarioActual = null;
                            break;
                        default:
                            JOptionPane.showMessageDialog(null, "Opción inválida");
                    }
                }
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, "Error: " + e.getMessage());
            }
        }
    }

}

