package Ahorcado;

import java.util.Scanner;

// Modo competicion entre dos jugadores, al mejor de cinco partidas.
// Se alternan los roles y se acumulan los resultados hasta que un jugador llega a 3 victorias
public class Competicion {

    static final int VICTORIAS = 3;  // al mejor de cinco: gana quien llega a 3

    // Comprueba que la palabra no este vacia y tenga solo letras
    static boolean esPalabraValida(String texto) {
        if (texto.length() == 0) {
            return false;
        }
        for (int i = 0; i < texto.length(); i++) {
            if (!Character.isLetter(texto.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    // Borra la pantalla con lineas en blanco para que el adversario no vea la palabra
    static void ocultarPantalla() {
        for (int i = 0; i < 40; i++) {
            System.out.println();
        }
    }

    // El jugador que propone escribe la palabra y se oculta de la pantalla
    static String pedirPalabra(Scanner teclado, String proponente, String adversario) {
        while (true) {
            System.out.print(proponente + ", escribe la palabra que debe adivinar " + adversario + ": ");
            String texto = teclado.nextLine().trim().toLowerCase();
            if (esPalabraValida(texto)) {
                ocultarPantalla();
                return texto;
            }
            System.out.println("La palabra debe tener solo letras.");
        }
    }

    static String pedirNombre(Scanner teclado, String porDefecto) {
        while (true) {
            System.out.print("Nombre de " + porDefecto + ": ");
            String nombre = teclado.nextLine().trim();
            if (esNombreValido(nombre)) {
                return nombre;
            }
            System.out.println("Ese nombre no es valido.");
        }
    }

    static boolean esNombreValido(String nombre) {
        boolean tieneLetra = false;
        for (int i = 0; i < nombre.length(); i++) {
            char c = nombre.charAt(i);
            if (Character.isLetter(c)) {
                tieneLetra = true;
            } else if (c != ' ') {
                return false;
            }
        }
        return tieneLetra;
    }
    static void jugar(Scanner teclado) {
        String jugador1 = pedirNombre(teclado, "Jugador 1");
        String jugador2 = pedirNombre(teclado, "Jugador 2");
        int puntos1 = 0;
        int puntos2 = 0;
        int partida = 1;

        // Se repite hasta que un jugador llega a 3 victorias
        while (puntos1 < VICTORIAS && puntos2 < VICTORIAS) {
            // Los roles se alternan: en las partidas impares propone el jugador 1
            boolean propone1 = (partida % 2 == 1);
            String proponente = jugador2;
            String adivinador = jugador1;
            if (propone1) {
                proponente = jugador1;
                adivinador = jugador2;
            }

            System.out.println();
            System.out.println("=== PARTIDA " + partida + " ===");
            System.out.println("Propone: " + proponente + " | Adivina: " + adivinador);

            String texto = pedirPalabra(teclado, proponente, adivinador);
            boolean acierto = Ahorcado.jugarPartida(teclado, new Palabra(texto));

            // Si adivina el que adivina, el punto es suyo; si no, es del que propone
            boolean gana1;
            if (propone1) {
                gana1 = !acierto;
            } else {
                gana1 = acierto;
            }

            if (gana1) {
                puntos1 = puntos1 + 1;
                System.out.println("Punto para " + jugador1 + ".");
            } else {
                puntos2 = puntos2 + 1;
                System.out.println("Punto para " + jugador2 + ".");
            }
            System.out.println("Marcador: " + jugador1 + " " + puntos1 + " - " + puntos2 + " " + jugador2);
            partida = partida + 1;
        }

        System.out.println();
        if (puntos1 > puntos2) {
            System.out.println("GANADOR DE LA COMPETICION: " + jugador1);
        } else {
            System.out.println("GANADOR DE LA COMPETICION: " + jugador2);
        }
    }
}
