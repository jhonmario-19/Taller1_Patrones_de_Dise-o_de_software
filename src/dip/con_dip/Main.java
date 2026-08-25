package dip.con_dip;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("===============================================================");
        System.out.println("   DEMO INTERACTIVA: CON DIP (Principio de Inversión Dep.)     ");
        System.out.println("===============================================================");

        System.out.print("Ingrese ID del pedido: ");
        String pedidoId = scanner.nextLine().trim();
        if (pedidoId.isEmpty()) pedidoId = "PED-8801";

        System.out.print("Ingrese monto total ($): ");
        double total = 350.0;
        try {
            total = Double.parseDouble(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Monto no válido, usando $350.0");
        }

        System.out.println("\nSeleccione el canal de notificación a inyectar:");
        System.out.println("1. Correo Electrónico (Email)");
        System.out.println("2. Mensaje de Texto (SMS)");
        System.out.println("3. WhatsApp Business");
        System.out.print("Opción (1-3): ");
        String opt = scanner.nextLine().trim();

        CanalNotificacion canal;
        String destinatario;

        switch (opt) {
            case "1":
                canal = new NotificacionEmail();
                System.out.print("Ingrese el correo electrónico: ");
                destinatario = scanner.nextLine().trim();
                if (destinatario.isEmpty()) destinatario = "maria.lopez@example.com";
                break;
            case "2":
                canal = new NotificacionSMS();
                System.out.print("Ingrese el número de celular para SMS: ");
                destinatario = scanner.nextLine().trim();
                if (destinatario.isEmpty()) destinatario = "573001234567";
                break;
            case "3":
                canal = new NotificacionWhatsApp();
                System.out.print("Ingrese el número para WhatsApp: ");
                destinatario = scanner.nextLine().trim();
                if (destinatario.isEmpty()) destinatario = "573117654321";
                break;
            default:
                canal = new NotificacionEmail();
                destinatario = "cliente@example.com";
                break;
        }

        System.out.println();
        // Inyectamos la abstracción a NotificadorPedido
        NotificadorPedido notificador = new NotificadorPedido(canal);
        notificador.confirmarPedido(pedidoId, destinatario, total);

        System.out.println("\n[VENTAJA]: 'NotificadorPedido' depende de la abstracción 'CanalNotificacion'.");
        System.out.println("Se pueden inyectar nuevos canales de notificación sin cambiar ni una línea de la lógica de pedidos.");
    }
}
