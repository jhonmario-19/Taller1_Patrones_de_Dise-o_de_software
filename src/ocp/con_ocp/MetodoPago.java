package ocp.con_ocp;

/**
 * Interfaz base para los métodos de pago.
 * Permite extender nuevos métodos de pago sin alterar el código que los procesa.
 */
public interface MetodoPago {
    void procesarPago(double monto);
    String getNombre();
}
