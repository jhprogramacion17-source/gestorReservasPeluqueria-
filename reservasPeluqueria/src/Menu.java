
import java.util.Scanner;

public class Menu {
    public static void mostrarMenu() {
        System.out.println();
        System.out.println("=== GESTOR DE RESERVAS ===");
        System.out.println("1. Agendar una reserva");
        System.out.println("2. Ver reservas");
        System.out.println("3. Cancelar reserva");
        System.out.println("4. Ver reporte del día");
        System.out.println("5. Salir");
    }

    public static int obtenerOpcion(Scanner sc) {
        return Validador.leerEntero(sc, "Ingrese una opcion: ");
    }

}
