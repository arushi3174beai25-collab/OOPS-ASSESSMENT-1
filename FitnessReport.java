import java.util.Scanner;

public class FitnessReport {

    public static double calculateBMI(double weight, double height) {
        return weight / (height * height);
    }

    public static String getBMICategory(double bmi) {

        if (bmi < 18.5) {
            return "Underweight";
        } else if (bmi < 25) {
            return "Normal";
        } else if (bmi < 30) {
            return "Overweight";
        } else {
            return "Obese";
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Input Section
        System.out.print("Enter Weight (kg): ");
        double weight = sc.nextDouble();

        System.out.print("Enter Height (m): ");
        double height = sc.nextDouble();

        if (weight <= 0 || height <= 0) {
            System.out.println("Invalid input! Weight and height must be greater than 0.");
        } else {

            // Method Calls
            double bmi = calculateBMI(weight, height);
            String category = getBMICategory(bmi);

            // Output Section
            System.out.println("\nFITNESS REPORT");
            System.out.printf("BMI: %.2f\n", bmi);
            System.out.println("Category: " + category);

            if (category.equals("Underweight")) {
                System.out.println("Recommendation: Eat a nutritious diet and consult a health expert.");
            } else if (category.equals("Normal")) {
                System.out.println("Recommendation: Maintain regular exercise and balanced diet.");
            } else if (category.equals("Overweight")) {
                System.out.println("Recommendation: Exercise regularly and follow a healthy diet.");
            } else {
                System.out.println("Recommendation: Consult a healthcare professional and adopt a healthy lifestyle.");
            }
        }

        sc.close();
    }
}