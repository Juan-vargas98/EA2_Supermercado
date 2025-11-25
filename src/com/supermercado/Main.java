package com.supermercado;

import com.supermercado.model.Cliente;
import com.supermercado.model.ClienteProducto;
import com.supermercado.model.Producto;
import com.supermercado.service.Cajera;

import java.util.Arrays;
import java.util.List;
import java.util.concurrent.*;

/**
 * Clase principal que crea los productos, clientes y ejecuta la simulación
 * usando un pool fijo de cajeras (ExecutorService).
 */
public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println("Simulación de cobro en supermercado con hilos y concurrencia\n");

        // 1) Crear productos
        Producto pan = new Producto("Pan", 1.20, 200);
        Producto leche = new Producto("Leche", 2.50, 350);
        Producto huevos = new Producto("Huevos", 3.10, 260);
        Producto arroz = new Producto("Arroz", 4.00, 300);
        Producto carne = new Producto("Carne", 12.00, 800);
        Producto verduras = new Producto("Verduras", 3.50, 400);
        Producto refresco = new Producto("Refresco", 2.00, 150);

        // 2) Crear clientes con ClienteProducto (producto + cantidad)
        Cliente c1 = new Cliente("Cliente-1", Arrays.asList(
                new ClienteProducto(pan, 1),
                new ClienteProducto(leche, 1),
                new ClienteProducto(huevos, 1)
        ));

        Cliente c2 = new Cliente("Cliente-2", Arrays.asList(
                new ClienteProducto(arroz, 1),
                new ClienteProducto(carne, 1)
        ));

        Cliente c3 = new Cliente("Cliente-3", Arrays.asList(
                new ClienteProducto(verduras, 1),
                new ClienteProducto(refresco, 1),
                new ClienteProducto(pan, 1),
                new ClienteProducto(leche, 1)
        ));

        Cliente c4 = new Cliente("Cliente-4", Arrays.asList(
                new ClienteProducto(huevos, 2),
                new ClienteProducto(refresco, 1)
        ));

        Cliente c5 = new Cliente("Cliente-5", Arrays.asList(
                new ClienteProducto(carne, 1),
                new ClienteProducto(verduras, 1)
        ));

        List<Cliente> clientes = Arrays.asList(c1, c2, c3, c4, c5);

        // 3) Configurar pool de cajeras
        int numCajeras = 3; // puedes cambiarlo
        ExecutorService pool = Executors.newFixedThreadPool(numCajeras);
        CompletionService<Double> completionService = new ExecutorCompletionService<>(pool);

        long inicioGlobal = System.currentTimeMillis();

        // 4) Enviar cada cliente como tarea
        int tareaId = 1;
        for (Cliente cliente : clientes) {
            String nombreCajera = "Cajera-" + ((tareaId % numCajeras) + 1);
            completionService.submit(new Cajera(nombreCajera, cliente));
            tareaId++;
        }

        // 5) Recoger resultados (en orden de finalización)
        double totalRecaudado = 0.0;
        for (int i = 0; i < clientes.size(); i++) {
            Future<Double> f = completionService.take(); // bloquea hasta que una tarea termine
            double subtotal = f.get(); // total del cliente procesado
            totalRecaudado += subtotal;
        }

        long finGlobal = System.currentTimeMillis();
        System.out.println("\n=====================================================");
        System.out.println("Tiempo total de procesamiento (global): " + (finGlobal - inicioGlobal) + " ms");
        System.out.printf("Total recaudado: $%.2f%n", totalRecaudado);

        pool.shutdown();
    }
}
