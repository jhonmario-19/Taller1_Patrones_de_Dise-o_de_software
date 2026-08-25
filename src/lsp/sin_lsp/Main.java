package lsp.sin_lsp;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("===============================================================");
        System.out.println("     DEMO INTERACTIVA: SIN LSP (Violación de Sustitución)      ");
        System.out.println("===============================================================");

        List<CuentaBancaria> listaCuentas = new ArrayList<>();
        listaCuentas.add(new CuentaAhorro("AHO-1001", 1500.0, 3.5));
        listaCuentas.add(new CuentaPlazoFijo("PF-2001", 5000.0, 12));

        System.out.println("Se tienen registradas en el sistema dos cuentas bajo el tipo 'CuentaBancaria':");
        System.out.println("1. CuentaAhorro (AHO-1001) - Saldo: $1500.0");
        System.out.println("2. CuentaPlazoFijo (PF-2001) - Saldo: $5000.0");

        System.out.print("\nIngrese monto que el cajero intentará retirar de CADA cuenta: $");
        double monto = 200.0;
        try {
            monto = Double.parseDouble(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Monto no válido, usando $200.0");
        }

        System.out.println("\nEjecutando proceso por lotes en CajeroAutomatico sobre List<CuentaBancaria>...\n");
        CajeroAutomatico cajero = new CajeroAutomatico();
        cajero.procesarRetiros(listaCuentas, monto);

        System.out.println("\n[PROBLEMA]: 'CuentaPlazoFijo' heredó de 'CuentaBancaria', pero al llamar a retirar()");
        System.out.println("rompió la sustitución de Liskov lanzando una excepción inesperada en tiempo de ejecución.");
    }
}
