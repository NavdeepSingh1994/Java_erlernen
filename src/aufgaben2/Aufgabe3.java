package aufgaben2;

public class Aufgabe3 {
    public static void main(String[] args) {
        final int ROWS = 6; // Anzahl der Reihen als Konstante

        // äußere Schleife: steuert die Zeilen (1 bis ROWS)
        for (int i = 1; i <= ROWS; i++) {

            // 1. Teil: Leerzeichen ausgeben (für zentrierte Pyramide)
            // In Zeile i braucht man (ROWS - i) Leerzeichen
            for (int j = 1; j <= ROWS - i; j++) {
                System.out.print(" ");
            }

            // 2. Teil: Sterne ausgeben
            // In Zeile i braucht man (2 * i - 1) Sterne
            for (int k = 1; k <= 2 * i - 1; k++) {
                System.out.print("*");
            }

            // Zeilenumbruch nach jeder Reihe
            System.out.println();
        }
    }
}
