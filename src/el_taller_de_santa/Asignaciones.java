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

public class Asignaciones {

    private int id;
    private int idNino;
    private int idRegalo;
    private String estado;

    private transient ArrayList<Asignaciones> listaAsignaciones = new ArrayList<>();
    private transient Scanner sc = new Scanner(System.in);
    private transient Gson gson = new Gson();
    private transient String ruta = System.getProperty("user.dir") + "/Datos/asignaciones.json";

    public Asignaciones() {}

    public Asignaciones(int id, int idNino, int idRegalo, String estado) {
        this.id = id;
        this.idNino = idNino;
        this.idRegalo = idRegalo;
        this.estado = estado;
    }

    public void cargarAsignaciones() {
        try {
            File archivo = new File(ruta);

            if (!archivo.exists()) {
                archivo.getParentFile().mkdirs();
                archivo.createNewFile();
                guardarAsignaciones();
                listaAsignaciones.clear();
                return;
            }

            FileReader fr = new FileReader(archivo);
            Asignaciones[] arreglo = gson.fromJson(fr, Asignaciones[].class);
            fr.close();

            listaAsignaciones.clear();

            if (arreglo != null) {
                for (Asignaciones a : arreglo) {
                    listaAsignaciones.add(a);
                }
            }

        } catch (Exception e) {
            listaAsignaciones.clear();
        }
    }

    private void guardarAsignaciones() {
        try {
            File archivo = new File(ruta);
            archivo.getParentFile().mkdirs();

            FileWriter fw = new FileWriter(archivo);
            gson.toJson(listaAsignaciones, fw);
            fw.close();

        } catch (IOException e) {}
    }

    public void asignarRegalo() {

        cargarAsignaciones();

        int id = leerEntero("Digite ID de asignacion: ");
        int idNino = leerEntero("Digite ID del nino: ");
        int idRegalo = leerEntero("Digite ID del regalo: ");
        String estado = leerTexto("Digite estado: ");

        Asignaciones nueva = new Asignaciones(id, idNino, idRegalo, estado);
        listaAsignaciones.add(nueva);

        guardarAsignaciones();
        System.out.println("Asignacion registrada.");
    }

    public void mostrarAsignaciones() {

        cargarAsignaciones();

        if (listaAsignaciones.isEmpty()) {
            System.out.println("No hay asignaciones");
            return;
        }

        for (Asignaciones a : listaAsignaciones) {
            System.out.println(
                "ID: " + a.id +
                " | Nino: " + a.idNino +
                " | Regalo: " + a.idRegalo +
                " | Estado: " + a.estado
            );
        }
    }

    public void buscarAsignacion() {

        cargarAsignaciones();

        int idBuscar = leerEntero("Digite ID a buscar: ");

        for (Asignaciones a : listaAsignaciones) {
            if (a.id == idBuscar) {
                System.out.println("ID: " + a.id);
                System.out.println("Nino: " + a.idNino);
                System.out.println("Regalo: " + a.idRegalo);
                System.out.println("Estado: " + a.estado);
                return;
            }
        }

        System.out.println("No existe asignacion.");
    }

    public void eliminarAsignacion() {

        cargarAsignaciones();

        int idEliminar = leerEntero("Digite ID a eliminar: ");

        for (int i = 0; i < listaAsignaciones.size(); i++) {
            if (listaAsignaciones.get(i).id == idEliminar) {
                listaAsignaciones.remove(i);
                guardarAsignaciones();
                System.out.println("Asignacion eliminada.");
                return;
            }
        }

        System.out.println("No encontrada.");
    }

    public void reporteAsignacionesDetallado(Ninos ninos, Regalos regalos) {

        cargarAsignaciones();

        if (listaAsignaciones.isEmpty()) {
            System.out.println("No hay asignaciones");
            return;
        }

        for (Asignaciones a : listaAsignaciones) {

            String nombreNino = ninos.obtenerNombrePorId(a.idNino);
            String nombreRegalo = regalos.obtenerNombrePorId(a.idRegalo);

            System.out.println(
                "ID: " + a.id +
                " | Nino: " + nombreNino +
                " | Regalo: " + nombreRegalo +
                " | Estado: " + a.estado
            );
        }
    }

    public boolean regaloAsignado(int idRegalo) {

        cargarAsignaciones();

        for (Asignaciones a : listaAsignaciones) {
            if (a.idRegalo == idRegalo) {
                return true;
            }
        }
        return false;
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