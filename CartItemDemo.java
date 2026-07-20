import java.util.Scanner;

class CartItem {

    String itemName;
    double unitPrice;
    int quantity;

    // Constructor
    CartItem(String itemName, double unitPrice, int quantity) {
        this.itemName = itemName;
        this.unitPrice = unitPrice;
        this.quantity = quantity;
    }

    // Update quantity and return current object
    CartItem updateQuantity(int quantity) {
        this.quantity = quantity;
        return this;
    }

    // Calculate total amount
    double calculateAmount() {
        return unitPrice * quantity;
    }

    // Display cart details
    void displayCartItem() {
        System.out.println("\nCART ITEM");
        System.out.println("Item: " + itemName);
        System.out.println("Unit Price: Rs. " + unitPrice);
        System.out.println("Updated Quantity: " + quantity);
        System.out.println("Current Total: Rs. " + calculateAmount());
    }
}


public class CartItemDemo {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Item: ");
        String item = sc.nextLine();

        System.out.print("Unit price: ");
        double price = sc.nextDouble();

        // Price validation
        while (price <= 0) {
            System.out.println("Price should be greater than 0");
            System.out.print("Enter price again: ");
            price = sc.nextDouble();
        }

        System.out.print("Initial quantity: ");
        int initialQuantity = sc.nextInt();

        // Quantity validation
        while (initialQuantity <= 0) {
            System.out.println("Quantity should be greater than 0");
            System.out.print("Enter quantity again: ");
            initialQuantity = sc.nextInt();
        }

        System.out.print("Updated quantity: ");
        int updatedQuantity = sc.nextInt();

        // Updated quantity validation
        while (updatedQuantity <= 0) {
            System.out.println("Quantity should be greater than 0");
            System.out.print("Enter quantity again: ");
            updatedQuantity = sc.nextInt();
        }


        CartItem c1 = new CartItem(item, price, initialQuantity);

        // Method chaining using return this
        c1.updateQuantity(updatedQuantity).displayCartItem();

        sc.close();
    }
}