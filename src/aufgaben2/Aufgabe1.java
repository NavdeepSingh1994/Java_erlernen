package aufgaben2;

import java.util.Scanner;

public class Aufgabe1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Variable zum Speichern der größten Zahl.
        // NEGATIVE_INFINITY bedeutet: "kleinster möglicher Wert", damit jede Eingabe größer ist.
        double max = Double.NEGATIVE_INFINITY;

        // Merker, ob überhaupt eine gültige Zahl (>0) eingegeben wurde
        boolean firstNumberEntered = false;

        // Endlosschleife, läuft so lange, bis der Benutzer 0 oder eine negative Zahl eingibt
        while (true) {
            System.out.print("Number: ");    // Eingabeaufforderung
            double num = scanner.nextDouble(); // Zahl einlesen (darf auch Komma/Dezimalpunkt enthalten)

            // Abbruchbedingung: Wenn Zahl <= 0
            if (num <= 0) {
                // Wenn noch keine gültige Zahl eingegeben wurde → Meldung ausgeben
                if (!firstNumberEntered) {
                    System.out.println("No number entered");
                } else {
                    // Ansonsten größte Zahl mit 2 Nachkommastellen ausgeben
                    System.out.println("The largest number is: " + String.format("%.2f", max));
                }
                break; // Schleife beenden
            }

            // Wenn dies die erste gültige Zahl ist → als Startwert für "max" setzen
            if (!firstNumberEntered) {
                firstNumberEntered = true;
                max = num;
            }
            // Falls es schon einen Wert gibt → prüfen, ob aktuelle Zahl größer ist
            else if (num > max) {
                max = num; // größter Wert aktualisieren
            }
        }

        scanner.close(); // Scanner schließen (gute Praxis)
    }
}

