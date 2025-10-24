package controller;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import javax.swing.JOptionPane;

import model.Administrador;
import model.Cliente;
import model.Proveedor;
import model.Usuario;

public class PersistenciaUsuario {
    /**
     * Guarda un usuario en el archivo CSV
     * @param usuario Usuario a guardar
     */

     private static final String RUTA_USUARIOS = "src/persistence/usuarios.csv";
    public static void guardarUsuario(Usuario usuario) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(RUTA_USUARIOS, true))) {
            bw.write(usuario.getNombre() + "," + usuario.getEmail() + "," + usuario.getContraseña() + "," + usuario.getTipo() + "\n");
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "Error al guardar usuario: " + e.getMessage());
        }
    }

    /**
     * Carga todos los usuarios desde el archivo CSV
     * @return Lista de usuarios
     */
    public static List<Usuario> cargarUsuarios() {
        List<Usuario> lista = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(RUTA_USUARIOS))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                String[] datos = linea.split(",");
                switch (datos[3]) {
                    case "CLIENTE":
                        lista.add(new Cliente(datos[0], datos[1], datos[2]));
                        break;
                    case "ADMIN":
                        lista.add(new Administrador(datos[0], datos[1], datos[2]));
                        break;
                    case "PROVEEDOR":
                        lista.add(new Proveedor(datos[0], datos[1], datos[2]));
                        break;
                }
            }
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "Error al cargar usuarios: " + e.getMessage());
        }
        return lista;
    }   
}
