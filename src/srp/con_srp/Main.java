package srp.con_srp;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("===============================================================");
        System.out.println("   DEMO INTERACTIVA: CON SRP (Principio de Responsabilidad)   ");
        System.out.println("===============================================================");

        System.out.print("Ingrese el nombre del cliente: ");
        String cliente = scanner.nextLine().trim();
        if (cliente.isEmpty())
            cliente = "Carlos Gómez";

        System.out.print("Ingrese porcentaje de impuesto (ej. 19): ");
        double iva = 19.0;
        try {
            String ivaInput = scanner.nextLine().trim();
            if (!ivaInput.isEmpty())
                iva = Double.parseDouble(ivaInput);
        } catch (NumberFormatException e) {
            System.out.println("Valor no valido, usando 19%");
        }

        // 1. Instanciamos la clase de Dominio (Solo contiene lógica de factura)
        Factura factura = new Factura("FAC-001", cliente, iva);

        System.out.println("\n--- Ingrese los productos a facturar (escriba 'fin' en el producto para terminar) ---");
        int contador = 1;
        while (true) {
            System.out.print("Producto #" + contador + " (o 'fin'): ");
            String nombre = scanner.nextLine().trim();
            if (nombre.equalsIgnoreCase("fin") || nombre.isEmpty()) {
                if (contador == 1) {
                    factura.agregarItem(new Item("Producto General", 100.0));
                    System.out.println("Se agregó 1 producto por defecto ($100.0).");
                }
                break;
            }

            System.out.print("Precio de " + nombre + ": $");
            try {
                double precio = Double.parseDouble(scanner.nextLine().trim());
                factura.agregarItem(new Item(nombre, precio));
                contador++;
            } catch (NumberFormatException e) {
                System.out.println("Precio no válido. Intente de nuevo.");
            }
        }

        System.out.println("\n[1] Usando 'FacturaImpresora' (Clase especializada en presentación):");
        FacturaImpresora impresora = new FacturaImpresora();
        impresora.imprimir(factura);

        System.out.println("\n[2] Usando 'FacturaRepositorio' (Clase especializada en almacenamiento):");
        FacturaRepositorio repositorio = new FacturaRepositorio();
        repositorio.guardar(factura);

        System.out.println("\n[VENTAJA]: Cada clase tiene una sola razón para cambiar, codigo modular y limpio.");
    }
}
