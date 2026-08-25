package ocp.con_ocp;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("===============================================================");
        System.out.println("     DEMO INTERACTIVA: CON OCP (Principio Abierto/Cerrado)     ");
        System.out.println("===============================================================");

        System.out.print("Ingrese el monto a pagar ($): ");
        double monto = 250.0;
        try {
            monto = Double.parseDouble(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Monto no válido, usando $250.0");
        }

        System.out.println("\nSeleccione el método de pago (extensible sin modificar el procesador):");
        System.out.println("1. Tarjeta de Crédito");
        System.out.println("2. PayPal");
        System.out.println("3. Criptomoneda (Nueva extensión añadida sin tocar ProcesadorPagos)");
        System.out.print("Opción (1-3): ");
        String opcion = scanner.nextLine().trim();

        MetodoPago metodoPago;
        switch (opcion) {
            case "1":
                System.out.print("Ingrese nombre del titular de la tarjeta: ");
                String titular = scanner.nextLine().trim();
                if (titular.isEmpty()) titular = "Laura Martínez";
                metodoPago = new PagoTarjetaCredito("4532112233445566", titular);
                break;
            case "2":
                System.out.print("Ingrese email de PayPal: ");
                String email = scanner.nextLine().trim();
                if (email.isEmpty()) email = "laura@example.com";
                metodoPago = new PagoPayPal(email);
                break;
            case "3":
                System.out.print("Ingrese red de la Criptomoneda (ej. Ethereum, Bitcoin, Solana): ");
                String red = scanner.nextLine().trim();
                if (red.isEmpty()) red = "Ethereum";
                metodoPago = new PagoCriptomoneda("0x71C...3a9B", red);
                break;
            default:
                System.out.println("Opción no válida. Usando Tarjeta de Crédito por defecto.");
                metodoPago = new PagoTarjetaCredito("4532112233445566", "Laura Martínez");
                break;
        }

        System.out.println();
        ProcesadorPagos procesador = new ProcesadorPagos();
        procesador.procesar(metodoPago, monto);

        System.out.println("[VENTAJA]: 'ProcesadorPagos' está CERRADO para modificación y ABIERTO para extensión.");
        System.out.println("Pudimos procesar 'PagoCriptomoneda' sin tener que tocar ni una sola línea de 'ProcesadorPagos'.");
    }
}
