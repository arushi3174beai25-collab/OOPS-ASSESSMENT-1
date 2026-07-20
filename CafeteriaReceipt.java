import java.util.Scanner;

public class CafeteriaReceipt {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Item Name: ");
        String itemName = sc.nextLine();

        System.out.print("Enter Unit Price: ");
        double unitPrice = sc.nextDouble();

        System.out.print("Enter Quantity: ");
        int quantity = sc.nextInt();

        System.out.print("Enter GST Rate (%): ");
        double gstRate = sc.nextDouble();

        // Validation
        if (unitPrice < 0 || quantity <= 0 || gstRate < 0 || gstRate > 100) {
            System.out.println("Invalid input! Please enter valid values.");
        } else {

            double subtotal = unitPrice * quantity;
            double gstAmount = subtotal * gstRate / 100;
            double grandTotal = subtotal + gstAmount;

            System.out.println("\n==============================");
            System.out.println("     CAFETERIA RECEIPT");
            System.out.println("==============================");
            System.out.println("Item: " + itemName);
            System.out.printf("Subtotal: Rs. %.2f\n", subtotal);
            System.out.printf("GST: Rs. %.2f\n", gstAmount);
            System.out.printf("Grand Total: Rs. %.2f\n", grandTotal);
            System.out.println("==============================");
        }

        sc.close();
    }
}
