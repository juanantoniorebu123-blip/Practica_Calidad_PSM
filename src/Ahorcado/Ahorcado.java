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
	
	public static void main(String[] args) {
	
        Scanner teclado = new Scanner(System.in);
        Palabra palabra = new Palabra();
        int fallos = 0;
        String letrasFalladas = "";

        System.out.println("=== JUEGO DEL AHORCADO ===");

        // Se repite hasta acertar la palabra o llegar a 6 fallos
        while (!palabra.estaCompleta() && fallos < MAX_FALLOS) {
            Dibujo.dibujar(fallos);
            palabra.mostrar();
            System.out.println("Fallos: " + fallos + "/" + MAX_FALLOS);
            if (fallos > 0) {
                System.out.println("Letras falladas: " + letrasFalladas);
            }

            char letra = pedirLetra(teclado);
            if (palabra.revelar(letra)) {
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
    }

}
