package util;

import java.util.Scanner;

public class LectorConsola {

    // Pide un número entero dentro de un rango [min, max] y limpia el salto de línea
    public static int pedirEntero(Scanner teclado, String mensaje, int min, int max) {
        int valor = 0;
        boolean valido;
        do {
            valido = false;
            System.out.print(mensaje);
            if (teclado.hasNextInt()) {
                valor = teclado.nextInt();
                teclado.nextLine(); // limpiamos el salto de línea
                if (valor >= min && valor <= max) {
                    valido = true;
                } else {
                    System.out.println(Colores.ROJO + "El nº debe estar comprendido entre " + min + " y " + max + Colores.RESET);
                }
            } else {
                teclado.nextLine(); // descarta la entrada no válida
                System.out.println(Colores.ROJO + "Escriba un número entero válido comprendido entre " + min + " y " + max + Colores.RESET);
            }
        } while (!valido);
        return valor;
    }

    // Pide un número decimal dentro de un rango [min, max]
    public static double pedirDecimal(Scanner teclado, String mensaje, double min, double max) {
        double valor = 0;
        boolean valido;
        do {
            valido = false;
            System.out.print(mensaje);
            if (teclado.hasNextDouble()) {
                valor = teclado.nextDouble();
                teclado.nextLine();
                if (valor >= min && valor <= max) {
                    valido = true;
                } else {
                    System.out.println(Colores.ROJO + "Escriba un valor válido entre " + min + " y " + max + Colores.RESET);
                }
            } else {
                teclado.nextLine();
                System.out.println(Colores.ROJO + "Escriba un número decimal válido entre " + min + " y " + max + Colores.RESET);
            }
        } while (!valido);
        return valor;
    }

    // Pide texto asegurando que no esté vacío
    public static String pedirTextoNoVacio(Scanner teclado, String mensaje) {
        String cadena;
        do {
            System.out.print(mensaje);
            cadena = teclado.nextLine().trim();
            if (cadena.isEmpty()) {
                System.out.println(Colores.ROJO + "El texto no puede estar vacío. Inténtalo de nuevo." + Colores.RESET);
            }
        } while (cadena.isEmpty());
        return cadena;
    }

    // Pide una confirmación Sí o No
    public static boolean pedirSiNo(Scanner teclado, String mensaje) {
        String respuesta;
        while (true) {
            System.out.print(mensaje + " (s/n): ");
            respuesta = teclado.nextLine().trim().toLowerCase();
            if (respuesta.equals("s") || respuesta.equals("si") || respuesta.equals("sí")) {
                return true;
            } else if (respuesta.equals("n") || respuesta.equals("no")) {
                return false;
            }
            System.out.println(Colores.ROJO + "Respuesta no válida. Escribe 's' para sí o 'n' para no." + Colores.RESET);
        }
    }

    // Pausa para avanzar en la historia pulsando Enter
    public static void pausa(Scanner teclado) {
        teclado.nextLine();
    }

    // Pausa con mensaje personalizado
    public static void esperarEnter(Scanner teclado, String mensaje) {
        System.out.println(Colores.CIAN + mensaje + Colores.RESET);
        teclado.nextLine();
    }
}
