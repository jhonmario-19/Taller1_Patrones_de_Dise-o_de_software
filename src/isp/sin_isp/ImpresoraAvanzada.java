package isp.sin_isp;

public class ImpresoraAvanzada implements DispositivoMultifuncion {

    @Override
    public void imprimir(String documento) {
        System.out.println("[Impresora Avanzada] Imprimiendo documento a color: " + documento);
    }

    @Override
    public void escanear(String documento) {
        System.out.println("[Impresora Avanzada] Escaneando a PDF en alta resolución: " + documento);
    }

    @Override
    public void enviarFax(String documento, String telefono) {
        System.out.println("[Impresora Avanzada] Enviando fax al " + telefono + ": " + documento);
    }
}
