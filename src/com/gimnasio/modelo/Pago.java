package com.gimnasio.modelo;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Pago {
    private int idMiembro;
    private LocalDate fechaPago;
    private int cantidadCuotas;
    private double montoTotal;

    public Pago(int idMiembro, LocalDate fechaPago, int cantidadCuotas, double montoTotal)
    {
        this.idMiembro = idMiembro;
        this.fechaPago = fechaPago;
        this.cantidadCuotas = cantidadCuotas;
        this.montoTotal = montoTotal;
    }

    public int getIdMiembro() {
        return idMiembro;
    }

    public LocalDate getFechaPago() {
        return fechaPago;
    }

    public int getCantidadCuotas() {
        return cantidadCuotas;
    }

    public double getMontoTotal() {
        return montoTotal;
    }

    public void mostrarPago()
    {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        System.out.println("Pago - ID: " + idMiembro +
                ", Fecha: " + fechaPago.format(formatter) +
                ", Cuotas: " + cantidadCuotas +
                ", Monto: " +  montoTotal);
    }
}
