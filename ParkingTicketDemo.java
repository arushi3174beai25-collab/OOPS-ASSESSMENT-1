import java.util.Scanner;

class Vehicle {

    String vehicleNumber;
    int vehicleType;

    // Constructor
    Vehicle(String vehicleNumber, int vehicleType) {
        this.vehicleNumber = vehicleNumber;
        this.vehicleType = vehicleType;
    }


    // Get vehicle name
    String getVehicleType() {

        if (vehicleType == 1) {
            return "Two-wheeler";
        }
        else {
            return "Car";
        }
    }
}


class ParkingTicket {

    Vehicle vehicle;
    int hours;
    int fee;


    // Constructor
    ParkingTicket(Vehicle vehicle, int hours) {

        this.vehicle = vehicle;
        this.hours = hours;
        calculateFee();
    }


    // Calculate parking fee
    void calculateFee() {

        if (vehicle.vehicleType == 1) {

            // Two-wheeler: Rs 10 per hour
            fee = hours * 10;

        }
        else {

            // Car: Rs 15 per hour
            fee = hours * 15;
        }
    }


    // Display ticket
    void displayTicket(int ticketNumber) {

        System.out.println("TICKET " + ticketNumber + ": "
                + vehicle.vehicleNumber + ", "
                + vehicle.getVehicleType() + ", "
                + hours + " hours, Fee Rs. "
                + fee);
    }
}


public class ParkingTicketDemo {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);


        System.out.print("Number of vehicles: ");
        int n = sc.nextInt();
        sc.nextLine();


        // Validation
        while (n <= 0) {

            System.out.println("Number of vehicles should be greater than 0");
            System.out.print("Enter again: ");
            n = sc.nextInt();
            sc.nextLine();
        }


        ParkingTicket[] tickets = new ParkingTicket[n];

        int totalRevenue = 0;


        // Input and ticket generation
        for (int i = 0; i < n; i++) {

            System.out.println("\nVehicle " + (i + 1));


            System.out.print("Vehicle Number: ");
            String number = sc.nextLine();


            System.out.print("Vehicle Type (1-Two wheeler, 2-Car): ");
            int type = sc.nextInt();


            // Vehicle type validation
            while (type != 1 && type != 2) {

                System.out.println("Enter only 1 or 2");
                System.out.print("Vehicle Type: ");
                type = sc.nextInt();
            }


            System.out.print("Hours: ");
            int hours = sc.nextInt();
            sc.nextLine();


            // Hours validation
            while (hours <= 0) {

                System.out.println("Hours should be greater than 0");
                System.out.print("Enter hours again: ");
                hours = sc.nextInt();
                sc.nextLine();
            }


            Vehicle v = new Vehicle(number, type);

            tickets[i] = new ParkingTicket(v, hours);


            totalRevenue = totalRevenue + tickets[i].fee;
        }


        // Print all tickets
        System.out.println();

        for (int i = 0; i < n; i++) {

            tickets[i].displayTicket(i + 1);
        }


        System.out.println("Total Revenue: Rs. " + totalRevenue);


        sc.close();
    }
}