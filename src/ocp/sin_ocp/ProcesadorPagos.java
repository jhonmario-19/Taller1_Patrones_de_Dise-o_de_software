package ocp.sin_ocp;

/**
 * VIOLACIÓN DEL PRINCIPIO ABIERTO/CERRADO (OCP):
 * 
 * Esta clase NO está cerrada para la modificación.
 * Cada vez que la empresa desea admitir un nuevo método de pago (ej. Criptomonedas, Apple Pay, PSE),
 * se debe modificar el código fuente de esta clase agregando nuevos `case` o `if/else`,
 * arriesgando romper la lógica existente y requiriendo re-testear todo.
 */
public class ProcesadorPagos {

    public void procesar(TipoPago tipo, double monto) {
        switch (tipo) {
            case TARJETA_CREDITO:
                System.out.println("[Tarjeta de Crédito] Validando número y CVV...");
                System.out.println("[Tarjeta de Crédito] Cobrando $" + monto + " con recargo del 3%...");
                System.out.println("[Tarjeta de Crédito] Pago aprobado exitosamente.");
                break;

            case PAYPAL:
                System.out.println("[PayPal] Redirigiendo a pasarela PayPal...");
                System.out.println("[PayPal] Cobrando $" + monto + " a cuenta PayPal...");
                System.out.println("[PayPal] Pago completado.");
                break;

            case TRANSFERENCIA_BANCARIA:
                System.out.println("[Transferencia] Generando código de referencia bancaria...");
                System.out.println("[Transferencia] Esperando confirmación de fondos por $" + monto + "...");
                System.out.println("[Transferencia] Transferencia confirmada.");
                break;

            default:
                throw new IllegalArgumentException("Método de pago no soportado: " + tipo);
        }
    }
}
