package aufgaben;

import java.util.Scanner;

public class Aufgabe5 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Eingabe
        System.out.print("x: ");
        int x = scanner.nextInt();
        System.out.print("y: ");
        int y = scanner.nextInt();

        System.out.println("Before Swap:");
        System.out.println("x: " + x);
        System.out.println("y: " + y);

        // Vertauschen ohne dritte Variable
        x = x + y;
        y = x - y;
        x = x - y;

        System.out.println("After Swap:");
        System.out.println("x: " + x);
        System.out.println("y: " + y);

        scanner.close();
    }
}
