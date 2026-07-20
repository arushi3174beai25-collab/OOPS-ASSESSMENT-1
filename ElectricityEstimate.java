import java.util.Scanner;

public class ElectricityEstimate {

    public static double calculateBill(int units) {
        return units * 6;
    }

    public static double calculateBill(int units, double equipmentCharge) {
        return (units * 6) + equipmentCharge;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Consumer Types:");
        System.out.println("1. Room");
        System.out.println("2. Laboratory");

        System.out.print("Enter Consumer Type: ");
        int type = sc.nextInt();

        System.out.print("Enter Units: ");
        int units = sc.nextInt();

        if (units < 0) {
            System.out.println("Invalid units!");
            sc.close();
            return;
        }

        double energyCharge = units * 6;
        double totalCost;

        switch (type) {

            case 1:
                totalCost = calculateBill(units);

                System.out.println("\nELECTRICITY ESTIMATE");
                System.out.println("Type: Room");
                System.out.printf("Energy Charge: Rs. %.2f\n", energyCharge);
                System.out.printf("Total Cost: Rs. %.2f\n", totalCost);
                break;

            case 2:
                System.out.print("Enter Fixed Equipment Charge: ");
                double equipmentCharge = sc.nextDouble();

                if (equipmentCharge < 0) {
                    System.out.println("Invalid equipment charge!");
                } else {

                    totalCost = calculateBill(units, equipmentCharge);

                    System.out.println("\nELECTRICITY ESTIMATE");
                    System.out.println("Type: Laboratory");
                    System.out.printf("Energy Charge: Rs. %.2f\n", energyCharge);
                    System.out.printf("Equipment Charge: Rs. %.2f\n", equipmentCharge);
                    System.out.printf("Total Cost: Rs. %.2f\n", totalCost);
                }
                break;

            default:
                System.out.println("Invalid consumer type!");
        }

        sc.close();
    }
}