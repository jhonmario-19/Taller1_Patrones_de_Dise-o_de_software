package ocp.con_ocp;

public class PagoTarjetaCredito implements MetodoPago {
    private String numeroTarjeta;
    private String titular;

    public PagoTarjetaCredito(String numeroTarjeta, String titular) {
        this.numeroTarjeta = numeroTarjeta;
        this.titular = titular;
    }

    @Override
    public void procesarPago(double monto) {
        System.out.println("[Tarjeta de Crédito] Titular: " + titular + " | Tarjeta: **** **** **** " 
                + numeroTarjeta.substring(Math.max(0, numeroTarjeta.length() - 4)));
        System.out.println("[Tarjeta de Crédito] Cobrando $" + monto + " con recargo del 3%...");
        System.out.println("[Tarjeta de Crédito] Pago aprobado exitosamente.");
    }

    @Override
    public String getNombre() {
        return "Tarjeta de Crédito";
    }
}
