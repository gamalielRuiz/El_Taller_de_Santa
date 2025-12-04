/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package el_taller_de_santa;

import java.util.Scanner;

public class Sistema {

    private Scanner sc = new Scanner(System.in);

    private Usuarios usuarios = new Usuarios();
    private Regalos regalos = new Regalos();
    private Ninos ninos = new Ninos();
    private Asignaciones asignaciones = new Asignaciones();

    public Sistema() {
        // Carga inicial de datos
        usuarios.cargarUsuarios();
        regalos.cargarRegalos();
        ninos.cargarNinos();
        asignaciones.cargarAsignaciones();
    }

    public void iniciar() {

        String op = "";

        while (!op.equals("0")) {

            System.out.println("\n=== Menu Principal ===");
            System.out.println("1. Usuarios");
            System.out.println("2. Regalos");
            System.out.println("3. Ninos");
            System.out.println("4. Asignaciones");
            System.out.println("5. Reportes");
            System.out.println("0. Salir");
            System.out.print("Opcion: ");

            op = sc.nextLine();

            if (op.equals("1")) {
                menuUsuarios();
            } else if (op.equals("2")) {
                menuRegalos();
            } else if (op.equals("3")) {
                menuNinos();
            } else if (op.equals("4")) {
                menuAsignaciones();
            } else if (op.equals("5")) {
                menuReportes();
            } else if (!op.equals("0")) {
                System.out.println("Opcion no valida");
            }
        }

        System.out.println("Saliendo...");
    }

    private void menuUsuarios() {
        String op = "";

        while (!op.equals("0")) {

            System.out.println("\n=== Menu de Usuarios ===");
            System.out.println("1. Registrar usuario");
            System.out.println("2. Ver usuarios");
            System.out.println("3. Buscar usuario");
            System.out.println("4. Eliminar usuario");
            System.out.println("0. Volver");
            System.out.print("Opcion: ");

            op = sc.nextLine();

            if (op.equals("1")) {
                usuarios.registrarUsuario();
            } else if (op.equals("2")) {
                usuarios.mostrarUsuarios();
            } else if (op.equals("3")) {
                usuarios.buscarUsuario();
            } else if (op.equals("4")) {
                usuarios.eliminarUsuario();
            } else if (!op.equals("0")) {
                System.out.println("Opcion no valida");
            }
        }
    }

    private void menuRegalos() {
        String op = "";

        while (!op.equals("0")) {

            System.out.println("\n=== Menu de Regalos ===");
            System.out.println("1. Agregar regalo");
            System.out.println("2. Ver regalos");
            System.out.println("3. Buscar regalo");
            System.out.println("4. Eliminar regalo");
            System.out.println("0. Volver");
            System.out.print("Opcion: ");

            op = sc.nextLine();

            if (op.equals("1")) {
                regalos.agregarRegalo();
            } else if (op.equals("2")) {
                regalos.mostrarRegalos();
            } else if (op.equals("3")) {
                regalos.buscarRegalo();
            } else if (op.equals("4")) {
                regalos.eliminarRegalo();
            } else if (!op.equals("0")) {
                System.out.println("Opcion no valida");
            }
        }
    }

    private void menuNinos() {
        String op = "";

        while (!op.equals("0")) {

            System.out.println("\n=== Menu de Ninos ===");
            System.out.println("1. Agregar nino");
            System.out.println("2. Ver ninos");
            System.out.println("3. Buscar nino");
            System.out.println("4. Eliminar nino");
            System.out.println("0. Volver");
            System.out.print("Opcion: ");

            op = sc.nextLine();

            if (op.equals("1")) {
                ninos.agregarNino();
            } else if (op.equals("2")) {
                ninos.mostrarNinos();
            } else if (op.equals("3")) {
                ninos.buscarNino();
            } else if (op.equals("4")) {
                ninos.eliminarNino();
            } else if (!op.equals("0")) {
                System.out.println("Opcion no valida");
            }
        }
    }

    private void menuAsignaciones() {
        String op = "";

        while (!op.equals("0")) {

            System.out.println("\n=== Menu de Asignaciones ===");
            System.out.println("1. Asignar regalo");
            System.out.println("2. Ver asignaciones");
            System.out.println("3. Buscar asignacion");
            System.out.println("4. Eliminar asignacion");
            System.out.println("5. Reporte detallado");
            System.out.println("0. Volver");
            System.out.print("Opcion: ");

            op = sc.nextLine();

            if (op.equals("1")) {
                asignaciones.asignarRegalo();
            } else if (op.equals("2")) {
                asignaciones.mostrarAsignaciones();
            } else if (op.equals("3")) {
                asignaciones.buscarAsignacion();
            } else if (op.equals("4")) {
                asignaciones.eliminarAsignacion();
            } else if (op.equals("5")) {

                // recargar datos antes del reporte
                ninos.cargarNinos();
                regalos.cargarRegalos();
                asignaciones.cargarAsignaciones();

                asignaciones.reporteAsignacionesDetallado(ninos, regalos);

            } else if (!op.equals("0")) {
                System.out.println("Opcion no valida");
            }
        }
    }

    private void menuReportes() {
        String op = "";

        while (!op.equals("0")) {

            System.out.println("\n=== Menu de Reportes ===");
            System.out.println("1. Regalos disponibles");
            System.out.println("2. Asignaciones detalladas");
            System.out.println("0. Volver");
            System.out.print("Opcion: ");

            op = sc.nextLine();

            if (op.equals("1")) {

                regalos.cargarRegalos();
                asignaciones.cargarAsignaciones();

                regalos.reporteRegalosDisponibles(asignaciones);

            } else if (op.equals("2")) {

                ninos.cargarNinos();
                regalos.cargarRegalos();
                asignaciones.cargarAsignaciones();

                asignaciones.reporteAsignacionesDetallado(ninos, regalos);

            } else if (!op.equals("0")) {
                System.out.println("Opcion no valida");
            }
        }
    }
}