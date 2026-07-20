import java.util.Scanner;

class Product {
    String productId;
    String name;
    double price;
    int quantity;

    // Parameterized constructor using this keyword
    Product(String productId, String name, double price, int quantity) {
        this.productId = productId;
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    // Method to calculate total value
    double calculateTotalValue() {
        return price * quantity;
    }

    // Method to display product details
    void displayProduct() {
        System.out.println("\nPRODUCT BILL");
        System.out.println("Product: " + productId + " - " + name);
        System.out.println("Price: Rs. " + price);
        System.out.println("Quantity: " + quantity);
        System.out.println("Total Value: Rs. " + calculateTotalValue());
    }
}

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Product ID: ");
        String id = sc.nextLine();

        System.out.print("Name: ");
        String name = sc.nextLine();

        System.out.print("Price: ");
        double price = sc.nextDouble();

        // Validation for price
        while (price <= 0) {
            System.out.println("Price should be greater than 0");
            System.out.print("Enter price again: ");
            price = sc.nextDouble();
        }

        System.out.print("Quantity: ");
        int quantity = sc.nextInt();

        // Validation for quantity
        while (quantity <= 0) {
            System.out.println("Quantity should be greater than 0");
            System.out.print("Enter quantity again: ");
            quantity = sc.nextInt();
        }

        Product p1 = new Product(id, name, price, quantity);

        p1.displayProduct();

        sc.close();
    }
}