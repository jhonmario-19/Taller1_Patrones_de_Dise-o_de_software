package isp.sin_isp;

/**
 * Impresora económica y básica. Solo sabe imprimir.
 * Sin embargo, se ve forzada a implementar `escanear` y `enviarFax`.
 */
public class ImpresoraSimple implements DispositivoMultifuncion {

    @Override
    public void imprimir(String documento) {
        System.out.println("[Impresora Simple] Imprimiendo en blanco y negro: " + documento);
    }

    @Override
    public void escanear(String documento) {
        // Obligada a implementar un método que físicamente no soporta
        throw new UnsupportedOperationException("ERROR [ISP]: Esta impresora no tiene escáner integrado.");
    }

    @Override
    public void enviarFax(String documento, String telefono) {
        // Obligada a implementar un método que físicamente no soporta
        throw new UnsupportedOperationException("ERROR [ISP]: Esta impresora no cuenta con módulo de fax.");
    }
}
