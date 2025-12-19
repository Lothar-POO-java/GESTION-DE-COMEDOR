package com.unsch.comedor.domain.model;

import java.time.LocalTime;

public class Turno {
    private String nombre;
    private LocalTime horaInicioVenta;
    private LocalTime horaFinVenta;
    private double precio;
    private int stock;

    public Turno(String nombre, int horaInicio, int horaFin, double precio, int stock) {
        this.nombre = nombre;
        this.horaInicioVenta = LocalTime.of(horaInicio - 1, 0);
        this.horaFinVenta = LocalTime.of(horaFin, 0);
        this.precio = precio;
        this.stock = stock;
    }

    public boolean esHoraVenta(LocalTime horaActual) {
        return (horaActual.equals(horaInicioVenta) || horaActual.isAfter(horaInicioVenta)) &&
               horaActual.isBefore(horaFinVenta);
    }

    public boolean hayStock() { return stock > 0; }
    public void descontarStock() { if (stock > 0) stock--; }
    public void reponerStock(int cantidad) { this.stock += cantidad; }

    public String getNombre() { return nombre; }
    public double getPrecio() { return precio; }
    public int getStock() { return stock; }
    public String getHorarioVenta() { return horaInicioVenta + " - " + horaFinVenta; }
}