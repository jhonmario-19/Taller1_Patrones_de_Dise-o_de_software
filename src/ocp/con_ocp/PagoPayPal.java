package ocp.con_ocp;

public class PagoPayPal implements MetodoPago {
    private String emailUsuario;

    public PagoPayPal(String emailUsuario) {
        this.emailUsuario = emailUsuario;
    }

    @Override
    public void procesarPago(double monto) {
        System.out.println("[PayPal] Usuario: " + emailUsuario);
        System.out.println("[PayPal] Conectando con API de PayPal...");
        System.out.println("[PayPal] Débito de $" + monto + " procesado exitosamente.");
    }

    @Override
    public String getNombre() {
        return "PayPal";
    }
}
