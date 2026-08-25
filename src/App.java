import java.util.Scanner;

public class App {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean salir = false;

        while (!salir) {
            System.out.println("\n===============================================================");
            System.out.println("          TALLER 1: EXPLORADOR INTERACTIVO SOLID EN JAVA       ");
            System.out.println("===============================================================");
            System.out.println("Seleccione el principio que desea explorar interactuando:");
            System.out.println("1. [S] - Single Responsibility Principle (Responsabilidad Unica)");
            System.out.println("2. [O] - Open/Closed Principle (Abierto / Cerrado)");
            System.out.println("3. [L] - Liskov Substitution Principle (Sustitucion de Liskov)");
            System.out.println("4. [I] - Interface Segregation Principle (Segregacion de Interfaces)");
            System.out.println("5. [D] - Dependency Inversion Principle (Inversion de Dependencias)");
            System.out.println("6. Salir");
            System.out.print("Elija una opción (1-6): ");

            String opcion = scanner.nextLine().trim();

            if (opcion.equals("6") || opcion.equalsIgnoreCase("salir")) {
                System.out.println("\n¡Gracias por usar el explorador interactivo de SOLID!");
                break;
            }

            switch (opcion) {
                case "1":
                    menuVersion("SRP - Responsabilidad Unica", scanner,
                            () -> srp.sin_srp.Main.main(new String[] {}),
                            () -> srp.con_srp.Main.main(new String[] {}));
                    break;
                case "2":
                    menuVersion("OCP - Abierto / Cerrado", scanner,
                            () -> ocp.sin_ocp.Main.main(new String[] {}),
                            () -> ocp.con_ocp.Main.main(new String[] {}));
                    break;
                case "3":
                    menuVersion("LSP - Sustitucion de Liskov", scanner,
                            () -> lsp.sin_lsp.Main.main(new String[] {}),
                            () -> lsp.con_lsp.Main.main(new String[] {}));
                    break;
                case "4":
                    menuVersion("ISP - Segregacion de Interfaces", scanner,
                            () -> isp.sin_isp.Main.main(new String[] {}),
                            () -> isp.con_isp.Main.main(new String[] {}));
                    break;
                case "5":
                    menuVersion("DIP - Inversion de Dependencias", scanner,
                            () -> dip.sin_dip.Main.main(new String[] {}),
                            () -> dip.con_dip.Main.main(new String[] {}));
                    break;
                default:
                    System.out.println("Opcion no valida. Por favor elija un numero entre 1 y 6.");
                    break;
            }
        }
    }

    private static void menuVersion(String nombrePrincipio, Scanner scanner, Runnable sinSolid, Runnable conSolid) {
        System.out.println("\n--- [" + nombrePrincipio + "] ---");
        System.out.println("1. Probar versión SIN SOLID (Ver violación y problemas)");
        System.out.println("2. Probar versión CON SOLID (Ver solución y beneficios)");
        System.out.println("3. Volver al menú principal");
        System.out.print("Elija opción (1-3): ");

        String subOpcion = scanner.nextLine().trim();
        System.out.println();
        if (subOpcion.equals("1")) {
            sinSolid.run();
        } else if (subOpcion.equals("2")) {
            conSolid.run();
        } else {
            System.out.println("Regresando al menú principal...");
        }
    }
}
