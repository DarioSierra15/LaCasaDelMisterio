/*
Descripción: juego de aventura de texto con combate único e inventario.
Inventario: array unidimensional con posiciones fijas:
    inventario[0] -> arma  ("Espada" o "Libro")
    inventario[1] -> llave ("Llave")
Un hueco en null significa que ese objeto no se tiene.
*/
import java.util.Scanner;
import util.Colores;
import util.LectorConsola;

public class JuegoProgramacion {

    // ===== ATRIBUTOS Y CONSTANTES PRIVADOS =====
    private static String nombre = "";
    private static final int VIDA_INICIAL = 100;
    private static final int VIDA_INICIAL_ENEMIGO = 50;
    private static int puntosDeVida = VIDA_INICIAL;
    private static int volver;

    // ===== 1. MAIN: Único método public (punto de entrada) =====
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Inventario: 2 huecos fijos (0 = arma, 1 = llave)
        String[] inventario = new String[2];

        int respuestasMenu;
        do {
            mostrarMenuPrincipal();
            respuestasMenu = LectorConsola.pedirEntero(scanner, "  Elige una opción: ", 1, 4);
            ejecutarOpcion(respuestasMenu, inventario, scanner);
        } while (respuestasMenu != 4);

        scanner.close();
    }

    // ===== 2. MENÚ =====
    private static void mostrarMenuPrincipal() {
        System.out.println(Colores.CIAN + "\n╔════════════════════════════════════════╗");
        System.out.println("║              MENÚ PRINCIPAL            ║");
        System.out.println("╠════════════════════════════════════════╣");
        System.out.println("║  1.  Inicio de partida                 ║");
        System.out.println("║  2.  Partida anterior                  ║");
        System.out.println("║  3.  Inspeccionar pistas               ║");
        System.out.println("║  4.  Salir del juego                   ║");
        System.out.println("╚════════════════════════════════════════╝" + Colores.RESET);
    }

    // ===== 3. EJECUTAR OPCIÓN: Delega en un método por cada opción =====
    private static void ejecutarOpcion(int respuestasMenu, String[] inventario, Scanner scanner) {
        switch (respuestasMenu) {
            case 1:
                iniciarPartida(inventario, scanner);
                break;
            case 2:
                mostrarPerfil(nombre, puntosDeVida, inventario, scanner);
                break;
            case 3:
                inspeccionarPistas(scanner);
                break;
            case 4:
                salirDelJuego();
                break;
        }
    }

    // ===== OPCIÓN 1: INICIO DE PARTIDA =====
    private static void iniciarPartida(String[] inventario, Scanner scanner) {
        puntosDeVida = VIDA_INICIAL;
        boolean enPartida = true;

        while (enPartida) {
            vaciarInventario(inventario);

            System.out.println(Colores.VERDE + "\n¡Iniciando partida!\n" + Colores.RESET);
            nombre = pedirNombre(scanner);

            introduccionHistoria(scanner);
            elegirArma(inventario, scanner);
            ejecutarCombate(inventario, scanner);

            if (puntosDeVida <= 0) {
                mostrarGameOver(scanner);
            } else {
                desenlaceFinal(inventario, scanner);
            }

            enPartida = false;
        }
    }

    private static void introduccionHistoria(Scanner scanner) {
        System.out.println("Bienvenido " + Colores.VERDE + nombre + Colores.RESET);
        System.out.println("Empiezas con: " + Colores.VERDE + VIDA_INICIAL + " puntos de vida" + Colores.RESET);
        System.out.println(Colores.CIAN + "-------------------------" + Colores.RESET);
        System.out.println("Abres los ojos y todo a tu alrededor está oscuro");
        LectorConsola.pausa(scanner);
        System.out.println("No recuerdas nada");
        LectorConsola.pausa(scanner);
        System.out.println("- ¿Quién soy?");
        LectorConsola.pausa(scanner);
        System.out.println("- ¿Dónde estoy?");
        LectorConsola.pausa(scanner);
        System.out.println("Por una ventana pasa un rayo de luz que parece que te lleva a un espejo");
        LectorConsola.pausa(scanner);
        System.out.println("¿Qué haces?");
        System.out.println("1. Vas a mirarte");
        System.out.println("2. Lo ignoras");

        int respuestaEspejo = LectorConsola.pedirEntero(scanner, "", 1, 2);
        switch (respuestaEspejo) {
            case 1:
                System.out.println("Te acercas al espejo y ves una cara que no reconoces.");
                break;
            case 2:
                System.out.println("Decides no ir al espejo, no recuerdas tu cara pero a lo mejor es por algo...");
                break;
        }

        System.out.println(Colores.CIAN + "\n-------------------------" + Colores.RESET);
        System.out.println("De repente escuchas un ruido, como si una estantería se hubiera caído");
        LectorConsola.pausa(scanner);
        System.out.println("¿Qué haces?");
        System.out.println("1. Vas a investigar");
        System.out.println("2. Mirar por el hueco que deja la puerta abierta de la habitación");

        int respuestaPuerta = LectorConsola.pedirEntero(scanner, "", 1, 2);
        switch (respuestaPuerta) {
            case 1:
                System.out.println("Abres la puerta con valentía, como si fuera natural para ti, ¿o no lo es?");
                break;
            case 2:
                System.out.println("Al asomarte por el hueco te tropiezas y te caes abriendo la puerta con la cara, ¿siempre has sido así de torpe?");
                break;
        }
    }

    private static void elegirArma(String[] inventario, Scanner scanner) {
        System.out.println(Colores.CIAN + "\n-------------------------" + Colores.RESET);
        System.out.println("Llegas a un gran salón.");
        LectorConsola.pausa(scanner);
        System.out.println("Ves como una sombra se te acerca haciendo ruidos extraños");
        LectorConsola.pausa(scanner);
        System.out.println("Llega a una zona con luz y te fijas en que es un esqueleto entero moviendose hacia ti");
        LectorConsola.pausa(scanner);
        System.out.println("-Necesito encontrar un arma");
        LectorConsola.pausa(scanner);
        System.out.println("Te fijas en el suelo y ves varios objetos");
        System.out.println("1. Ves un libro en el suelo ¿sera suficiente?");
        System.out.println("2. Ves una espada pero esta cerca del esqueleto ¿Llegaras a tiempo?");

        // ===== ELECCIÓN DE ARMA: se guarda en la posición 0 del inventario =====
        int respuestasSalon = LectorConsola.pedirEntero(scanner, "", 1, 2);
        if (respuestasSalon == 1) {
            System.out.println("Eliges la opcion segura , pero quizas no la mas fuerte");
            inventario[0] = "Libro";
        } else {
            System.out.println("Vas corriendo a por la espada y la alcanzas, ¡la agarras justo a tiempo!");
            inventario[0] = "Espada";
        }
    }

    private static void ejecutarCombate(String[] inventario, Scanner scanner) {
        boolean usaEspada = inventario[0].equals("Espada");
        String nombreArma = usaEspada ? "la espada" : "el libro";
        int vidaEnemigo = VIDA_INICIAL_ENEMIGO;

        System.out.println(Colores.ROJO + "El esqueleto se abalanza sobre ti. ¡Comienza el combate! El enemigo tiene "
                + vidaEnemigo + " puntos de vida." + Colores.RESET);

        while (vidaEnemigo > 0 && puntosDeVida > 0) {
            System.out.println("\n¿Qué quieres hacer?");
            System.out.println("1. Atacar con " + nombreArma);
            System.out.println("2. Intentas defenderte");

            int opcionCombate = LectorConsola.pedirEntero(scanner, "", 1, 2);

            if (opcionCombate == 1) {
                int dano = calcularDanoJugador(usaEspada);
                vidaEnemigo -= dano;
                System.out.println(Colores.VERDE + "¡Atacas con " + nombreArma + " y causas " + dano + " puntos de daño!" + Colores.RESET);

                if (vidaEnemigo <= 0) {
                    System.out.println(Colores.VERDE + "¡El esqueleto recibe el golpe final y se desmorona en pedazos! Has ganado el combate." + Colores.RESET);
                    break;
                } else {
                    System.out.println("Al esqueleto aún le quedan " + vidaEnemigo + " puntos de vida.");
                    aplicarContraataqueEnemigo(false);
                }
            } else {
                System.out.println("Te pones en guardia y usas " + nombreArma + " para bloquear el golpe.");
                aplicarContraataqueEnemigo(true);
            }
        }
    }

    private static int calcularDanoJugador(boolean usaEspada) {
        if (usaEspada) {
            return (int) (Math.random() * 16) + 20; // espada: 20-35
        } else {
            return (int) (Math.random() * 6) + 15;  // libro: 15-20
        }
    }

    private static void aplicarContraataqueEnemigo(boolean bloqueando) {
        if (bloqueando) {
            int danoReducido = (int) (Math.random() * 3) + 2;
            puntosDeVida -= danoReducido;
            System.out.println(Colores.CIAN + "¡Amortiguas el ataque enemigo! Solo pierdes " + danoReducido
                    + " puntos de vida. (Tu vida: " + puntosDeVida + ")" + Colores.RESET);
        } else {
            int danoEnemigo = (int) (Math.random() * 5) + 5;
            puntosDeVida -= danoEnemigo;
            System.out.println(Colores.ROJO + "El esqueleto te contraataca. Pierdes " + danoEnemigo
                    + " puntos de vida. (Tu vida: " + puntosDeVida + ")" + Colores.RESET);
        }
    }

    private static void desenlaceFinal(String[] inventario, Scanner scanner) {
        boolean usaEspada = inventario[0].equals("Espada");

        System.out.println(Colores.CIAN + "\n-------------------------" + Colores.RESET);
        System.out.println("Estas son tus estadisticas Vida:" + Colores.VERDE + puntosDeVida + Colores.RESET);
        System.out.println(Colores.CIAN + "\n-------------------------" + Colores.RESET);

        System.out.println("\nBajas a la mazmorra, al bajar ves a lo lejos un grupo de personas gritandote algo que no llegas a entender ");
        LectorConsola.pausa(scanner);
        System.out.println("Al acercarte te das cuenta que son un grupo de esqueletos , igual al que te ataco antes ");
        LectorConsola.pausa(scanner);
        System.out.println("El grupo se acerca y empiezan a celebrar entre ellos, ¿es algo bueno?");
        LectorConsola.pausa(scanner);

        String fraseAtaque;
        if (usaEspada) {
            System.out.println("Escuchas una voz...");
            LectorConsola.pausa(scanner);
            System.out.println("Viene de tu espada:");
            LectorConsola.pausa(scanner);
            System.out.println(Colores.ROJO + "- Acaba con ellos, son enemigos -" + Colores.RESET);
            LectorConsola.pausa(scanner);
            System.out.println("¿Dejas que el miedo te consuma?");
            System.out.println("1. Si, ataco sin pensar");
            fraseAtaque = "Acabas con ellos.";
        } else {
            System.out.println("Abres tu libro para ver si encuentras algo util.");
            LectorConsola.pausa(scanner);
            System.out.println("Ves un hechizo que puedes utilizar para atacarles.");
            LectorConsola.pausa(scanner);
            System.out.println("¿Lo utilizas o dejas que se acerquen?");
            System.out.println("1. Si, ataco sin pensar");
            fraseAtaque = "Lanzas el hechizo y acabas con ellos.";
        }
        System.out.println("2. No, dejo que se acerquen");

        int respuestaFinal = LectorConsola.pedirEntero(scanner, "", 1, 2);
        switch (respuestaFinal) {
            case 1:
                System.out.println(fraseAtaque);
                LectorConsola.pausa(scanner);
                System.out.println("Ves que a uno de esos monstruos se le cae una llave al caer al suelo.");
                LectorConsola.pausa(scanner);
                System.out.println("¡Por fin saldre de aqui!");
                LectorConsola.pausa(scanner);
                System.out.println("Al lado de la llave ves una foto, que raro.");
                LectorConsola.pausa(scanner);
                System.out.println("La coges y te ves a ti con un grupo de gente.");
                LectorConsola.pausa(scanner);
                System.out.println("Ahora recuerdas todo, viniste a buscar a tu familia y parece que la encontraste...");
                LectorConsola.pausa(scanner);
                inventario[1] = "Llave";
                System.out.println("Coges la llave y sales de alli.");
                mostrarFinal("            ¿HAS GANADO?                ", Colores.MORADO);
                break;

            case 2:
                System.out.println("Dejas que se acerquen.");
                LectorConsola.pausa(scanner);
                System.out.println("Al acercarse uno de ellos te enseña una foto.");
                LectorConsola.pausa(scanner);
                System.out.println("Eres tu con un grupo de personas.");
                LectorConsola.pausa(scanner);
                System.out.println("Los reconoces, son tu familia.");
                LectorConsola.pausa(scanner);
                System.out.println("Salis todos de la mansion y al salir vuelven a su forma normal.");
                mostrarFinal("             ¡HAS GANADO!               ", Colores.VERDE);
                break;
        }
    }

    // ===== OPCIÓN 2: PARTIDA ANTERIOR =====
    private static void mostrarPerfil(String nombre, int puntosDeVida, String[] inventario, Scanner scanner) {
        if (nombre.isEmpty()) {
            System.out.println(Colores.ROJO + "\nNo hay partida anterior." + Colores.RESET);
        } else {
            System.out.println(Colores.CIAN + "\n--- PERFIL DE PERSONAJE ---" + Colores.RESET);
            System.out.println("Nombre: " + nombre);
            System.out.println("Puntos de vida: " + puntosDeVida);

            System.out.println("Inventario:");
            boolean hayObjetos = false;
            for (int contador = 0; contador < inventario.length; contador++) {
                if (inventario[contador] != null) {
                    System.out.println("  - " + inventario[contador]);
                    hayObjetos = true;
                }
            }
            if (!hayObjetos) {
                System.out.println("  Vacío / Ningún objeto");
            }

            System.out.println("\nPara volver introduce cualquier número y pulsa Enter:");
            volver = LectorConsola.pedirEntero(scanner, "", Integer.MIN_VALUE, Integer.MAX_VALUE);
        }
    }

    // ===== OPCIÓN 3: INSPECCIONAR PISTAS =====
    private static void inspeccionarPistas(Scanner scanner) {
        System.out.println(Colores.MORADO + "Futura implementacion..." + Colores.RESET);
        System.out.println("Para volver introduce cualquier numero y pulsa enter");
        volver = LectorConsola.pedirEntero(scanner, "", Integer.MIN_VALUE, Integer.MAX_VALUE);
    }

    // ===== OPCIÓN 4: SALIR DEL JUEGO =====
    private static void salirDelJuego() {
        System.out.println(Colores.CIAN + "Saliendo del juego..." + Colores.RESET);
    }

    // ===== UTILIDADES DE APOYO =====
    private static void vaciarInventario(String[] inventario) {
        for (int contador = 0; contador < inventario.length; contador++) {
            inventario[contador] = null;
        }
    }

    private static String pedirNombre(Scanner scanner) {
        return LectorConsola.pedirTextoNoVacio(scanner, "Introduce el nombre de tu personaje: ");
    }

    private static void mostrarGameOver(Scanner scanner) {
        System.out.println(Colores.ROJO + "\n╔════════════════════════════════════════╗");
        System.out.println("║               GAME OVER                ║");
        System.out.println("╠════════════════════════════════════════╣");
        System.out.println("║    Has sucumbido ante tus heridas.     ║");
        System.out.println("╚════════════════════════════════════════╝\n" + Colores.RESET);
        System.out.println("Para volver al menú introduce cualquier número y pulsa Enter:");
        volver = LectorConsola.pedirEntero(scanner, "", Integer.MIN_VALUE, Integer.MAX_VALUE);
    }

    private static void mostrarFinal(String texto, String color) {
        System.out.println(color + "\n╔════════════════════════════════════════╗");
        System.out.println("║                 FINAL                  ║");
        System.out.println("╠════════════════════════════════════════╣");
        System.out.println("║" + texto + "║");
        System.out.println("╚════════════════════════════════════════╝" + Colores.RESET);
    }
}