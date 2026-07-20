import java.util.Scanner;

class Student {

    int rollNo;
    String name;
    int marks;
    double attendance;

    void assignData(int rollNo, String name, int marks, double attendance) {
        this.rollNo = rollNo;
        this.name = name;
        this.marks = marks;
        this.attendance = attendance;
    }

    String calculateResult() {
        if (marks >= 40) {
            return "PASS";
        } else {
            return "FAIL";
        }
    }

    void displayProfile() {
        System.out.println(rollNo + " - " + name + " - Marks: " + marks
                + " - Attendance: " + attendance + "% - " + calculateResult());
    }
}

public class StudentProfile {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Number of Students: ");
        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println("Invalid number of students!");
            sc.close();
            return;
        }

        Student[] students = new Student[n];

        for (int i = 0; i < n; i++) {

            students[i] = new Student();

            System.out.println("\nEnter Details of Student " + (i + 1));

            System.out.print("Roll Number: ");
            int rollNo = sc.nextInt();

            sc.nextLine();

            System.out.print("Name: ");
            String name = sc.nextLine();

            int marks;
            while (true) {
                System.out.print("Marks: ");
                marks = sc.nextInt();

                if (marks >= 0 && marks <= 100) {
                    break;
                } else {
                    System.out.println("Invalid marks! Enter between 0 and 100.");
                }
            }

            double attendance;
            while (true) {
                System.out.print("Attendance (%): ");
                attendance = sc.nextDouble();

                if (attendance >= 0 && attendance <= 100) {
                    break;
                } else {
                    System.out.println("Invalid attendance! Enter between 0 and 100.");
                }
            }

            students[i].assignData(rollNo, name, marks, attendance);
        }

        System.out.println("\nSTUDENT PROFILES");

        for (int i = 0; i < n; i++) {
            students[i].displayProfile();
        }

        sc.close();
    }
}