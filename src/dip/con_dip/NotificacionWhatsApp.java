package dip.con_dip;

public class NotificacionWhatsApp implements CanalNotificacion {

    @Override
    public void enviar(String destinatario, String mensaje) {
        System.out.println("[WhatsApp Business API] Conectando con Meta Cloud API...");
        System.out.println("[WhatsApp Business API] Enviando mensaje a +" + destinatario + ": " + mensaje);
        System.out.println("[WhatsApp Business API] Mensaje con doble check azul.");
    }
}
