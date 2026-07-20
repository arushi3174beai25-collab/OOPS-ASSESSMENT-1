import java.util.Scanner;

class Room {

    int roomNumber;
    String roomType;
    double dailyRate;
    boolean available;

    Room(int roomNumber, String roomType, double dailyRate) {
        this.roomNumber = roomNumber;
        this.roomType = roomType;
        this.dailyRate = dailyRate;
        this.available = true;
    }

    void bookRoom(int days) {

        if (!available) {
            System.out.println("Room is already booked.");
            return;
        }

        if (days <= 0) {
            System.out.println("Invalid number of days!");
            return;
        }

        available = false;

        double amount = dailyRate * days;

        System.out.println("\nBOOKING DETAILS");
        System.out.println("Room: " + roomNumber + " - " + roomType);
        System.out.println("Days: " + days);
        System.out.printf("Total Amount: Rs. %.2f\n", amount);
        System.out.println("Status: Booked");
    }

    void displayRoom() {

        System.out.println("\nROOM DETAILS");
        System.out.println("Room Number: " + roomNumber);
        System.out.println("Room Type: " + roomType);
        System.out.printf("Daily Rate: Rs. %.2f\n", dailyRate);

        if (available) {
            System.out.println("Availability: Available");
        } else {
            System.out.println("Availability: Booked");
        }
    }
}

public class HotelBooking {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Room Number: ");
        int roomNumber = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Room Type: ");
        String roomType = sc.nextLine().trim();

        double dailyRate;

        while (true) {

            System.out.print("Enter Daily Rate: ");
            dailyRate = sc.nextDouble();

            if (dailyRate > 0) {
                break;
            } else {
                System.out.println("Invalid daily rate!");
            }
        }

        Room room1 = new Room(roomNumber, roomType, dailyRate);
        Room room2 = new Room(306, "Standard", 1800);

        System.out.print("Enter Stay Days: ");
        int days = sc.nextInt();

        room1.bookRoom(days);

        System.out.println("\nTrying to book the same room again...");
        room1.bookRoom(2);

        room2.displayRoom();

        sc.close();
    }
}