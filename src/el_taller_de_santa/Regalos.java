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

public class Regalos {

    private int id;
    private String nombre;
    private String categoria;

    private transient ArrayList<Regalos> listaRegalos = new ArrayList<>();
    private transient Scanner sc = new Scanner(System.in);
    private transient Gson gson = new Gson();
    private transient String ruta = System.getProperty("user.dir") + "/Datos/regalos.json";

    public Regalos() {}

    public Regalos(int id, String nombre, String categoria) {
        this.id = id;
        this.nombre = nombre;
        this.categoria = categoria;
    }

    public void cargarRegalos() {
        try {
            File archivo = new File(ruta);

            if (!archivo.exists()) {
                archivo.getParentFile().mkdirs();
                archivo.createNewFile();
                guardarRegalos();
                listaRegalos.clear();
                return;
            }

            FileReader fr = new FileReader(archivo);
            Regalos[] arreglo = gson.fromJson(fr, Regalos[].class);
            fr.close();

            listaRegalos.clear();

            if (arreglo != null) {
                for (Regalos r : arreglo) {
                    listaRegalos.add(r);
                }
            }

        } catch (Exception e) {
            listaRegalos.clear();
        }
    }

    private void guardarRegalos() {
        try {
            File archivo = new File(ruta);
            archivo.getParentFile().mkdirs();

            FileWriter fw = new FileWriter(archivo);
            gson.toJson(listaRegalos, fw);
            fw.close();

        } catch (IOException e) {}
    }

    public void agregarRegalo() {
        cargarRegalos();

        int id = leerEntero("Digite ID: ");
        String nombre = leerTexto("Digite nombre: ");
        String categoria = leerTexto("Digite categoria: ");

        Regalos nuevo = new Regalos(id, nombre, categoria);
        listaRegalos.add(nuevo);

        guardarRegalos();
        System.out.println("Regalo agregado.");
    }

    public void mostrarRegalos() {
        cargarRegalos();

        if (listaRegalos.isEmpty()) {
            System.out.println("No hay regalos.");
            return;
        }

        for (Regalos r : listaRegalos) {
            System.out.println(
                "ID: " + r.id +
                " | Nombre: " + r.nombre +
                " | Categoria: " + r.categoria
            );
        }
    }

    public void buscarRegalo() {
        cargarRegalos();

        int idBuscar = leerEntero("Digite ID a buscar: ");

        for (Regalos r : listaRegalos) {
            if (r.id == idBuscar) {
                System.out.println("ID: " + r.id);
                System.out.println("Nombre: " + r.nombre);
                System.out.println("Categoria: " + r.categoria);
                return;
            }
        }

        System.out.println("No existe regalo con ese ID");
    }

    public void eliminarRegalo() {
        cargarRegalos();

        int idEliminar = leerEntero("Digite ID a eliminar: ");

        for (int i = 0; i < listaRegalos.size(); i++) {
            if (listaRegalos.get(i).id == idEliminar) {
                listaRegalos.remove(i);
                guardarRegalos();
                System.out.println("Regalo eliminado.");
                return;
            }
        }

        System.out.println("No se encontro regalo.");
    }

    public String obtenerNombrePorId(int idBuscado) {
        cargarRegalos();

        for (Regalos r : listaRegalos) {
            if (r.id == idBuscado) {
                return r.nombre;
            }
        }

        return "No encontrado";
    }

    public void reporteRegalosDisponibles(Asignaciones asignaciones) {
        cargarRegalos();

        if (listaRegalos.isEmpty()) {
            System.out.println("No hay regalos");
            return;
        }

        boolean hay = false;

        for (Regalos r : listaRegalos) {
            if (!asignaciones.regaloAsignado(r.id)) {
                System.out.println(
                    "ID: " + r.id +
                    " | Nombre: " + r.nombre +
                    " | Categoria: " + r.categoria
                );
                hay = true;
            }
        }

        if (!hay) {
            System.out.println("Todos los regalos estan asignados.");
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