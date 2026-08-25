package lsp.sin_lsp;

public class CuentaBancaria {
    protected String numeroCuenta;
    protected double saldo;

    public CuentaBancaria(String numeroCuenta, double saldoInicial) {
        this.numeroCuenta = numeroCuenta;
        this.saldo = saldoInicial;
    }

    public void depositar(double monto) {
        if (monto > 0) {
            saldo += monto;
            System.out.println("[" + numeroCuenta + "] Depósito exitoso de $" + monto + ". Saldo actual: $" + saldo);
        }
    }

    public void retirar(double monto) {
        if (monto <= saldo) {
            saldo -= monto;
            System.out.println("[" + numeroCuenta + "] Retiro exitoso de $" + monto + ". Saldo restante: $" + saldo);
        } else {
            System.out.println("[" + numeroCuenta + "] Fondos insuficientes para retirar $" + monto);
        }
    }

    public double getSaldo() {
        return saldo;
    }

    public String getNumeroCuenta() {
        return numeroCuenta;
    }
}
