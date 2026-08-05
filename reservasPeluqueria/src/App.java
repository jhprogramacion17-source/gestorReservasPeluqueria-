import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        int opcion = 0;

        while (opcion != 5) {
            Menu.mostrarMenu();
            opcion = Menu.obtenerOpcion(sc);
            switch (opcion) {
                case 1 ->{Operaciones.agendarReserva(sc);}
                case 2 ->{Operaciones.mostrarReservas();}
                case 3 ->{Operaciones.cancelarReserva(sc);}
                case 4 ->{Operaciones.reporteReservas();}
                case 5 -> System.out.println("Saliendo del programa...");
                default -> System.out.println("Opción inválida. Intente nuevamente.");
            }

        }
        sc.close();
    }
}
