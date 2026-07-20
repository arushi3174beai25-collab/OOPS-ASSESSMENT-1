import java.util.Scanner;

public class WeeklyAttendance {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[] attendance = new int[7];
        int presentDays = 0;

        System.out.println("Enter Attendance for 7 Days (1 = Present, 0 = Absent)");

        for (int i = 0; i < 7; i++) {

            while (true) {

                System.out.print("Day " + (i + 1) + ": ");
                attendance[i] = sc.nextInt();

                if (attendance[i] == 0 || attendance[i] == 1) {
                    break;
                } else {
                    System.out.println("Invalid input! Enter only 0 or 1.");
                }
            }
        }

        for (int i = 0; i < 7; i++) {
            if (attendance[i] == 1) {
                presentDays++;
            }
        }

        int absentDays = 7 - presentDays;
        double percentage = (presentDays * 100.0) / 7;

        System.out.println("\nWEEKLY ATTENDANCE");

        for (int i = 0; i < 7; i++) {
            if (attendance[i] == 1) {
                System.out.println("Day " + (i + 1) + ": Present");
            } else {
                System.out.println("Day " + (i + 1) + ": Absent");
            }
        }

        System.out.println("Present Days: " + presentDays);
        System.out.println("Absent Days: " + absentDays);
        System.out.printf("Attendance: %.2f%%\n", percentage);

        sc.close();
    }
}