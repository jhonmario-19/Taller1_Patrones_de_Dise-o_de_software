package dip.sin_dip;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("===============================================================");
        System.out.println("   DEMO INTERACTIVA: SIN DIP (Violación de Inversión Dep.)     ");
        System.out.println("===============================================================");

        System.out.print("Ingrese ID del pedido: ");
        String pedidoId = scanner.nextLine().trim();
        if (pedidoId.isEmpty()) pedidoId = "PED-8801";

        System.out.print("Ingrese el correo del cliente: ");
        String email = scanner.nextLine().trim();
        if (email.isEmpty()) email = "cliente@empresa.com";

        System.out.print("Ingrese monto total ($): ");
        double total = 199.99;
        try {
            total = Double.parseDouble(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Monto no válido, usando $199.99");
        }

        System.out.println();
        // NotificadorPedido internamente hace `new ServicioEmail()` de forma rígida
        NotificadorPedido notificador = new NotificadorPedido();
        notificador.confirmarPedido(pedidoId, email, total);

        System.out.println("\n[PROBLEMA]: Si el cliente ahora quiere notificaciones por SMS o WhatsApp,");
        System.out.println("debemos reescribir la clase 'NotificadorPedido' porque depende de 'ServicioEmail' directamente.");
    }
}
