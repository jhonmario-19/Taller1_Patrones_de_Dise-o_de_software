package lsp.sin_lsp;

/**
 * VIOLACIÓN DEL PRINCIPIO DE SUSTITUCIÓN DE LISKOV (LSP):
 * 
 * CuentaPlazoFijo es una subclase de CuentaBancaria, pero rompe el comportamiento
 * esperado del método `retirar()`. Al intentar retirar dinero, lanza una excepción
 * porque el dinero está bloqueado por un periodo de tiempo determinado.
 * 
 * Si un cliente o proceso espera una `CuentaBancaria`, no puede sustituirla
 * con `CuentaPlazoFijo` de forma segura sin romper la aplicación.
 */
public class CuentaPlazoFijo extends CuentaBancaria {
    private int mesesPlazo;

    public CuentaPlazoFijo(String numeroCuenta, double saldoInicial, int mesesPlazo) {
        super(numeroCuenta, saldoInicial);
        this.mesesPlazo = mesesPlazo;
    }

    @Override
    public void retirar(double monto) {
        // Rompe el contrato de la clase padre
        throw new UnsupportedOperationException(
            "ERROR [LSP]: No se puede retirar dinero de una Cuenta a Plazo Fijo (" + mesesPlazo + " meses) antes de su vencimiento."
        );
    }
}
