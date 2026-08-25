package lsp.con_lsp;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("===============================================================");
        System.out.println("     DEMO INTERACTIVA: CON LSP (Principio de Sustitución)      ");
        System.out.println("===============================================================");

        System.out.println("Jerarquía refactorizada con LSP:");
        System.out.println("- 'Cuenta' (Base para cualquier cuenta: saldo, depósitos)");
        System.out.println("- 'CuentaRetirable' (Solo cuentas que legal y técnicamente permiten retiros)");
        System.out.println("- 'CuentaPlazoFijo' (Hereda de Cuenta, no de CuentaRetirable)\n");

        List<CuentaRetirable> cuentasParaCajero = new ArrayList<>();
        cuentasParaCajero.add(new CuentaAhorro("AHO-1001", 1500.0, 3.5));

        System.out.print("Ingrese monto a retirar en el cajero de las cuentas retirables: $");
        double monto = 200.0;
        try {
            monto = Double.parseDouble(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Monto no válido, usando $200.0");
        }

        System.out.println("\n[1] El CajeroAutomatico solo acepta List<CuentaRetirable>:");
        CajeroAutomatico cajero = new CajeroAutomatico();
        cajero.procesarRetiros(cuentasParaCajero, monto);

        System.out.println("\n[2] Operando con CuentaPlazoFijo según su propio ciclo de vida (sin fingir ser retirable):");
        CuentaPlazoFijo plazoFijo = new CuentaPlazoFijo("PF-2001", 5000.0, 12, 8.5);
        plazoFijo.depositar(500.0);
        plazoFijo.liquidarAlVencimiento();

        System.out.println("\n[VENTAJA]: Todo subtipo sustituye a su tipo base sin romper contratos ni lanzar errores.");
    }
}
