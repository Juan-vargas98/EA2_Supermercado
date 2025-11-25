package com.supermercado.model;

/**
 * Relación entre Cliente y Producto con cantidad.
 * Permite obtener subtotal y tiempo total por la cantidad.
 */
public class ClienteProducto {
    private final Producto producto;
    private final int cantidad;

    public ClienteProducto(Producto producto, int cantidad) {
        this.producto = producto;
        this.cantidad = Math.max(1, cantidad);
    }

    public Producto getProducto() { return producto; }
    public int getCantidad() { return cantidad; }

    public double getSubtotal() {
        return producto.getPrecio() * cantidad;
    }

    public int getTiempoTotalMs() {
        return producto.getTiempoProcesamientoMs() * cantidad;
    }

    @Override
    public String toString() {
        return String.format("%s x%d -> subtotal $%.2f (t=%d ms)",
                producto.getNombre(), cantidad, getSubtotal(), getTiempoTotalMs());
    }
}
