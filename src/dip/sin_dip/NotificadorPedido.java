package dip.sin_dip;

/**
 * VIOLACIÓN DEL PRINCIPIO DE INVERSIÓN DE DEPENDENCIAS (DIP):
 * 
 * Este módulo de alto nivel (lógica de negocio sobre pedidos) depende
 * DIRECTAMENTE de un módulo de bajo nivel (`ServicioEmail`).
 * 
 * Está fuertemente acoplado:
 * 1. Instancia `ServicioEmail` directamente con `new`.
 * 2. Si se desea cambiar a notificaciones por SMS, WhatsApp o Slack,
 *    esta clase debe modificarse.
 * 3. Dificulta las pruebas unitarias (no se puede mockear fácilmente).
 */
public class NotificadorPedido {
    private ServicioEmail servicioEmail;

    public NotificadorPedido() {
        // Acoplamiento fuerte: dependencia concreta instanciada directamente
        this.servicioEmail = new ServicioEmail();
    }

    public void confirmarPedido(String idPedido, String destinatarioEmail, double total) {
        String mensaje = "Su pedido #" + idPedido + " por un total de $" + total + " ha sido confirmado exitosamente.";
        System.out.println("-> Procesando confirmación de pedido #" + idPedido + "...");
        servicioEmail.enviarCorreo(destinatarioEmail, mensaje);
    }
}
