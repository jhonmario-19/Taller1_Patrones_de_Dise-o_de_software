package srp.con_srp;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * APLICACIÓN DEL PRINCIPIO DE RESPONSABILIDAD ÚNICA (SRP):
 * 
 * La clase Factura tiene UNA ÚNICA responsabilidad:
 * Gestionar la información de la factura y calcular sus montos (lógica de negocio del dominio).
 * 
 * Ya no se encarga de guardar datos ni de imprimirlos.
 */
public class Factura {
    private String id;
    private String cliente;
    private List<Item> items;
    private double porcentajeImpuesto;

    public Factura(String id, String cliente, double porcentajeImpuesto) {
        this.id = id;
        this.cliente = cliente;
        this.porcentajeImpuesto = porcentajeImpuesto;
        this.items = new ArrayList<>();
    }

    public void agregarItem(Item item) {
        items.add(item);
    }

    public double calcularSubtotal() {
        double subtotal = 0;
        for (Item item : items) {
            subtotal += item.getPrecio();
        }
        return subtotal;
    }

    public double calcularImpuesto() {
        return calcularSubtotal() * (porcentajeImpuesto / 100);
    }

    public double calcularTotal() {
        return calcularSubtotal() + calcularImpuesto();
    }

    public String getId() {
        return id;
    }

    public String getCliente() {
        return cliente;
    }

    public double getPorcentajeImpuesto() {
        return porcentajeImpuesto;
    }

    public List<Item> getItems() {
        return Collections.unmodifiableList(items);
    }
}
