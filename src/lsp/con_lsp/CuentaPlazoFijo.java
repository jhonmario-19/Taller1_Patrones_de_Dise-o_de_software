package lsp.con_lsp;

/**
 * CuentaPlazoFijo hereda de `Cuenta`, ya que admite depósitos y consulta de saldo,
 * pero NO hereda de `CuentaRetirable`, evitando forzar la implementación de un método
 * que viola su comportamiento natural.
 */
public class CuentaPlazoFijo extends Cuenta {
    private int mesesPlazo;
    private double tasaRendimiento;

    public CuentaPlazoFijo(String numeroCuenta, double saldoInicial, int mesesPlazo, double tasaRendimiento) {
        super(numeroCuenta, saldoInicial);
        this.mesesPlazo = mesesPlazo;
        this.tasaRendimiento = tasaRendimiento;
    }

    public void liquidarAlVencimiento() {
        double ganancia = saldo * (tasaRendimiento / 100);
        saldo += ganancia;
        System.out.println("[" + numeroCuenta + "] Plazo de " + mesesPlazo + " meses cumplido. Rendimiento: +$" 
                + ganancia + ". Saldo final liquidable: $" + saldo);
    }

    public int getMesesPlazo() {
        return mesesPlazo;
    }
}
