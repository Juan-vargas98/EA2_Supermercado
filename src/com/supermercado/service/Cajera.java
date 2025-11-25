package com.supermercado.service;

import com.supermercado.model.Cliente;
import com.supermercado.model.ClienteProducto;

import java.util.concurrent.Callable;

/**
 * Cajera procesa las compras de un cliente.
 * Implementa Callable<Double> y retorna el total cobrado por ese cliente.
 */
public class Cajera implements Callable<Double> {
    private final String nombre;
    private final Cliente cliente;

    public Cajera(String nombre, Cliente cliente) {
        this.nombre = nombre;
        this.cliente = cliente;
    }

    @Override
    public Double call() throws Exception {
        long inicio = System.currentTimeMillis();
        double totalCliente = 0.0;

        System.out.println("-----------------------------------------------------");
        System.out.println("Cajera: " + nombre + " - Atendiendo " + cliente.getNombre());

        int idx = 1;
        for (ClienteProducto cp : cliente.getProductos()) {
            // Simula el tiempo por la cantidad de unidades del producto
            int tiempoProductoTotal = cp.getTiempoTotalMs();
            Thread.sleep(tiempoProductoTotal);

            System.out.println("  " + (idx++) + ") " + cp.toString());
            totalCliente += cp.getSubtotal();
        }

        long fin = System.currentTimeMillis();
        long tiempoClienteMs = fin - inicio;

        System.out.printf("%nTOTAL %s (cliente %s) = $%.2f - tiempo total cliente: %d ms%n",
                nombre, cliente.getNombre(), totalCliente, tiempoClienteMs);

        return totalCliente;
    }
}
