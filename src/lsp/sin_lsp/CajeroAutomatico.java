package lsp.sin_lsp;

import java.util.List;

public class CajeroAutomatico {

    /**
     * Este método asume polimórficamente que cualquier `CuentaBancaria` puede realizar retiros.
     */
    public void procesarRetiros(List<CuentaBancaria> cuentas, double monto) {
        for (CuentaBancaria cuenta : cuentas) {
            System.out.println("Intentando retirar $" + monto + " de la cuenta " + cuenta.getNumeroCuenta() + "...");
            try {
                cuenta.retirar(monto);
            } catch (UnsupportedOperationException e) {
                System.err.println("-> ¡FALLO EN TIEMPO DE EJECUCIÓN!: " + e.getMessage());
            }
        }
    }
}
