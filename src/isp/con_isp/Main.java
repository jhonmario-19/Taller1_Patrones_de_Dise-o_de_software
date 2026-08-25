package isp.con_isp;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("===============================================================");
        System.out.println("     DEMO INTERACTIVA: CON ISP (Principio de Segregación)      ");
        System.out.println("===============================================================");

        System.out.println("Interfaces segregadas creadas:");
        System.out.println("- 'Imprimible'");
        System.out.println("- 'Escaneable'");
        System.out.println("- 'Faxeable'\n");

        System.out.println("Seleccione el dispositivo que desea utilizar:");
        System.out.println("1. Impresora Simple (Solo implementa 'Imprimible')");
        System.out.println("2. Impresora Multifuncional (Implementa 'Imprimible', 'Escaneable', 'Faxeable')");
        System.out.print("Opción (1-2): ");
        String devOpt = scanner.nextLine().trim();

        System.out.print("Nombre del documento: ");
        String doc = scanner.nextLine().trim();
        if (doc.isEmpty()) doc = "ContratoFinal.pdf";

        System.out.println();
        if (devOpt.equals("1")) {
            ImpresoraSimple simple = new ImpresoraSimple();
            System.out.println("-> Impresora Simple solo expone contratos que realmente soporta:");
            simple.imprimir(doc);
        } else {
            ImpresoraMultifuncional multi = new ImpresoraMultifuncional();
            System.out.println("-> Impresora Multifuncional ejecuta todas las interfaces:");
            multi.imprimir(doc);
            multi.escanear(doc);
            multi.enviarFax(doc, "+57 300 9876543");
        }

        System.out.println("\n[VENTAJA]: Los clientes no dependen de interfaces con métodos que no necesitan.");
    }
}
