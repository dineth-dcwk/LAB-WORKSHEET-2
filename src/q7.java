package Q7;
import java.util.Scanner;

public class q7 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter weight in kilograms: ");
        int weight = input.nextInt();

        System.out.print("Enter height in centimeters: ");
        int height = input.nextInt();

        double bmi = weight / Math.pow((height / 100.0), 2);

        System.out.println("=" .repeat(50));
        System.out.printf("Weight: %d kg\n", weight);
        System.out.printf("Height: %d cm\n", height);
        System.out.printf("Your BMI is: %.2f\n", bmi);

        // BMI Category
        if (bmi < 18.5) {
            System.out.println("Category: Underweight");
        } else if (bmi >= 18.5 && bmi < 25) {
            System.out.println("Category: Normal (Healthy weight)");
        } else if (bmi >= 25 && bmi < 30) {
            System.out.println("Category: Overweight");
        } else {
            System.out.println("Category: Obese");
        }

        System.out.println("Note: Normal BMI range is 20-25");
        System.out.println("=" .repeat(50));

        input.close();
    }
}

