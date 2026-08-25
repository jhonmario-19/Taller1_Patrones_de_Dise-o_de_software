package isp.sin_isp;

/**
 * VIOLACIÓN DEL PRINCIPIO DE SEGREGACIÓN DE INTERFACES (ISP):
 * 
 * Esta interfaz es "demasiado grande" (fat interface).
 * Agrupa funciones de impresión, escaneo y fax en un solo contrato,
 * obligando a las clases que solo hacen una cosa a implementar métodos que no necesitan.
 */
public interface DispositivoMultifuncion {
    void imprimir(String documento);
    void escanear(String documento);
    void enviarFax(String documento, String telefono);
}
