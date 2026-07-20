import java.util.Scanner;

class Session {

    String topic;
    int duration;
    String trainer;
    String room;

    // Complete constructor (main constructor)
    Session(String topic, int duration, String trainer, String room) {
        this.topic = topic;
        this.duration = duration;
        this.trainer = trainer;
        this.room = room;
    }

    // Constructor with topic and duration
    Session(String topic, int duration) {
        this(topic, duration, "Not Assigned", "Not Assigned");
    }

    // Constructor with only topic
    Session(String topic) {
        this(topic, 0, "Not Assigned", "Not Assigned");
    }

    // Display method
    void displaySession() {
        System.out.println("\nSESSION DETAILS");
        System.out.println("Topic: " + topic);
        System.out.println("Duration: " + duration + " hours");
        System.out.println("Trainer: " + trainer);
        System.out.println("Room: " + room);
    }
}


public class SessionDemo {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Topic: ");
        String topic = sc.nextLine();

        System.out.print("Duration: ");
        int duration = sc.nextInt();
        sc.nextLine();

        // Validation
        while (duration <= 0) {
            System.out.println("Duration should be greater than 0");
            System.out.print("Enter duration again: ");
            duration = sc.nextInt();
            sc.nextLine();
        }

        System.out.print("Trainer: ");
        String trainer = sc.nextLine();

        System.out.print("Room: ");
        String room = sc.nextLine();


        // Creating objects using all constructors
        Session s1 = new Session(topic);
        Session s2 = new Session(topic, duration);
        Session s3 = new Session(topic, duration, trainer, room);


        // Display final complete session
        s3.displaySession();

        sc.close();
    }
}