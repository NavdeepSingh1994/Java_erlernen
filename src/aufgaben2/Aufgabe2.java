package aufgaben2;

import java.util.Scanner;

public class Aufgabe2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("n: ");
        int n = scanner.nextInt(); // Anzahl der Zeilen einlesen

        // Prüfen, ob Eingabe gültig ist
        if (n <= 0) {
            System.out.println("Invalid number!");
        } else {
            int counter = 1; // Startwert für die Zahlen in der Treppe

            // äußere Schleife: geht Zeile für Zeile
            for (int i = 1; i <= n; i++) {
                // innere Schleife: in jeder Zeile i Zahlen ausgeben
                for (int j = 1; j <= i; j++) {
                    System.out.print(counter + " "); // Zahl ausgeben
                    counter++;                       // Zähler erhöhen
                }
                System.out.println(); // Zeilenumbruch nach jeder Zeile
            }
        }

        scanner.close(); // Scanner schließen
    }
}
