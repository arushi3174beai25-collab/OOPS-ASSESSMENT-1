import java.util.Scanner;

public class DigitalWallet {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Initial Balance: Rs. ");
        double balance = sc.nextDouble();

        if (balance < 0) {
            System.out.println("Invalid balance! Balance cannot be negative.");
            sc.close();
            return;
        }

        int choice;
        double amount;

        do {

            System.out.println("\n========== DIGITAL WALLET ==========");
            System.out.println("1. Add Money");
            System.out.println("2. Make Payment");
            System.out.println("3. View Balance");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter Amount to Add: Rs. ");
                    amount = sc.nextDouble();

                    if (amount > 0) {
                        balance += amount;
                        System.out.println("Money added successfully.");
                        System.out.printf("Current Balance: Rs. %.2f\n", balance);
                    } else {
                        System.out.println("Invalid amount!");
                    }
                    break;

                case 2:
                    System.out.print("Enter Payment Amount: Rs. ");
                    amount = sc.nextDouble();

                    if (amount <= 0) {
                        System.out.println("Invalid amount!");
                    } else if (amount > balance) {
                        System.out.println("Insufficient balance!");
                    } else {
                        balance -= amount;
                        System.out.println("Payment completed.");
                        System.out.printf("Current Balance: Rs. %.2f\n", balance);
                    }
                    break;

                case 3:
                    System.out.printf("Current Balance: Rs. %.2f\n", balance);
                    break;

                case 4:
                    System.out.println("Thank you.");
                    break;

                default:
                    System.out.println("Invalid choice! Please select between 1 and 4.");
            }

        } while (choice != 4);

        sc.close();
    }
}