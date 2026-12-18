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
                teclado.nextLine(); // limpiamos el salto de línea que deja nextInt
                if (valor >= min && valor <= max) {
                    valido = true;
                } else {
                    System.out.println("El nº debe estar comprendido entre " + min + " y " + max);
                }
            } else {
                teclado.nextLine(); // descarta lo que el usuario escribiera
                System.out.println("Escriba un número entero válido comprendido entre " + min + " y " + max);
            }
        } while (!valido);
        return valor;
    }

    // Pide texto asegurando que no esté vacío (ideal para el nombre del personaje)
    public static String pedirTextoNoVacio(Scanner teclado, String mensaje) {
        String cadena;
        do {
            System.out.print(mensaje);
            cadena = teclado.nextLine().trim();
            if (cadena.isEmpty()) {
                System.out.println("El texto no puede estar vacío. Inténtalo de nuevo.");
            }
        } while (cadena.isEmpty());
        return cadena;
    }

    // Muestra un texto y espera a que el usuario pulse Enter (para avanzar en la historia)
    public static void pausa(Scanner teclado) {
        teclado.nextLine();
    }

    // Pausa con mensaje personalizado (para volver al menú sin pedir "cualquier número")
    public static void esperarEnter(Scanner teclado, String mensaje) {
        System.out.println(mensaje);
        teclado.nextLine();
    }
}
