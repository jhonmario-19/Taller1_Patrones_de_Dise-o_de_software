package dip.con_dip;

public class NotificacionSMS implements CanalNotificacion {

    @Override
    public void enviar(String destinatario, String mensaje) {
        System.out.println("[SMS Gateway] Conectando con API de telefonía móvil...");
        System.out.println("[SMS Gateway] Enviando SMS al número " + destinatario + ": " + mensaje);
        System.out.println("[SMS Gateway] Mensaje SMS entregado a red celular.");
    }
}
