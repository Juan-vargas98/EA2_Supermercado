# EA2 – Optimización del Proceso de Cobro en un Supermercado  
### Simulación concurrente con Java, hilos y ExecutorService

---

## 📌 Descripción General  

Este proyecto implementa una **simulación del proceso de cobro en un supermercado**, aplicando los conceptos de **concurrencia y multihilos en Java** según las instrucciones del caso de estudio oficial.

La aplicación permite:

- Manejo de **múltiples cajeras atendiendo clientes simultáneamente**
- Procesamiento individual de cada producto comprado por cada cliente
- Cálculo del **tiempo total por cliente**
- Cálculo del **tiempo total global del sistema**
- Obtención del **total recaudado**
- Impresión detallada de cada compra
- Uso de **ExecutorService (pool de hilos)** para la concurrencia real

---

## 📁 Estructura del Proyecto

EA2_Supermercado/
├── src/
│   └── com/supermercado/
│       ├── model/
│       │   ├── Producto.java
│       │   ├── ClienteProducto.java
│       │   └── Cliente.java
│       ├── service/
│       │   └── Cajera.java
│       └── Main.java
├── Caso_de_Estudio.pdf
├── README.md
└── out/   (se genera al compilar)

---

## ▶️ Cómo Ejecutar el Proyecto

### **1. COMPILAR**

javac -d out -sourcepath src src/com/supermercado/Main.java

---

### **2. EJECUTAR**

java -cp out com.supermercado.Main

---

## 🔧 Configurar Número de Cajeras

En Main.java:

int numCajeras = 3;

---

## 🧪 Ejemplo de salida

Cajera-2 - Atendiendo Cliente-1
  Pan -> $1.20 procesado en 205 ms
  Leche -> $2.50 procesado en 368 ms
  Huevos -> $3.10 procesado en 259 ms

TOTAL Cajera-2 = $6.80 - tiempo cliente: 872 ms
Tiempo total global: 2350 ms
Total recaudado: $55.70

---

## 🛠 Subir a GitHub

git init
git add .
git commit -m "EA2 - Simulación"
git branch -M main
git remote add origin https://github.com/Juan-vargas98/EA2_Supermercado
git push -u origin main

---

## ✔ Autor
Juan Ignacio Vargas Ortiz 
