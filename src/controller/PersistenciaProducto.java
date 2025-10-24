package controller;

import java.io.*;
import java.util.*;

import javax.swing.JOptionPane;

import model.*;

/**
 * Clase que maneja la persistencia de datos en archivos CSV.
 */
public class PersistenciaProducto {

    private static final String RUTA_PRODUCTOS = "src/persistence/productos.csv";

    public static void guardarProducto(Producto p) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(RUTA_PRODUCTOS, true))) {
            bw.write(p.getCodigo() + "," + p.getNombre() + "," + p.getPrecio() + "," + p.getStock() + "\n");
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "Error al guardar producto: " + e.getMessage());
        }
    }

    public static List<Producto> cargarProductos() {
        List<Producto> lista = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(RUTA_PRODUCTOS))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                String[] datos = linea.split(",");
                String codigo = datos[0];
                String nombre = datos[1];
                double precio = Double.parseDouble(datos[2]);
                int stock = Integer.parseInt(datos[3]);
                lista.add(new Producto(codigo, nombre, precio, stock));
            }
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "Error al cargar productos: " + e.getMessage());
        }
        return lista;
    }
}
