class Enrollment {

    String enrollmentId;
    String learnerName;
    String courseName;
    double fee;
    String paymentStatus;

    Enrollment(String enrollmentId, String learnerName, String courseName, double fee, String paymentStatus) {
        this.enrollmentId = enrollmentId;
        this.learnerName = learnerName;
        this.courseName = courseName;
        this.fee = fee;
        this.paymentStatus = paymentStatus;
    }

    Enrollment(String enrollmentId, String learnerName, String courseName, double fee) {
        this(enrollmentId, learnerName, courseName, fee, "Pending");
    }

    void displayEnrollment() {
        System.out.println("ENROLLMENT RECORD");
        System.out.println("ID: " + enrollmentId);
        System.out.println("Learner: " + learnerName);
        System.out.println("Course: " + courseName);
        System.out.printf("Fee: Rs. %.2f\n", fee);
        System.out.println("Payment Status: " + paymentStatus);
    }
}

public class EnrollmentDemo {

    public static void main(String[] args) {

        Enrollment e1 = new Enrollment(
                "E101",
                "Aman",
                "Java Programming",
                12000
        );

        Enrollment e2 = new Enrollment(
                "E102",
                "Neha",
                "Python Programming",
                15000,
                "Paid"
        );

        e1.displayEnrollment();

        System.out.println();

        e2.displayEnrollment();
    }
}