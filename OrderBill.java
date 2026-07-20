import java.util.Scanner;

public class OrderBill {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Item Price: ");
        double price = sc.nextDouble();

        System.out.print("Enter Quantity: ");
        int quantity = sc.nextInt();

        System.out.print("Enter Delivery Charge: ");
        double deliveryCharge = sc.nextDouble();

        System.out.print("Enter Discount Percentage: ");
        double discountPercentage = sc.nextDouble();

        if (price < 0 || quantity <= 0 || deliveryCharge < 0
                || discountPercentage < 0 || discountPercentage > 100) {

            System.out.println("Invalid input! Please enter valid values.");

        } else {
            double subtotal = price * quantity;
            double discount = subtotal * discountPercentage / 100;
            double amountAfterDiscount = subtotal - discount;
            double finalAmount = amountAfterDiscount + deliveryCharge;

            System.out.println("\nORDER BILL");
            System.out.printf("Subtotal: Rs. %.2f\n", subtotal);
            System.out.printf("Discount: Rs. %.2f\n", discount);
            System.out.printf("Delivery Charge: Rs. %.2f\n", deliveryCharge);
            System.out.printf("Final Payable Amount: Rs. %.2f\n", finalAmount);
        }

        sc.close();
    }
}
