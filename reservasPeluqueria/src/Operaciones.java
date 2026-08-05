import java.util.Scanner;

public class Operaciones {
    static final int MAX = 10;
    static String nombres[] = new String[MAX];
    static int horas[] = new int[MAX];
    static int servicios[] = new int[MAX];
    static int contador = 0;
    static int totalVendido = 0;

    public static void agendarReserva(Scanner sc) {
        if (contador >= MAX) {
            System.out.println("no se pueden agendar mas reservas");
            return;
        }
        nombres[contador] = Validador.LeerTexto(sc, "Ingrese el nombre del cliente:");
        horas[contador] = Validador.leerHora(sc, "ingrese la hora de la reserva (6am-17pm):");
        servicios[contador] = Validador.leerServicio(sc,
                "Ingrese el número del servicio (1: Corte de cabello, 2: Tinte, 3: Manicure):");
        contador++;
        System.out.println("Reserva agendada exitosamente.");
    }

    public static void mostrarReservas() {
        if (contador == 0) {
            System.out.println("No hay reservas agendadas.");
            return;
        }
        System.out.println("Reservas agendadas:");
        for (int i = 0; i < contador; i++) {
            System.out.println("Nombre: " + nombres[i] + ", Hora: " + horas[i] + ", Servicio: "
                    + Validador.mostrarServicio(servicios[i]));
        }
    }

    public static void cancelarReserva(Scanner sc) {
        if (contador == 0) {
            System.out.println("no hay reservas agendadas para cancelar");
            return;
        }

        int numero = Validador.leerEntero(sc, "Ingrese el número de reserva a cancelar (1-" + contador + "):") - 1;
        if (numero < 0 || numero >= contador) {
            System.out.println("Error: Número de reserva inválido.");
            return;
        }
        // desplazamos los elementos del arreglo hacia la izquierda para eliminar la
        // reserva
        for (int i = numero; i < contador - 1; i++) {
            nombres[i] = nombres[i + 1];
            horas[i] = horas[i + 1];
            servicios[i] = servicios[i + 1];
        }

        // limpiamos la ultima posicion del arreglo para evitar duplicados
        nombres[contador - 1] = null;
        horas[contador - 1] = 0;
        servicios[contador - 1] = 0;

        contador--;
        System.out.println("Reserva cancelada exitosamente.");

    }

    public static double totalVentas() {
        if (contador == 0) {
            return 0.0; // si no hay reservas, el total vendido es 0
        }
        int totalVendido = 0;
        for (int i = 0; i < contador; i++) {
            switch (servicios[i]) {
                case 1 -> totalVendido += 25000; // Corte de cabello
                case 2 -> totalVendido += 60000; // Tinte
                case 3 -> totalVendido += 30000; // Manicure
            }
        }
        return totalVendido;
    }

    public static void reporteReservas() {
        if (contador == 0) {
            System.out.println("No hay reservas agendadas para generar un reporte.");
            return;
        }
        System.out.println("Reporte de reservas:");
        System.out.println("Cantidad de reservas agendadas: " + contador);
        System.out.println("Total vendido: $" + String.format("%,.0f", totalVentas()));
    }

}
