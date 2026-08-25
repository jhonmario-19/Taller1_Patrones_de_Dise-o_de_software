package srp.con_srp;

/**
 * RESPONSABILIDAD: Formato y visualización/impresión de la factura.
 * Si el cliente pide un formato HTML, PDF o cambio de diseño en consola,
 * solo se modifica esta clase.
 */
public class FacturaImpresora {

    public void imprimir(Factura factura) {
        System.out.println("========================================");
        System.out.println("            FACTURA DE VENTA            ");
        System.out.println("ID: " + factura.getId() + " | Cliente: " + factura.getCliente());
        System.out.println("----------------------------------------");
        for (Item item : factura.getItems()) {
            System.out.printf("- %-25s $%.2f%n", item.getNombre(), item.getPrecio());
        }
        System.out.println("----------------------------------------");
        System.out.printf("Subtotal:  $%.2f%n", factura.calcularSubtotal());
        System.out.printf("Impuesto (%.1f%%): $%.2f%n", factura.getPorcentajeImpuesto(), factura.calcularImpuesto());
        System.out.printf("Total:     $%.2f%n", factura.calcularTotal());
        System.out.println("========================================");
    }
}
