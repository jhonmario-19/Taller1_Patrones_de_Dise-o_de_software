package isp.con_isp;

/**
 * Los dispositivos que soportan múltiples funciones componen las interfaces
 * necesarias sin sobrecargar a los dispositivos más sencillos.
 */
public class ImpresoraMultifuncional implements Imprimible, Escaneable, Faxeable {

    @Override
    public void imprimir(String documento) {
        System.out.println("[Multifuncional] Imprimiendo documento a color: " + documento);
    }

    @Override
    public void escanear(String documento) {
        System.out.println("[Multifuncional] Escaneando en alta resolución: " + documento);
    }

    @Override
    public void enviarFax(String documento, String telefono) {
        System.out.println("[Multifuncional] Transmitiendo fax al " + telefono + ": " + documento);
    }
}
