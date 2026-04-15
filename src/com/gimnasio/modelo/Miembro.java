package com.gimnasio.modelo;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;

public class Miembro
{
    private int id;
    private String nombre;
    private String plan;
    private LocalDate fechaInscripcion;
    private LocalDate ultimaCuota;
    private double mensualidad;

    public Miembro(int id, String nombre, String plan, LocalDate fechaInscripcion)
    {
        this.id = id;
        this.nombre = nombre;
        this.plan = plan.toLowerCase();
        this.fechaInscripcion = fechaInscripcion;

        if (this.plan.equals("premium"))
        {
            this.mensualidad = 700.0;
        } else
        {
            this.mensualidad = 500.0;
        }

        this.ultimaCuota = fechaInscripcion.withDayOfMonth(1);
    }

    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getPlan() {
        return plan;
    }

    public LocalDate getUltimaCuota() {
        return ultimaCuota;
    }

    public double getMensualidad() {
        return mensualidad;
    }

    public void setUltimaCuota(LocalDate ultimaCuota) {
        this.ultimaCuota = ultimaCuota;
    }

    public boolean cambiarPlan(String nuevoPlan)
    {
        if (nuevoPlan.equals("basico") || nuevoPlan.equals("premium"))
        {
            this.plan = nuevoPlan;
            this.mensualidad = nuevoPlan.equals("premium") ? 700.0 : 500.0;
            return true;
        }
        return false;
    }

    public int getMesesMora(LocalDate fechaActual)
    {
        if (ultimaCuota == null)
        {
            return (int) ChronoUnit.MONTHS.between(
                    fechaInscripcion.withDayOfMonth(1),
                    fechaActual.withDayOfMonth(1)
            );
        }
        LocalDate primeraCuotaVencida = ultimaCuota.plusMonths(1);
        if (fechaActual.isBefore(primeraCuotaVencida))
        {
            return 0;
        }
        return (int) ChronoUnit.MONTHS.between(
                primeraCuotaVencida.withDayOfMonth(1),
                fechaActual.withDayOfMonth(1)
        ) + 1;
    }

    public double getDeudaTotal(LocalDate fechaActual)
    {
        int mesesMora = getMesesMora(fechaActual);
        return mesesMora * mensualidad;
    }

    public LocalDate getProximoVencimiento()
    {
        if (ultimaCuota == null)
            return fechaInscripcion.withDayOfMonth(1);
        return ultimaCuota.plusMonths(1);
    }


    public boolean enMora(LocalDate fechaActual)
    {
        return getMesesMora(fechaActual) > 0;
    }


    public void mostrarEstado(LocalDate fechaActual)
    {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM/yyyy");
        System.out.println("\n---Estado de " + nombre + "---");
        System.out.println("ID: " + id);
        System.out.println("Plan: " + plan);
        System.out.println("Arancel mensual: C$" + mensualidad);

        if (ultimaCuota != null)
        {
            System.out.println("Su último pago es: " + ultimaCuota.format(formatter));
        } else {
            System.out.println("No se tiene registro de pago.");
        }
        System.out.println("Próxima cuota a vencer: " + getProximoVencimiento().format(formatter));

        if (enMora(fechaActual))  // ← Ahora sí funciona sin recursión
        {
            int mesesMora = getMesesMora(fechaActual);
            double deuda = getDeudaTotal(fechaActual);
            System.out.println("Meses con pago retrasado: " + mesesMora);
            System.out.println("Su deuda total equivale a C$: " + deuda);
            System.out.println("Estado: EN MORA");
        } else {
            System.out.println("Estado: AL DÍA");
        }
    }
}