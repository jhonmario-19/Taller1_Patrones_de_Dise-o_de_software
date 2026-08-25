package isp.con_isp;

/**
 * APLICACIÓN DEL PRINCIPIO DE SEGREGACIÓN DE INTERFACES (ISP):
 * ImpresoraSimple implementa ÚNICAMENTE la interfaz que le corresponde (`Imprimible`).
 * No tiene que preocuparse por métodos de escaneo ni fax.
 */
public class ImpresoraSimple implements Imprimible {

    @Override
    public void imprimir(String documento) {
        System.out.println("[Impresora Simple] Imprimiendo en blanco y negro: " + documento);
    }
}
