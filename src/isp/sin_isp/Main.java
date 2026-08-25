package isp.sin_isp;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("===============================================================");
        System.out.println("     DEMO INTERACTIVA: SIN ISP (Violación de Segregación)      ");
        System.out.println("===============================================================");

        System.out.println("Seleccione el dispositivo a probar (ambos implementan la 'Fat Interface' DispositivoMultifuncion):");
        System.out.println("1. Impresora Avanzada (Soporta imprimir, escanear y fax)");
        System.out.println("2. Impresora Simple (Solo imprime físicamente, pero obligada a implementar los demás)");
        System.out.print("Opción (1-2): ");
        String devOpt = scanner.nextLine().trim();

        DispositivoMultifuncion dispositivo = devOpt.equals("2") ? new ImpresoraSimple() : new ImpresoraAvanzada();

        System.out.println("\nSeleccione la acción a ejecutar:");
        System.out.println("1. Imprimir");
        System.out.println("2. Escanear");
        System.out.println("3. Enviar Fax");
        System.out.print("Opción (1-3): ");
        String accion = scanner.nextLine().trim();

        System.out.print("Nombre del documento: ");
        String doc = scanner.nextLine().trim();
        if (doc.isEmpty()) doc = "Reporte.pdf";

        System.out.println();
        try {
            switch (accion) {
                case "1":
                    dispositivo.imprimir(doc);
                    break;
                case "2":
                    dispositivo.escanear(doc);
                    break;
                case "3":
                    dispositivo.enviarFax(doc, "+57 300 1234567");
                    break;
                default:
                    System.out.println("Acción no válida.");
                    break;
            }
        } catch (UnsupportedOperationException e) {
            System.err.println("-> FALLO EN TIEMPO DE EJECUCIÓN: " + e.getMessage());
        }

        System.out.println("\n[PROBLEMA]: La interfaz sobrecargada obligó a 'ImpresoraSimple' a tener métodos que no puede realizar.");
    }
}
