package aufgaben2;

import java.util.Scanner;

public class Aufgabe5 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int sum=0;
        int count=0;
        int negativeCount=0;
        int markNumber=1;


        while(true){
            System.out.print("Mark " + markNumber + ": ");
            int mark = scanner.nextInt();

            if(mark==0){
                break;
            }

            // Prüfen, ob Note gültig (1-5)
            if (mark < 1 || mark > 5) {
                System.out.println("Invalid mark!");
                continue;
            }

            sum += mark;
            count++;

            if(mark==5) {
                negativeCount++;
            }
            markNumber++;
        }
     if (count > 0) {
         double average = (double) sum / count;
         System.out.println("Average: " + String.format("%.2f", average));
         System.out.println("Number of negative marks: " + negativeCount);
     } else {
         System.out.println("No valid marks entered.");
     }
     scanner.close();
    }
}
