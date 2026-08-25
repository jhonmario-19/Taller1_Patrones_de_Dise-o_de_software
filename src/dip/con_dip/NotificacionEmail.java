package dip.con_dip;

public class NotificacionEmail implements CanalNotificacion {

    @Override
    public void enviar(String destinatario, String mensaje) {
        System.out.println("[Email SMTP] Conectando con servidor mail.empresa.com...");
        System.out.println("[Email SMTP] Enviando a <" + destinatario + ">: " + mensaje);
        System.out.println("[Email SMTP] Correo entregado exitosamente.");
    }
}
