package srp.con_srp;

/**
 * RESPONSABILIDAD: Persistencia de datos de la factura.
 * Si cambiamos de base de datos relacional a NoSQL o almacenamiento en la nube,
 * solo modificamos esta clase (o sus implementaciones).
 */
public class FacturaRepositorio {

    public void guardar(Factura factura) {
        System.out.println("[Repositorio] Conectando a Base de Datos...");
        System.out.println("[Repositorio] Guardando factura #" + factura.getId() 
                + " perteneciente a '" + factura.getCliente() + "' con total $" 
                + String.format("%.2f", factura.calcularTotal()) + ".");
        System.out.println("[Repositorio] Registro completado satisfactoriamente.");
    }
}
