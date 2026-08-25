package ocp.con_ocp;

public class PagoCriptomoneda implements MetodoPago {
    private String billeteraDestino;
    private String red;

    public PagoCriptomoneda(String billeteraDestino, String red) {
        this.billeteraDestino = billeteraDestino;
        this.red = red;
    }

    @Override
    public void procesarPago(double monto) {
        System.out.println("[Criptomoneda] Red: " + red + " | Billetera: " + billeteraDestino);
        System.out.println("[Criptomoneda] Esperando confirmaciones en Blockchain para $" + monto + " USD...");
        System.out.println("[Criptomoneda] Transacción confirmada en el bloque #840219.");
    }

    @Override
    public String getNombre() {
        return "Criptomoneda (" + red + ")";
    }
}
