package dip.con_dip;

/**
 * APLICACION DEL PRINCIPIO DE INVERSION DE DEPENDENCIAS (DIP):
 * 
 * 1. Los modulos de alto nivel no deben depender de modulos de bajo nivel.
 * Ambos deben depender de abstracciones.
 * 2. Las abstracciones no deben depender de detalles.
 * Los detalles deben depender de abstracciones.
 * 
 * Aqui `NotificadorPedido` depende exclusivamente de `CanalNotificacion`.
 * La implementación concreta se inyecta mediante el constructor (Inyección de
 * Dependencias).
 */
public class NotificadorPedido {
    private CanalNotificacion canalNotificacion;

    // Inyección de dependencia por constructor
    public NotificadorPedido(CanalNotificacion canalNotificacion) {
        this.canalNotificacion = canalNotificacion;
    }

    public void setCanalNotificacion(CanalNotificacion canalNotificacion) {
        this.canalNotificacion = canalNotificacion;
    }

    public void confirmarPedido(String idPedido, String destinatario, double total) {
        String mensaje = "Su pedido #" + idPedido + " por un total de $" + total + " ha sido confirmado exitosamente.";
        System.out.println("-> Procesando confirmación de pedido #" + idPedido + "...");
        canalNotificacion.enviar(destinatario, mensaje);
    }
}
