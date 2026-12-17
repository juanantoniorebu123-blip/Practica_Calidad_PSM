package Ahorcado;

import java.util.Scanner;

// Modo competicion entre dos jugadores
public class Competicion {

    static final int PARTIDAS = 5;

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

    // Pide el nombre de un jugador (si se deja vacio, se usa uno por defecto)
    static String pedirNombre(Scanner teclado, String porDefecto) {
        System.out.print("Nombre de " + porDefecto + ": ");
        String nombre = teclado.nextLine().trim();
        if (nombre.length() == 0) {
            nombre = porDefecto;
        }
        return nombre;
    }

    static void jugar(Scanner teclado) {
        String jugador1 = pedirNombre(teclado, "Jugador 1");
        String jugador2 = pedirNombre(teclado, "Jugador 2");

        for (int partida = 1; partida <= PARTIDAS; partida++) {
            // Los roles se alternan: en las partidas impares propone el jugador 1
            String proponente = jugador2;
            String adivinador = jugador1;
            if (partida % 2 == 1) {
                proponente = jugador1;
                adivinador = jugador2;
            }

            System.out.println();
            System.out.println("=== PARTIDA " + partida + " de " + PARTIDAS + " ===");
            System.out.println("Propone: " + proponente + " | Adivina: " + adivinador);

            String texto = pedirPalabra(teclado, proponente, adivinador);
            boolean acierto = Ahorcado.jugarPartida(teclado, new Palabra(texto));

            if (acierto) {
                System.out.println(adivinador + " adivina la palabra.");
            } else {
                System.out.println(adivinador + " no adivina la palabra.");
            }
        }
    }
}
