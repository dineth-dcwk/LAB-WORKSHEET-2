package Q5;
import java.util.Scanner;

public class q5 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter temperature in degrees Fahrenheit: ");
        double fahrenheit = input.nextDouble();

        double celsius = (5.0 / 9.0) * (fahrenheit - 32);

        System.out.printf("%.2f°F = %.2f°C\n", fahrenheit, celsius);

        input.close();
    }
}

