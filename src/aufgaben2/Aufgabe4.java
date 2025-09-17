package aufgaben2;

import java.util.Scanner;

public class Aufgabe4 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Eingaben
        System.out.print("h: ");
        int h = scanner.nextInt(); // Höhe (muss ungerade sein)
        System.out.print("c: ");
        char c = scanner.next().charAt(0); // Startzeichen

        // Prüfen, ob h ungerade ist
        if (h % 2 == 0) {
            System.out.println("Invalid number!");
            return; // Programm beenden
        }

        int middle = h / 2; // Index der mittleren Zeile (0-basiert)

        // Schleife über alle Zeilen
        for (int i = 0; i < h; i++) {
            // Abstand von der Mitte (wie weit wir "oben/unten" sind)
            int distance = Math.abs(middle - i);

            // Anzahl Zeichen in dieser Zeile
            int charsInRow = h - 2 * distance;

            // Linkes Padding (Leerzeichen)
            for (int s = 0; s < distance; s++) {
                System.out.print(" ");
            }

            // Zeichenfolge aufbauen
            for (int j = 0; j < charsInRow; j++) {
                // Offset vom Startzeichen berechnen
                int offset = Math.abs(j - charsInRow / 2);
                char current = (char) (c - offset);
                System.out.print(current);
            }

            // Zeilenumbruch
            System.out.println();
        }

        scanner.close();
    }
}
