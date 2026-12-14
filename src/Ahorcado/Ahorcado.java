package Ahorcado;
import java.util.Scanner;



public class Ahorcado {
	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
        Palabra palabra = new Palabra();

        System.out.println("=== JUEGO DEL AHORCADO ===");
     
        
        while (!palabra.estaCompleta()) {
        	
            palabra.mostrar();
            char letra = pedirLetra(teclado);
            
            if (palabra.revelar(letra)) {
                System.out.println("Bien, la letra esta en la palabra.");
            } else {
                System.out.println("Esa letra no esta en la palabra.");
            }
        }

        palabra.mostrar();
    }

    
    static char pedirLetra(Scanner teclado) {
        while (true) {
        	
            System.out.print("Introduce una letra: ");
            String texto = teclado.nextLine().trim().toLowerCase();
            
            if (texto.matches("[a-zA-Z]")) {
                return texto.charAt(0);
            }
            
            System.out.println("Escribe solo una letra.");
        }
    }
    
}
