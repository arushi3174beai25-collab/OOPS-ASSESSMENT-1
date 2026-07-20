import java.util.Scanner;

class Learner {

    String learnerId;
    String name;
    double courseFee;
    double amountPaid;
    int[] attendance;


    // Constructor
    Learner(String learnerId, String name, double courseFee,
            double amountPaid, int[] attendance) {

        this.learnerId = learnerId;
        this.name = name;
        this.courseFee = courseFee;
        this.amountPaid = amountPaid;
        this.attendance = attendance;
    }


    // Calculate pending fee
    double calculatePendingFee() {

        return courseFee - amountPaid;
    }


    // Calculate attendance percentage
    double calculateAttendancePercentage() {

        int present = 0;

        for (int i = 0; i < attendance.length; i++) {

            if (attendance[i] == 1) {
                present++;
            }
        }

        return (present * 100.0) / 7;
    }


    // Check certificate eligibility
    String isCertificateEligible() {

        if (calculatePendingFee() > 0) {

            return "Not Eligible (fee pending)";
        }
        else if (calculateAttendancePercentage() < 75) {

            return "Not Eligible (attendance shortage)";
        }
        else {

            return "Eligible";
        }
    }


    // Display learner report
    void displayReport() {

        System.out.println("\nLEARNER REPORT");
        System.out.println("ID: " + learnerId);
        System.out.println("Name: " + name);
        System.out.println("Pending Fee: Rs. " + calculatePendingFee());
        System.out.println("Attendance: " 
                + calculateAttendancePercentage() + "%");
        System.out.println("Certificate Eligibility: "
                + isCertificateEligible());
    }
}


public class LearnerDemo {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);


        System.out.print("Learner ID: ");
        String id = sc.nextLine();


        System.out.print("Name: ");
        String name = sc.nextLine();


        System.out.print("Course fee: ");
        double fee = sc.nextDouble();


        while (fee <= 0) {

            System.out.println("Course fee should be greater than 0");
            System.out.print("Enter fee again: ");
            fee = sc.nextDouble();
        }


        System.out.print("Amount paid: ");
        double paid = sc.nextDouble();


        while (paid < 0 || paid > fee) {

            System.out.println("Paid amount should be between 0 and course fee");
            System.out.print("Enter amount again: ");
            paid = sc.nextDouble();
        }


        int[] attendance = new int[7];


        System.out.println("Enter attendance for 7 sessions (1-Present, 0-Absent):");


        for (int i = 0; i < 7; i++) {

            attendance[i] = sc.nextInt();


            while (attendance[i] != 0 && attendance[i] != 1) {

                System.out.println("Enter only 0 or 1");
                System.out.print("Enter again: ");
                attendance[i] = sc.nextInt();
            }
        }


        Learner l1 = new Learner(id, name, fee, paid, attendance);


        l1.displayReport();


        sc.close();
    }
}