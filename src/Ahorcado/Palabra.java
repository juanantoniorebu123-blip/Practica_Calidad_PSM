package Ahorcado;
import java.util.Random;
public class Palabra {
	// Conjunto predefinido de palabras
    static String[] palabras = {
        "ordenador", "teclado", "programa", "variable", "compilador",
        "funcion", "metodo", "clase", "objeto", "repositorio"
    };

    private String texto;   // la palabra completa
    private char[] oculta;  // la palabra con guiones

    // Elige una palabra al azar y crea un guion por cada letra
    public Palabra() {
        Random azar = new Random();
        int posicion = azar.nextInt(palabras.length);
        texto = palabras[posicion];

        oculta = new char[texto.length()];
        for (int i = 0; i < oculta.length; i++) {
            oculta[i] = '_';
        }
    }

    // Muestra la palabra separando las letras con espacios
    public void mostrar() {
        String linea = "";
        for (int i = 0; i < oculta.length; i++) {
            linea = linea + oculta[i] + " ";
        }
        System.out.println("Palabra: " + linea);
    }
}
