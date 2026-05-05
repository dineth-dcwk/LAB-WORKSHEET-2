package Q3;
import java.util.Scanner;

public class q3 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter Celsius: ");
        double celsius = input.nextDouble();
        double fahrenheit = (1.8 * celsius) + 32;
        System.out.printf("%.2f°C = %.2f°F\n", celsius, fahrenheit);
        input.close();
    }
}

