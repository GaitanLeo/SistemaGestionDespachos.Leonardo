
import java.time.Duration;
import java.util.Scanner;

public class MenuPrincipal {

    static Scanner sc = new Scanner(System.in);
    static PatioCargue patio = new PatioCargue(8);

    public static void main(String[] args) {

        int op;

        do {
            mostrarMenu();
            op = sc.nextInt();
            sc.nextLine();

            try {
                switch (op) {
                    case 1 -> ingreso();
                    case 2 -> despacho();
                    case 3 -> consultar();
                    case 4 -> listar();
                    case 5 -> System.out.println(patio.ocupacion());
                    case 6 -> System.out.println(patio.generarReporte());
                    case 7 -> System.out.println("Cierre del sistema.");
                }
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }

        } while (op != 7);
    }

    static void mostrarMenu() {
        System.out.println("\n1. Registrar ingreso");
        System.out.println("2. Despachar");
        System.out.println("3. Consultar siguiente");
        System.out.println("4. Listar patio");
        System.out.println("5. Capacidad");
        System.out.println("6. Reporte");
        System.out.println("7. Salir");
    }

    static void ingreso() {

        System.out.print("Placa: ");
        String placa = sc.nextLine();

        if (!placa.matches("[A-Z]{3}\\d{3}")) {
            throw new IllegalArgumentException("Formato inválido.");
        }

        System.out.print("Conductor: ");
        String conductor = sc.nextLine();

        System.out.print("Bultos: ");
        int bultos = sc.nextInt();
        sc.nextLine();

        if (bultos < 1 || bultos > 700) {
            throw new IllegalArgumentException("Cantidad inválida.");
        }

        System.out.print("Destino: ");
        String destino = sc.nextLine();

        Camion c = new Camion(placa, conductor, bultos, destino);
        patio.registrarIngreso(c);

        System.out.println("Camión registrado.");
    }

    static void despacho() {
        Camion c = patio.despachar();

        Duration d = c.tiempoEnPatio();

        System.out.println("Despachado: " + c.getPlaca());
        System.out.println("Tiempo: " +
                d.toHoursPart() + ":" +
                d.toMinutesPart() + ":" +
                d.toSecondsPart());
    }

    static void consultar() {
        System.out.println(patio.consultarSiguiente());
    }

    static void listar() {
        for (Camion c : patio.listarPatio()) {
            System.out.println(c);
        }
    }
}