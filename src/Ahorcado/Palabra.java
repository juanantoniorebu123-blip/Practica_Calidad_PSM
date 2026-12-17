package Ahorcado;

import java.util.Random;

// Clase que representa la palabra del juego
public class Palabra {

    // Conjunto predefinido de palabras
    static String[] palabras = {
        "ordenador", "teclado", "programa", "variable", "compilador",
        "funcion", "metodo", "clase", "objeto", "repositorio"
    };

    private String texto;   // la palabra completa
    private char[] oculta;  // la palabra con guiones
    private String probadas = "";  // letras ya introducidas

    // Elige una palabra al azar del conjunto predefinido
    public Palabra() {
        this(elegirAlAzar());
    }

    // Usa la palabra que propone un jugador (modo competicion)
    public Palabra(String texto) {
        this.texto = texto.toLowerCase();

        oculta = new char[this.texto.length()];
        for (int i = 0; i < oculta.length; i++) {
            oculta[i] = '_';
        }
    }

    // Devuelve una palabra al azar del conjunto predefinido
    private static String elegirAlAzar() {
        Random azar = new Random();
        int posicion = azar.nextInt(palabras.length);
        return palabras[posicion];
    }

    // Muestra la palabra separando las letras con espacios
    public void mostrar() {
        String linea = "";
        for (int i = 0; i < oculta.length; i++) {
            linea = linea + oculta[i] + " ";
        }
        System.out.println("Palabra: " + linea);
    }

    // Devuelve true si la letra ya se habia introducido antes
    public boolean yaProbada(char letra) {
        return probadas.indexOf(letra) >= 0;
    }

    // Devuelve true si la letra estaba en la palabra
    public boolean revelar(char letra) {
        probadas = probadas + letra;
        boolean acierto = false;
        for (int i = 0; i < texto.length(); i++) {
            if (texto.charAt(i) == letra) {
                oculta[i] = letra;
                acierto = true;
            }
        }
        return acierto;
    }

    // Devuelve true si ya no queda ningun guion
    public boolean estaCompleta() {
        for (int i = 0; i < oculta.length; i++) {
            if (oculta[i] == '_') {
                return false;
            }
        }
        return true;
    }

    // Devuelve la palabra completa
    public String getTexto() {
        return texto;
    }
}
