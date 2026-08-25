package lsp.con_lsp;

import java.util.List;

public class CajeroAutomatico {

    /**
     * Ahora este servicio solo opera sobre `CuentaRetirable`.
     * Cualquier subtipo de `CuentaRetirable` garantiza que no lanzará
     * UnsupportedOperationException, cumpliendo 100% con LSP.
     */
    public void procesarRetiros(List<CuentaRetirable> cuentas, double monto) {
        for (CuentaRetirable cuenta : cuentas) {
            System.out.println("Intentando retirar $" + monto + " de la cuenta " + cuenta.getNumeroCuenta() + "...");
            cuenta.retirar(monto);
        }
    }
}
