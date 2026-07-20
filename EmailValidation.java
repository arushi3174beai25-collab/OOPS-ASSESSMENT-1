import java.util.Scanner;

public class EmailValidation {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Email: ");
        String email = sc.nextLine().trim();

        System.out.print("Enter Required Domain: ");
        String domain = sc.nextLine().trim();

        int firstAt = email.indexOf('@');
        int lastAt = email.lastIndexOf('@');

        System.out.println("\nEMAIL VALIDATION");
        System.out.println("Email: " + email);

        if (firstAt <= 0) {
            System.out.println("Status: Invalid email (No character before @)");
        } 
        else if (firstAt != lastAt) {
            System.out.println("Status: Invalid email (More than one @ symbol)");
        } 
        else if (!email.endsWith(domain)) {
            System.out.println("Status: Invalid college email");
        } 
        else {
            System.out.println("Status: Valid college email");
        }

        sc.close();
    }
}