package aufgaben;

import java.util.Scanner;

public class Aufgabe8 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter CommissionClass: ");
        int commissionClass = scanner.nextInt();
        double commissionRate;

        switch (commissionClass) {
            case 1:
                commissionRate = 0.01;
                break;
            case 2:
                commissionRate = 0.02;
                break;
            case 3:
                commissionRate = 0.03;
                break;
            case 4:
                commissionRate = 0.04;
                break;
            default:
                commissionRate = 0.00;
        }

        System.out.println("Your Commission Rate was set to " + String.format("%.2f", commissionRate));

        scanner.close();
    }
}

