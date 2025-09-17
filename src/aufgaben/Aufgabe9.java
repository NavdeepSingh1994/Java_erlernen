package aufgaben;

import java.util.Scanner;

public class Aufgabe9 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Year: ");
        int year = scanner.nextInt();

        boolean isLeapYear;

        if (year % 400 == 0) {
            isLeapYear = true;
        } else if (year % 100 == 0) {
            isLeapYear = false;
        } else if (year % 4 == 0) {
            isLeapYear = true;
        } else {
            isLeapYear = false;
        }

        if (isLeapYear) {
            System.out.println("Leapyear");
        } else {
            System.out.println("Not a Leapyear");
        }

        scanner.close();
    }
}
