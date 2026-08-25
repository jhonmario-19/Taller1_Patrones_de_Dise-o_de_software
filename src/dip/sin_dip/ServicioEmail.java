package dip.sin_dip;

/**
 * Modulo de bajo nivel: Detalles tecnicos del envio de correo.
 */
public class ServicioEmail {

    public void enviarCorreo(String email, String mensaje) {
        System.out.println("[Email SMTP] Conectando a servidor mail.empresa.com...");
        System.out.println("[Email SMTP] Enviando a <" + email + ">: " + mensaje);
        System.out.println("[Email SMTP] Correo entregado.");
    }
}
