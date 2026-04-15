package com.gimnasio.main;

import com.gimnasio.modelo.Gym;
import com.gimnasio.modelo.Miembro;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class Main {
    private static Scanner scanner = new Scanner(System.in);
    private static Gym gimnasio = new Gym();
    private static DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    public static void main(String[] args) {
        System.out.println("🏋️‍♂️ SISTEMA DE GESTIÓN DE CUOTAS - GIMNASIO 🏋️‍♀️");

        int opcion;
        do {
            mostrarMenu();
            opcion = leerEntero("Seleccione una opción: ");

            switch (opcion) {
                case 1:
                    registrarMiembro();
                    break;
                case 2:
                    registrarPago();
                    break;
                case 3:
                    consultarMiembro();
                    break;
                case 4:
                    listarMorosos();
                    break;
                case 5:
                    System.out.println("👋 ¡Gracias por usar el sistema! Hasta luego.");
                    break;
                default:
                    System.out.println("❌ Opción no válida. Intente de nuevo.");
            }
        } while (opcion != 5);

        scanner.close();
    }

    private static void mostrarMenu() {
        System.out.println("\n=== MENÚ PRINCIPAL ===");
        System.out.println("1. Registrar miembro");
        System.out.println("2. Registrar pago");
        System.out.println("3. Consultar miembro");
        System.out.println("4. Listar morosos");
        System.out.println("5. Salir");
    }

    private static void registrarMiembro() {
        System.out.println("\n--- REGISTRAR NUEVO MIEMBRO ---");

        int id = leerEntero("ID del miembro: ");

        // Verificar si ya existe
        if (gimnasio.buscarMiembro(id) != null) {
            System.out.println("❌ Ya existe un miembro con ese ID.");
            return;
        }

        System.out.print("Nombre completo: ");
        String nombre = scanner.nextLine();

        String plan;
        do {
            System.out.print("Plan (basico/premium): ");
            plan = scanner.nextLine().toLowerCase();
            if (!plan.equals("basico") && !plan.equals("premium")) {
                System.out.println("❌ Plan inválido. Use 'basico' o 'premium'.");
            }
        } while (!plan.equals("basico") && !plan.equals("premium"));

        LocalDate fechaInscripcion = leerFecha("Fecha de inscripción (YYYY-MM-DD): ");

        Miembro nuevoMiembro = new Miembro(id, nombre, plan, fechaInscripcion);
        gimnasio.registrarMiembro(nuevoMiembro);
    }

    private static void registrarPago() {
        System.out.println("\n--- REGISTRAR PAGO ---");

        int id = leerEntero("ID del miembro: ");
        Miembro miembro = gimnasio.buscarMiembro(id);

        if (miembro == null) {
            System.out.println("No se encontró.");
            return;
        }

        System.out.println("Miembro: " + miembro.getNombre());
        System.out.println("Valor mensual: C$" + miembro.getMensualidad());

        LocalDate fechaPago = leerFecha("Fecha de pago (YYYY-MM-DD): ");
        int cantidadCuotas = leerEntero("Cantidad de cuotas a pagar: ");

        double montoTotal = cantidadCuotas * miembro.getMensualidad();
        System.out.println("Monto a pagar: C$" + montoTotal);

        System.out.print("Confirmar pago (s/n): ");
        String confirmacion = scanner.nextLine();

        if (confirmacion.equalsIgnoreCase("s")) {
            gimnasio.registrarPago(id, fechaPago, cantidadCuotas, montoTotal);
        } else {
            System.out.println("Pago cancelado.");
        }
    }

    private static void consultarMiembro() {
        System.out.println("\n--- CONSULTAR MIEMBRO ---");
        int id = leerEntero("ID del miembro: ");

        Miembro miembro = gimnasio.buscarMiembro(id);

        if (miembro == null) {
            System.out.println("No se encontró el miembro con ID " + id);
        } else {
            miembro.mostrarEstado(LocalDate.now());
        }
    }

    private static void listarMorosos() {
        gimnasio.listarMorosos(LocalDate.now());
    }


    private static int leerEntero(String mensaje) {
        System.out.print(mensaje);
        while (!scanner.hasNextInt()) {
            System.out.print("❌ Ingrese un número válido: ");
            scanner.next();
        }
        int valor = scanner.nextInt();
        scanner.nextLine(); // Limpiar buffer
        return valor;
    }

    private static LocalDate leerFecha(String mensaje) {
        LocalDate fecha = null;
        while (fecha == null) {
            System.out.print(mensaje);
            String fechaStr = scanner.nextLine();
            try {
                fecha = LocalDate.parse(fechaStr, formatter);
            } catch (DateTimeParseException e) {
                System.out.println("Formato de fecha inválido. Use YYYY-MM-DD");
            }
        }
        return fecha;
    }
}