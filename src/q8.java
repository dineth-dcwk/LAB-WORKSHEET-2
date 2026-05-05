package Q8;
import java.util.Scanner;

public class q8 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        final double PI = 3.14;

        System.out.print("Enter the radius of the sphere: ");
        double radius = input.nextDouble();

        double volume = (4.0 / 3.0) * PI * Math.pow(radius, 3);

        System.out.println("=" .repeat(50));
        System.out.printf("Radius: %.2f units\n", radius);
        System.out.printf("Volume of sphere: %.2f cubic units\n", volume);
        System.out.println("=" .repeat(50));

        input.close();
    }
}

