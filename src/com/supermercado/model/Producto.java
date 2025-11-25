package com.supermercado.model;

/**
 * Representa un producto con precio y tiempo de procesamiento (ms).
 */
public class Producto {
    private final String nombre;
    private final double precio;
    private final int tiempoProcesamientoMs;

    public Producto(String nombre, double precio, int tiempoProcesamientoMs) {
        this.nombre = nombre;
        this.precio = precio;
        this.tiempoProcesamientoMs = tiempoProcesamientoMs;
    }

    public String getNombre() { return nombre; }
    public double getPrecio() { return precio; }
    public int getTiempoProcesamientoMs() { return tiempoProcesamientoMs; }

    @Override
    public String toString() {
        return String.format("%s ($%.2f) - %d ms", nombre, precio, tiempoProcesamientoMs);
    }
}
