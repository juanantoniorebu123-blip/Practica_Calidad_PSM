package Ahorcado;

public class Dibujo {

    
    public static void dibujar(int fallos) {
    	// Partes del cuerpo
        String cabeza = " ";
        String cuerpo = " ";
        String brazoIzq = " ";
        String brazoDer = " ";
        String piernaIzq = " ";
        String piernaDer = " ";

        // Añadir partes según los fallos
        if (fallos >= 1) {
            cabeza = "O";
        }

        if (fallos >= 2) {
            cuerpo = "|";
        }

        if (fallos >= 3) {
            brazoIzq = "/";
        }

        if (fallos >= 4) {
            brazoDer = "\\";
        }

        if (fallos >= 5) {
            piernaIzq = "/";
        }

        if (fallos >= 6) {
            piernaDer = "\\";
        }

        // Dibujar horca y personaje
        System.out.println();
        System.out.println("   --- ");
        System.out.println("  |   |");
        System.out.println("  " + cabeza + "   |");
        System.out.println(" " + brazoIzq + cuerpo + brazoDer + "  |");
        System.out.println(" " + piernaIzq + " " + piernaDer + "  |");
        System.out.println("      |");
        System.out.println("========");
    }
}
