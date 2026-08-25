package lsp.con_lsp;

/**
 * Clase base que solo contiene operaciones válidas para TODO tipo de cuenta bancaria.
 * Todas las cuentas admiten consultar saldo y depositar.
 */
public abstract class Cuenta {
    protected String numeroCuenta;
    protected double saldo;

    public Cuenta(String numeroCuenta, double saldoInicial) {
        this.numeroCuenta = numeroCuenta;
        this.saldo = saldoInicial;
    }

    public void depositar(double monto) {
        if (monto > 0) {
            saldo += monto;
            System.out.println("[" + numeroCuenta + "] Depósito de $" + monto + ". Saldo: $" + saldo);
        }
    }

    public double getSaldo() {
        return saldo;
    }

    public String getNumeroCuenta() {
        return numeroCuenta;
    }
}
