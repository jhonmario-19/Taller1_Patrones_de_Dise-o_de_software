package lsp.con_lsp;

public class CuentaAhorro extends CuentaRetirable {
    private double tasaInteres;

    public CuentaAhorro(String numeroCuenta, double saldoInicial, double tasaInteres) {
        super(numeroCuenta, saldoInicial);
        this.tasaInteres = tasaInteres;
    }

    @Override
    public boolean retirar(double monto) {
        if (monto > 0 && monto <= saldo) {
            saldo -= monto;
            System.out.println("[" + numeroCuenta + "] Retiro exitoso de $" + monto + ". Saldo restante: $" + saldo);
            return true;
        }
        System.out.println("[" + numeroCuenta + "] Fondos insuficientes para retirar $" + monto);
        return false;
    }

    public void aplicarInteres() {
        double ganancia = saldo * (tasaInteres / 100);
        saldo += ganancia;
        System.out.println("[" + numeroCuenta + "] Interés aplicado: +$" + ganancia + ". Nuevo saldo: $" + saldo);
    }
}
