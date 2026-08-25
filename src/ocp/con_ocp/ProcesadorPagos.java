package ocp.con_ocp;

/**
 * APLICACIÓN DEL PRINCIPIO ABIERTO/CERRADO (OCP):
 * 
 * Esta clase está CERRADA para la modificación (no necesita cambiar su código
 * cada vez que se agrega una nueva forma de pago),
 * y ABIERTA para la extensión (podemos crear cuantas clases implementen `MetodoPago`
 * queramos y pasarlas aquí sin tocar una sola línea de ProcesadorPagos).
 */
public class ProcesadorPagos {

    public void procesar(MetodoPago metodoPago, double monto) {
        System.out.println("-> Iniciando cobro de $" + monto + " con método: " + metodoPago.getNombre());
        metodoPago.procesarPago(monto);
        System.out.println("-> Cobro finalizado con éxito.\n");
    }
}
