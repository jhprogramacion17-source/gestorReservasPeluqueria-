import java.util.Scanner;

public class Validador {
    public static int leerEntero(Scanner sc, String mensaje) {
        while (true) {
            System.out.println(mensaje);
            if (sc.hasNextInt()) {
                int valor = sc.nextInt();
                sc.nextLine();
                if (valor > 0) {
                    return valor;
                } else {
                    System.out.println("Error: Debe ingresar un número entero positivo. Intente nuevamente.");
                }
            } else {
                System.out.println("Error: Debe ingresar un número entero. Intente nuevamente.");
                sc.nextLine();
            }
        }
    }

    public static boolean validarhora(int hora) {
        for (int i = 0; i < Operaciones.contador; i++) {
            if (Operaciones.horas[i] == hora) {
                return false;
            }
        }
        return true;
    }

    public static int leerHora(Scanner sc, String mensaje) {
        while (true) {
            System.out.println(mensaje); // Muestra el mensaje al usuario
            if (sc.hasNextInt()) { // Verifica si el siguiente token es un número entero
                int hora = sc.nextInt();
                sc.nextLine();
                if (hora >= 6 && hora <= 17) { // verificamos que la hora este entre 6 y 17
                    if (validarhora(hora)) { // verificamos que la hora no este reservada
                        return hora;
                    } else {
                        System.out.println("Error: La hora ya está reservada. Intente nuevamente.");
                    }

                } else {
                    System.out.println("Error: La hora debe estar entre 6 y 17. Intente nuevamente.");
                }
            } else {
                System.out.println("Error: Debe ingresar un numero entero entre 6 y 17. Intente nuevamente.");
                sc.nextLine();
            }
        }

    }

    public static int leerServicio(Scanner sc, String mensaje) {
        while (true) {
            System.out.println(mensaje);
            if (sc.hasNextInt()) {
                int servicio = sc.nextInt();
                sc.nextLine();

                if (servicio >= 1 && servicio <= 3) {
                    return servicio;
                } else {
                    System.out.println("Error: Debe ingresar una opción válida (1, 2 o 3). Intente nuevamente.");
                }
            } else {
                System.out.println("Error: Debe ingresar un número entero (1, 2 o 3). Intente nuevamente.");
                sc.nextLine();
            }
        }
    }

    public static String mostrarServicio(int servicio) {
        return switch (servicio) {
            case 1 -> "Corte de cabello";
            case 2 -> "Tinte";
            case 3 -> "Manicure";
            default -> "Servicio desconocido";
        };
    }

    public static String LeerTexto(Scanner sc, String mensaje) {
        while (true) {
            System.out.println(mensaje);
            String texto = sc.nextLine();
            if (!texto.trim().isEmpty()) {
                return texto;
            } else {
                System.out.println("Error: Debe ingresar un texto válido. Intente nuevamente.");
            }
        }
    }
}
