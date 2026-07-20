import java.util.Scanner;

class Student {

    int rollNumber;
    String name;
    int[] marks;
    int attendance;

    // Constructor
    Student(int rollNumber, String name, int[] marks, int attendance) {
        this.rollNumber = rollNumber;
        this.name = name;
        this.marks = marks;
        this.attendance = attendance;
    }

    // Calculate total marks
    int calculateTotal() {
        int total = 0;

        for (int i = 0; i < marks.length; i++) {
            total = total + marks[i];
        }

        return total;
    }


    // Calculate average
    double calculateAverage() {
        return calculateTotal() / 5.0;
    }


    // Pass/Fail result
    String getResult() {

        for (int i = 0; i < marks.length; i++) {

            if (marks[i] < 35) {
                return "FAIL";
            }
        }

        return "PASS";
    }


    // Attendance status
    String getAttendanceStatus() {

        if (attendance < 75) {
            return "Shortage";
        }
        else {
            return "Satisfactory";
        }
    }


    // Display student report
    void displayReport() {

        System.out.println(rollNumber + " " + name
                + " - Total: " + calculateTotal()
                + ", Average: " + calculateAverage()
                + ", Result: " + getResult()
                + ", Attendance: " + getAttendanceStatus());
    }
}


public class StudentProgressDemo {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Number of students: ");
        int n = sc.nextInt();
        sc.nextLine();


        // Validation
        while (n <= 0) {
            System.out.println("Number of students should be greater than 0");
            System.out.print("Enter again: ");
            n = sc.nextInt();
            sc.nextLine();
        }


        Student[] students = new Student[n];


        // Creating student objects
        for (int i = 0; i < n; i++) {

            System.out.println("\nStudent " + (i + 1));

            System.out.print("Roll Number: ");
            int roll = sc.nextInt();
            sc.nextLine();


            System.out.print("Name: ");
            String name = sc.nextLine();


            int[] marks = new int[5];


            System.out.println("Enter 5 subject marks:");

            for (int j = 0; j < 5; j++) {

                marks[j] = sc.nextInt();

                // Marks validation
                while (marks[j] < 0 || marks[j] > 100) {

                    System.out.println("Marks should be between 0 and 100");
                    System.out.print("Enter marks again: ");
                    marks[j] = sc.nextInt();
                }
            }


            System.out.print("Attendance: ");
            int attendance = sc.nextInt();


            // Attendance validation
            while (attendance < 0 || attendance > 100) {

                System.out.println("Attendance should be between 0 and 100");
                System.out.print("Enter attendance again: ");
                attendance = sc.nextInt();
            }


            students[i] = new Student(roll, name, marks, attendance);
        }


        // Display report
        System.out.println("\nCLASS REPORT");

        for (int i = 0; i < n; i++) {

            students[i].displayReport();
        }


        sc.close();
    }
}