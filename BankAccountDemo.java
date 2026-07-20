import java.util.Scanner;

class BankAccount {

    int accountNumber;
    String holderName;
    double balance;

    void assignData(int accountNumber, String holderName, double balance) {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.balance = balance;
    }

    void deposit(double amount) {

        if (amount > 0) {
            balance += amount;
            System.out.println("Deposit Successful.");
        } else {
            System.out.println("Invalid deposit amount!");
        }
    }

    void withdraw(double amount) {

        if (amount <= 0) {
            System.out.println("Invalid withdrawal amount!");
        } 
        else if (amount > balance) {
            System.out.println("Insufficient Balance!");
        } 
        else {
            balance -= amount;
            System.out.println("Withdrawal Successful.");
        }
    }

    void displayAccount() {
        System.out.println("\nACCOUNT SUMMARY");
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Holder: " + holderName);
        System.out.printf("Final Balance: Rs. %.2f\n", balance);
    }
}

public class BankAccountDemo {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        BankAccount account1 = new BankAccount();
        BankAccount account2 = new BankAccount();

        System.out.println("Enter Details for Account 1");

        System.out.print("Account Number: ");
        int accountNumber = sc.nextInt();
        sc.nextLine();

        System.out.print("Holder Name: ");
        String holderName = sc.nextLine();

        double balance;
        while (true) {
            System.out.print("Opening Balance: ");
            balance = sc.nextDouble();

            if (balance >= 0) {
                break;
            } else {
                System.out.println("Invalid balance! Enter a non-negative value.");
            }
        }

        account1.assignData(accountNumber, holderName, balance);

        System.out.print("Deposit Amount: ");
        double deposit = sc.nextDouble();
        account1.deposit(deposit);

        System.out.print("Withdrawal Amount: ");
        double withdrawal = sc.nextDouble();
        account1.withdraw(withdrawal);

        account2.assignData(1002, "Rahul", 8000);

        account1.displayAccount();
        account2.displayAccount();

        sc.close();
    }
}