import java.util.Scanner;

public class GSTBilling {

    public static double[] addTax(double[] prices, double taxRate) {

        double[] newPrices = new double[prices.length];

        for (int i = 0; i < prices.length; i++) {
            newPrices[i] = prices[i] + (prices[i] * taxRate / 100);
        }

        return newPrices;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Number of Items: ");
        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println("Invalid number of items!");
            sc.close();
            return;
        }

        double[] prices = new double[n];

        System.out.println("Enter Item Prices:");

        for (int i = 0; i < n; i++) {

            while (true) {

                System.out.print("Item " + (i + 1) + ": ");
                prices[i] = sc.nextDouble();

                if (prices[i] >= 0) {
                    break;
                } else {
                    System.out.println("Invalid price! Enter a non-negative value.");
                }
            }
        }

        System.out.print("Enter GST Percentage: ");
        double gst = sc.nextDouble();

        if (gst < 0) {
            System.out.println("Invalid GST percentage!");
            sc.close();
            return;
        }

        double[] gstPrices = addTax(prices, gst);

        System.out.print("\nORIGINAL PRICES: ");
        for (int i = 0; i < prices.length; i++) {
            System.out.printf("%.2f ", prices[i]);
        }

        System.out.print("\nGST-ADJUSTED PRICES: ");
        for (int i = 0; i < gstPrices.length; i++) {
            System.out.printf("%.2f ", gstPrices[i]);
        }

        sc.close();
    }
}