/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package el_taller_de_santa;

import java.util.ArrayList;
import java.util.Scanner;
import com.google.gson.Gson;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.File;
import java.io.IOException;

public class Usuarios {

    private int id;
    private String nombre;
    private String correo;

    private transient ArrayList<Usuarios> listaUsuarios = new ArrayList<>();
    private transient Scanner sc = new Scanner(System.in);
    private transient Gson gson = new Gson();
    private transient String ruta = System.getProperty("user.dir") + "/Datos/usuarios.json";

    public Usuarios() {}

    public Usuarios(int id, String nombre, String correo) {
        this.id = id;
        this.nombre = nombre;
        this.correo = correo;
    }

    public void cargarUsuarios() {
        try {
            File archivo = new File(ruta);

            if (!archivo.exists()) {
                archivo.getParentFile().mkdirs();
                archivo.createNewFile();
                guardarUsuarios();
                listaUsuarios.clear();
                return;
            }

            FileReader fr = new FileReader(archivo);
            Usuarios[] arreglo = gson.fromJson(fr, Usuarios[].class);
            fr.close();

            listaUsuarios.clear();

            if (arreglo != null) {
                for (Usuarios u : arreglo) {
                    listaUsuarios.add(u);
                }
            }

        } catch (Exception e) {
            listaUsuarios.clear();
        }
    }

    private void guardarUsuarios() {
        try {
            File archivo = new File(ruta);
            archivo.getParentFile().mkdirs();

            FileWriter fw = new FileWriter(archivo);
            gson.toJson(listaUsuarios, fw);
            fw.close();

        } catch (IOException e) {}
    }

    public void registrarUsuario() {
        cargarUsuarios();

        int id = leerEntero("Digite ID: ");
        String nombre = leerTexto("Digite nombre: ");
        String correo = leerTexto("Digite correo: ");

        Usuarios nuevo = new Usuarios(id, nombre, correo);
        listaUsuarios.add(nuevo);

        guardarUsuarios();
        System.out.println("Usuario agregado.");
    }

    public void mostrarUsuarios() {
        cargarUsuarios();

        if (listaUsuarios.isEmpty()) {
            System.out.println("No hay usuarios.");
            return;
        }

        for (Usuarios u : listaUsuarios) {
            System.out.println(
                "ID: " + u.id +
                " | Nombre: " + u.nombre +
                " | Correo: " + u.correo
            );
        }
    }

    public void buscarUsuario() {
        cargarUsuarios();

        int idBuscar = leerEntero("Digite ID a buscar: ");

        for (Usuarios u : listaUsuarios) {
            if (u.id == idBuscar) {
                System.out.println("ID: " + u.id);
                System.out.println("Nombre: " + u.nombre);
                System.out.println("Correo: " + u.correo);
                return;
            }
        }

        System.out.println("No existe usuario con ese ID");
    }

    public void eliminarUsuario() {
        cargarUsuarios();

        int idEliminar = leerEntero("Digite ID a eliminar: ");

        for (int i = 0; i < listaUsuarios.size(); i++) {
            if (listaUsuarios.get(i).id == idEliminar) {
                listaUsuarios.remove(i);
                guardarUsuarios();
                System.out.println("Usuario eliminado.");
                return;
            }
        }

        System.out.println("Usuario no encontrado.");
    }

    public void reporteUsuarios() {
        cargarUsuarios();

        if (listaUsuarios.isEmpty()) {
            System.out.println("No hay usuarios.");
            return;
        }

        ArrayList<Usuarios> copia = new ArrayList<>(listaUsuarios);
        copia.sort((a, b) -> a.nombre.compareToIgnoreCase(b.nombre));

        for (Usuarios u : copia) {
            System.out.println(
                "ID: " + u.id +
                " | Nombre: " + u.nombre +
                " | Correo: " + u.correo
            );
        }
    }

    public int leerEntero(String msg) {
        while (true) {
            try {
                System.out.print(msg);
                return Integer.parseInt(sc.nextLine());
            } catch (Exception e) {
                System.out.println("Debe ser numero.");
            }
        }
    }

    public String leerTexto(String msg) {
        while (true) {
            System.out.print(msg);
            String t = sc.nextLine().trim();
            if (!t.isEmpty()) return t;
            System.out.println("No puede estar vacio");
        }
    }
}