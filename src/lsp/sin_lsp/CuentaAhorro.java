package lsp.sin_lsp;

public class CuentaAhorro extends CuentaBancaria {
    private double tasaInteres;

    public CuentaAhorro(String numeroCuenta, double saldoInicial, double tasaInteres) {
        super(numeroCuenta, saldoInicial);
        this.tasaInteres = tasaInteres;
    }

    public void aplicarInteres() {
        double ganancia = saldo * (tasaInteres / 100);
        saldo += ganancia;
        System.out.println("[" + numeroCuenta + "] Interés aplicado: +$" + ganancia + ". Nuevo saldo: $" + saldo);
    }
}
