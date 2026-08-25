package srp.sin_srp;

import java.util.ArrayList;
import java.util.List;

/**
 * VIOLACIÓN DEL PRINCIPIO DE RESPONSABILIDAD ÚNICA (SRP):
 * 
 * La clase Factura tiene 3 responsabilidades distintas:
 * 1. Lógica de negocio de la factura (cálculo de totales e impuestos).
 * 2. Persistencia de datos (guardar en base de datos o simulación de almacenamiento).
 * 3. Presentación / Impresión (dar formato de texto y mostrar la factura).
 * 
 * Si cambia el motor de base de datos o el formato de impresión, esta clase debe modificarse.
 */
public class Factura {
    private String id;
    private String cliente;
    private List<String> items;
    private List<Double> precios;
    private double porcentajeImpuesto;

    public Factura(String id, String cliente, double porcentajeImpuesto) {
        this.id = id;
        this.cliente = cliente;
        this.porcentajeImpuesto = porcentajeImpuesto;
        this.items = new ArrayList<>();
        this.precios = new ArrayList<>();
    }

    public void agregarItem(String nombre, double precio) {
        items.add(nombre);
        precios.add(precio);
    }

    // Responsabilidad 1: Lógica de negocio (Cálculos)
    public double calcularSubtotal() {
        double subtotal = 0;
        for (double precio : precios) {
            subtotal += precio;
        }
        return subtotal;
    }

    public double calcularImpuesto() {
        return calcularSubtotal() * (porcentajeImpuesto / 100);
    }

    public double calcularTotal() {
        return calcularSubtotal() + calcularImpuesto();
    }

    // Responsabilidad 2: Persistencia (Almacenamiento)
    public void guardarEnBaseDeDatos() {
        System.out.println("[BD] Guardando factura #" + id + " del cliente " + cliente + " en MySQL/PostgreSQL...");
        System.out.println("[BD] Factura guardada con éxito.");
    }

    // Responsabilidad 3: Formato / Impresión / Notificación
    public void imprimirFactura() {
        System.out.println("========================================");
        System.out.println("            FACTURA DE VENTA            ");
        System.out.println("ID: " + id + " | Cliente: " + cliente);
        System.out.println("----------------------------------------");
        for (int i = 0; i < items.size(); i++) {
            System.out.printf("- %-25s $%.2f%n", items.get(i), precios.get(i));
        }
        System.out.println("----------------------------------------");
        System.out.printf("Subtotal:  $%.2f%n", calcularSubtotal());
        System.out.printf("Impuesto (%.1f%%): $%.2f%n", porcentajeImpuesto, calcularImpuesto());
        System.out.printf("Total:     $%.2f%n", calcularTotal());
        System.out.println("========================================");
    }

    public String getId() {
        return id;
    }

    public String getCliente() {
        return cliente;
    }
}
