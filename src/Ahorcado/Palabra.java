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
    
 // Devuelve true si la letra estaba en la palabra
    public boolean revelar(char letra) {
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
    //Devuelve la palabra completa
    public String getTexto() {
        return texto;
    }
}
