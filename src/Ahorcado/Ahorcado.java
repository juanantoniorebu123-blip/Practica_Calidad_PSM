package Ahorcado;

import java.util.Random;

public class Ahorcado {
	 // Conjunto predefinido de palabras
    static String[] palabras = {
        "ordenador", "teclado", "programa", "variable", "compilador",
        "funcion", "metodo", "clase", "objeto", "repositorio"
    };

    public static void main(String[] args) {
        String palabra = elegirPalabra();
        char[] oculta = crearGuiones(palabra);

        System.out.println("=== JUEGO DEL AHORCADO ===");
        mostrar(oculta);
    }

    // Elige una palabra al azar del conjunto predefinido
    static String elegirPalabra() {
        Random azar = new Random();
        int posicion = azar.nextInt(palabras.length);
        return palabras[posicion];
    }

    // Crea un guion por cada letra de la palabra
    static char[] crearGuiones(String palabra) {
        char[] guiones = new char[palabra.length()];
        for (int i = 0; i < guiones.length; i++) {
            guiones[i] = '_';
        }
        return guiones;
    }

    // Muestra la palabra oculta separando las letras con espacios
    static void mostrar(char[] oculta) {
        String texto = "";
        for (int i = 0; i < oculta.length; i++) {
            texto = texto + oculta[i] + " ";
        }
        System.out.println("Palabra: " + texto); 
    }
}
