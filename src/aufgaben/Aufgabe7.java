package aufgaben;

import java.util.Scanner;

public class Aufgabe7 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter annual Revenue: ");
        int revenue = scanner.nextInt();

        if (revenue < 0 || revenue >= 100000) {
            System.out.println("Invalid Revenue");
        } else if (revenue >= 0 && revenue < 20000) {
            System.out.println("Poor Sales Revenue");
        } else if (revenue >= 20000 && revenue < 50000) {
            System.out.println("Average Sales Revenue");
        } else if (revenue >= 50000 && revenue < 80000) {
            System.out.println("Good Sales Revenue");
        } else if (revenue >= 80000 && revenue < 100000) {
            System.out.println("Excellent Sales Revenue");
        }

        scanner.close();
    }
}
