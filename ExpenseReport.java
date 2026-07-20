import java.util.Scanner;

public class ExpenseReport {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double[] expenses = new double[7];
        double total = 0;
        int aboveBudget = 0;

        System.out.println("Enter Expenses for 7 Days:");

        for (int i = 0; i < 7; i++) {

            while (true) {

                System.out.print("Day " + (i + 1) + ": ");
                expenses[i] = sc.nextDouble();

                if (expenses[i] >= 0) {
                    break;
                } else {
                    System.out.println("Invalid expense! Enter a non-negative value.");
                }
            }
        }

        System.out.print("Enter Daily Budget Limit: ");
        double budget = sc.nextDouble();

        if (budget < 0) {
            System.out.println("Invalid budget limit!");
            sc.close();
            return;
        }

        for (int i = 0; i < 7; i++) {
            total += expenses[i];

            if (expenses[i] > budget) {
                aboveBudget++;
            }
        }

        double average = total / 7;

        System.out.println("\nEXPENSE REPORT");

        for (int i = 0; i < 7; i++) {
            System.out.printf("Day %d: Rs. %.2f\n", (i + 1), expenses[i]);
        }

        System.out.printf("Total Spending: Rs. %.2f\n", total);
        System.out.printf("Average Daily Spending: Rs. %.2f\n", average);
        System.out.println("Days Above Budget: " + aboveBudget);

        sc.close();
    }
}