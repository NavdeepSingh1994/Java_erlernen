package aufgaben;

import java.util.Scanner;

public class Aufgabe4 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Erste Zahl einlesen
        System.out.print("Gib die erste Zahl ein: ");
        int zahl1 = scanner.nextInt();

        // Zweite Zahl einlesen
        System.out.print("Gib die zweite Zahl ein: ");
        int zahl2 = scanner.nextInt();

        // Summe berechnen
        int summe = zahl1 + zahl2;

        // Ergebnis ausgeben
        System.out.println("Die Summe ist: " + summe);

        scanner.close();
    }
}

