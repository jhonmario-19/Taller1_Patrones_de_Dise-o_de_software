package lsp.con_lsp;

/**
 * Subclase abstracta para cuentas que sí permiten retiros a demanda.
 * Cumple fielmente el principio de sustitución: cualquier clase que herede
 * de CuentaRetirable puede retirar dinero sin lanzar excepciones inesperadas.
 */
public abstract class CuentaRetirable extends Cuenta {

    public CuentaRetirable(String numeroCuenta, double saldoInicial) {
        super(numeroCuenta, saldoInicial);
    }

    public abstract boolean retirar(double monto);
}
