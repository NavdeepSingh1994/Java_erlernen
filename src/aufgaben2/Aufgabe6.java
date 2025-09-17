package aufgaben2;

import java.util.HashSet;
import java.util.Scanner;

public class Aufgabe6 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("n: ");
        int n = scanner.nextInt();

        HashSet<Integer> seen = new HashSet<>();

        while (n != 1 && !seen.contains(n)) {
            seen.add(n);
            n = sumOfSquares(n);
        }
        if (n == 1) {
            System.out.println("Happy number!");
        } else {
            System.out.println("Sad number!");
        }
        scanner.close();
    }
    private static int sumOfSquares (int num) {
            int sum=0;
            while (num > 0){
                int digit = num % 10;
                sum += digit * digit;
                num /= 10;
            }
            return sum;

    }
}
