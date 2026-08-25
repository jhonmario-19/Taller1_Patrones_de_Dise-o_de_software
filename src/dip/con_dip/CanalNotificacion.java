package dip.con_dip;

/**
 * Abstraccion de la que dependen tanto los modulos de alto nivel
 * como los modulos de bajo nivel.
 */
public interface CanalNotificacion {
    void enviar(String destinatario, String mensaje);
}
