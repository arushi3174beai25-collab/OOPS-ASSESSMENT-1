import java.util.Scanner;

public class CollegeAdmissionProfile {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Roll Number: ");
        int rollNumber = sc.nextInt();

        System.out.print("Enter Semester (1-8): ");
        int semester = sc.nextInt();

        sc.nextLine();

        System.out.print("Enter Programme: ");
        String programme = sc.nextLine();

        System.out.print("Enter Email: ");
        String email = sc.nextLine();

        System.out.print("Enter City: ");
        String city = sc.nextLine();

        if (semester < 1 || semester > 8) {
            System.out.println("Invalid semester! Please enter a value between 1 and 8.");
        } else {
            System.out.println("\n==============================");
            System.out.println("     ADMISSION PROFILE");
            System.out.println("==============================");
            System.out.println("Name        : " + name);
            System.out.println("Roll Number : " + rollNumber);
            System.out.println("Programme   : " + programme);
            System.out.println("Semester    : " + semester);
            System.out.println("Email       : " + email);
            System.out.println("City        : " + city);
            System.out.println("==============================");
        }
        sc.close();
    }
}