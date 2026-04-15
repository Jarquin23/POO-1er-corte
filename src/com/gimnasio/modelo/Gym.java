package com.gimnasio.modelo;
import java.util.ArrayList;
import java.time.LocalDate;

public class Gym {
    private ArrayList<Miembro> miembros;

    public Gym() {
        miembros = new ArrayList<>();
    }

    public void registrarMiembro(Miembro m) {
        miembros.add(m);
        System.out.println("Miembro registrado: " + m.getNombre());
    }

    public Miembro buscarMiembro(int id) {
        for (Miembro m : miembros) {
            if (m.getId() == id) {
                return m;
            }
        }
        return null;
    }

    public void registrarPago(int idMiembro, LocalDate fechaPago, int cantidadCuotas, double montoPagado) {
        Miembro m = buscarMiembro(idMiembro);

        if (m == null) {
            System.out.println("ERROR: Miembro no existe");
            return;
        }

        double montoEsperado = cantidadCuotas * m.getMensualidad();

        if (montoPagado != montoEsperado) {
            System.out.println("ERROR: Monto incorrecto");
            System.out.println("Esperado: " + montoEsperado);
            System.out.println("Pagado: " + montoPagado);
            return;
        }

        System.out.println("PAGO EXITOSO: " + cantidadCuotas + " cuotas de " + m.getMensualidad());
    }

    public void listarMorosos(LocalDate fechaActual) {
        System.out.println("\n=== MIEMBROS EN MORA ===");
        boolean hayMorosos = false;

        for (Miembro m : miembros) {
            if (m.enMora(fechaActual)) {
                hayMorosos = true;
                System.out.println("┌─────────────────────────");
                System.out.println("│ ID: " + m.getId());
                System.out.println("│ Nombre: " + m.getNombre());
                System.out.println("│ Deuda: C$" + m.getDeudaTotal(fechaActual));
                System.out.println("│ Meses en mora: " + m.getMesesMora(fechaActual));
                System.out.println("└─────────────────────────");
            }
        }

        if (!hayMorosos) {
            System.out.println("🎉 No hay miembros en mora. ¡Todo al día!");
        }
    }
}