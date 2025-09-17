package aufgaben3;

public class Aufgabe1 {
    public static void oneMonthCalendar (int days, int firstDay) {
        int currentDay = 1;

        for (int i = 1; i < firstDay; i++) {
            System.out.print("   ");
        }
        while (currentDay <= days) {
            System.out.printf("%2d ", currentDay);

            if ((currentDay + firstDay - 1) % 7 == 0) {
                System.out.println();
            }

            currentDay++;

        }
        System.out.println();
    }
        public static void main(String[] args) {
            oneMonthCalendar(31,1);
        }
}
