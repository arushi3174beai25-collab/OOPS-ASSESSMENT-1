import java.util.Scanner;

public class TrainingFeedback {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Student Name: ");
        String studentName = sc.nextLine();

        System.out.print("Enter Content Rating (1-5): ");
        int content = sc.nextInt();

        System.out.print("Enter Explanation Rating (1-5): ");
        int explanation = sc.nextInt();

        System.out.print("Enter Practical Rating (1-5): ");
        int practical = sc.nextInt();

        if (content < 1 || content > 5 ||
            explanation < 1 || explanation > 5 ||
            practical < 1 || practical > 5) {

            System.out.println("Invalid rating! Please enter ratings between 1 and 5.");

        } else {

            int total = content + explanation + practical;
            double average = total / 3.0;
            System.out.println("\n==============================");
            System.out.println("     TRAINING FEEDBACK");
            System.out.println("==============================");
            System.out.println("Student Name : " + studentName);
            System.out.println("Content      : " + content + "/5");
            System.out.println("Explanation  : " + explanation + "/5");
            System.out.println("Practical    : " + practical + "/5");
            System.out.printf("Average Rating: %.2f/5\n", average);
            System.out.println("==============================");
        }

        sc.close();
    }
}
