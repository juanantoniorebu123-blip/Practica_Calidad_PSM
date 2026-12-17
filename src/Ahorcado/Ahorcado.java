package Ahorcado;

import java.util.Scanner;

public class Ahorcado {

    static final int MAX_FALLOS = 6;

    // Pide una letra por teclado hasta que se escriba una sola letra
    static char pedirLetra(Scanner teclado) {
        while (true) {
            System.out.print("Introduce una letra: ");
            String texto = teclado.nextLine().trim().toLowerCase();
            if (texto.length() == 1 && Character.isLetter(texto.charAt(0))) {
                return texto.charAt(0);
            }
            System.out.println("Escribe solo una letra.");
        }
    }

    // Pide el modo de juego hasta que se escriba 1 o 2
    static int pedirModo(Scanner teclado) {
        while (true) {
            System.out.print("Elige una opcion (1 o 2): ");
            String texto = teclado.nextLine().trim();
            if (texto.equals("1")) {
                return 1;
            }
            if (texto.equals("2")) {
                return 2;
            }
            System.out.println("Escribe 1 o 2.");
        }
    }

    // Juega una partida completa con la palabra recibida.
    // Devuelve true si se adivina la palabra y false si se agotan los intentos
    static boolean jugarPartida(Scanner teclado, Palabra palabra) {
        int fallos = 0;
        String letrasFalladas = "";

        // Se repite hasta acertar la palabra o llegar a 6 fallos
        while (!palabra.estaCompleta() && fallos < MAX_FALLOS) {
            Dibujo.dibujar(fallos);
            palabra.mostrar();
            System.out.println("Fallos: " + fallos + "/" + MAX_FALLOS);
            if (fallos > 0) {
                System.out.println("Letras falladas: " + letrasFalladas);
            }

            char letra = pedirLetra(teclado);
            if (palabra.yaProbada(letra)) {
                System.out.println("Ya has probado esa letra. No cuenta como fallo.");
            } else if (palabra.revelar(letra)) {
                System.out.println("Bien, la letra esta en la palabra.");
            } else {
                System.out.println("Esa letra no esta en la palabra.");
                fallos = fallos + 1;
                letrasFalladas = letrasFalladas + letra + " ";
            }
        }
        
        Dibujo.dibujar(fallos);
        palabra.mostrar();

        // Fin de la partida: se informa de victoria o derrota
        if (palabra.estaCompleta()) {
            System.out.println("Has ganado. La palabra era: " + palabra.getTexto());
        } else {
            System.out.println("Has perdido. La palabra era: " + palabra.getTexto());
        }
        return palabra.estaCompleta();
    }

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.println("=== JUEGO DEL AHORCADO ===");
        System.out.println("1. Partida contra el sistema");
        System.out.println("2. Competicion entre dos jugadores");

        if (pedirModo(teclado) == 1) {
            jugarPartida(teclado, new Palabra());
        } else {
            Competicion.jugar(teclado);
        }
    }
}
