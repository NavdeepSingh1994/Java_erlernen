package aufgaben;

public class Aufgabe3 {
    public static void main(String[] args) {
        char c = 'Z';             // char → ASCII-Wert von 'Z' ist 90
        int hex = 0xface;         // Hexadezimal (64206)
        int octal = 012;          // Oktal → 10
        long l = 80L;             // long
        float f1 = 44e-1f;        // 4.4f
        float f2 = 5.5f;          // 5.5f
        double d1 = 8.88e1;       // 88.8
        double d2 = 99.9;         // 99.9

        // Summe berechnen (int als Zieltyp → casts notwendig)
        int sum = (int)c + hex + octal + (int)l + (int)f1 + (int)f2 + (int)d1 + (int)d2;

        System.out.println(sum);
    }
}
