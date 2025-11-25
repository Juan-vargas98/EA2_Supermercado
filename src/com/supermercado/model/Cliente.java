package com.supermercado.model;

import java.util.List;

/**
 * Representa un cliente que trae una lista de ClienteProducto (producto + cantidad).
 */
public class Cliente {
    private final String nombre;
    private final List<ClienteProducto> productos;

    public Cliente(String nombre, List<ClienteProducto> productos) {
        this.nombre = nombre;
        this.productos = productos;
    }

    public String getNombre() { return nombre; }
    public List<ClienteProducto> getProductos() { return productos; }
}
