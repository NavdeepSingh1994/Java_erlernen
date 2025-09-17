package aufgaben;

import java.util.Scanner;

public class Aufgabe10 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Number: ");
        int number = scanner.nextInt();

        // Ziffern zerlegen
        int hunderter = number / 100;          // erste Stelle
        int zehner = (number / 10) % 10;       // mittlere Stelle
        int einer = number % 10;               // letzte Stelle

        // Zahl umdrehen
        int reversed = einer * 100 + zehner * 10 + hunderter;

        // Ausgabe
        System.out.println(reversed);

        scanner.close();
    }
}
