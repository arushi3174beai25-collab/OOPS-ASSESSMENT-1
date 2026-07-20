import java.util.Scanner;

public class ParkingFeeCalculator {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Vehicle Types:");
        System.out.println("1. Two-Wheeler");
        System.out.println("2. Car");

        System.out.print("Enter Vehicle Type: ");
        int vehicleType = sc.nextInt();

        System.out.print("Enter Parking Hours (1-12): ");
        int hours = sc.nextInt();

        if (hours < 1 || hours > 12) {
            System.out.println("Invalid parking hours! Enter hours between 1 and 12.");
        } else {

            int fee = 0;
            String vehicle = "";

            switch (vehicleType) {

                case 1:
                    vehicle = "Two-Wheeler";
                    if (hours == 1) {
                        fee = 10;
                    } else {
                        fee = 10 + (hours - 1) * 5;
                    }
                    break;

                case 2:
                    vehicle = "Car";
                    if (hours == 1) {
                        fee = 20;
                    } else {
                        fee = 20 + (hours - 1) * 10;
                    }
                    break;

                default:
                    System.out.println("Invalid vehicle type!");
                    sc.close();
                    return;
            }

            System.out.println("\n========================");
            System.out.println("      PARKING FEE");
            System.out.println("========================");
            System.out.println("Vehicle : " + vehicle);
            System.out.println("Hours   : " + hours);
            System.out.println("Fee     : Rs. " + fee);
            System.out.println("========================");
        }

        sc.close();
    }
}