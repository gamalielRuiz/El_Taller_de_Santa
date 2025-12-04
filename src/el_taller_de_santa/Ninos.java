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

public class Ninos {

    private int id;
    private String nombre;
    private int edad;
    private String comportamiento;

    private transient ArrayList<Ninos> listaNinos = new ArrayList<>();
    private transient Scanner sc = new Scanner(System.in);
    private transient Gson gson = new Gson();
    private transient String ruta = System.getProperty("user.dir") + "/Datos/ninos.json";

    public Ninos() {}

    public Ninos(int id, String nombre, int edad, String comportamiento) {
        this.id = id;
        this.nombre = nombre;
        this.edad = edad;
        this.comportamiento = comportamiento;
    }

    public void cargarNinos() {
        try {
            File archivo = new File(ruta);

            if (!archivo.exists()) {
                archivo.getParentFile().mkdirs();
                archivo.createNewFile();
                guardarNinos();
                listaNinos.clear();
                return;
            }

            FileReader fr = new FileReader(archivo);
            Ninos[] arreglo = gson.fromJson(fr, Ninos[].class);
            fr.close();

            listaNinos.clear();

            if (arreglo != null) {
                for (Ninos n : arreglo) {
                    listaNinos.add(n);
                }
            }

        } catch (Exception e) {
            listaNinos.clear();
        }
    }

    private void guardarNinos() {
        try {
            File archivo = new File(ruta);
            archivo.getParentFile().mkdirs();

            FileWriter fw = new FileWriter(archivo);
            gson.toJson(listaNinos, fw);
            fw.close();

        } catch (IOException e) {}
    }

    public void agregarNino() {
        cargarNinos();

        int id = leerEntero("Digite id: ");
        String nombre = leerTexto("Digite nombre: ");
        int edad = leerEntero("Digite edad: ");
        String comportamiento = leerTexto("Digite comportamiento: ");

        Ninos nuevo = new Ninos(id, nombre, edad, comportamiento);
        listaNinos.add(nuevo);

        guardarNinos();
        System.out.println("Nino agregado.");
    }

    public void mostrarNinos() {
        cargarNinos();

        if (listaNinos.isEmpty()) {
            System.out.println("No hay ninos.");
            return;
        }

        for (Ninos n : listaNinos) {
            System.out.println(
                "ID: " + n.id +
                " | Nombre: " + n.nombre +
                " | Edad: " + n.edad +
                " | Comportamiento: " + n.comportamiento
            );
        }
    }

    public void buscarNino() {
        cargarNinos();

        int idBuscar = leerEntero("Digite id a buscar: ");

        for (Ninos n : listaNinos) {
            if (n.id == idBuscar) {
                System.out.println("ID: " + n.id);
                System.out.println("Nombre: " + n.nombre);
                System.out.println("Edad: " + n.edad);
                System.out.println("Comportamiento: " + n.comportamiento);
                return;
            }
        }

        System.out.println("No existe nino con ese ID");
    }

    public void eliminarNino() {
        cargarNinos();

        int idEliminar = leerEntero("Digite id a eliminar: ");

        for (int i = 0; i < listaNinos.size(); i++) {
            if (listaNinos.get(i).id == idEliminar) {
                listaNinos.remove(i);
                guardarNinos();
                System.out.println("Nino eliminado.");
                return;
            }
        }

        System.out.println("Nino no encontrado.");
    }

    public String obtenerNombrePorId(int idBuscado) {
        cargarNinos();

        for (Ninos n : listaNinos) {
            if (n.id == idBuscado) {
                return n.nombre;
            }
        }

        return "No encontrado";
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