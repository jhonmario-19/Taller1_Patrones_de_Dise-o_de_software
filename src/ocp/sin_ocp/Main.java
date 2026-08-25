package ocp.sin_ocp;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("===============================================================");
        System.out.println("     DEMO INTERACTIVA: SIN OCP (Violación de Abierto/Cerrado)  ");
        System.out.println("===============================================================");

        System.out.print("Ingrese el monto a pagar ($): ");
        double monto = 100.0;
        try {
            monto = Double.parseDouble(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Monto no válido, usando $100.0");
        }

        System.out.println("\nSeleccione el método de pago hardcodeado en el enum:");
        System.out.println("1. Tarjeta de Crédito");
        System.out.println("2. PayPal");
        System.out.println("3. Transferencia Bancaria");
        System.out.print("Opción (1-3): ");
        String opcion = scanner.nextLine().trim();

        TipoPago tipo;
        switch (opcion) {
            case "1":
                tipo = TipoPago.TARJETA_CREDITO;
                break;
            case "2":
                tipo = TipoPago.PAYPAL;
                break;
            case "3":
                tipo = TipoPago.TRANSFERENCIA_BANCARIA;
                break;
            default:
                System.out.println("Opción no válida. Usando Tarjeta de Crédito por defecto.");
                tipo = TipoPago.TARJETA_CREDITO;
                break;
        }

        System.out.println();
        ProcesadorPagos procesador = new ProcesadorPagos();
        procesador.procesar(tipo, monto);

        System.out.println("\n[PROBLEMA]: Si deseamos soportar 'Criptomonedas' o 'PSE', nos vemos OBLIGADOS a");
        System.out.println("abrir y modificar el código de la clase 'ProcesadorPagos' para agregar nuevos 'case'.");
    }
}
