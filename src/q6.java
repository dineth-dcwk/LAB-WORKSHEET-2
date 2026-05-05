package Q6;
import java.util.Scanner;
import java.time.Year;

public class q6 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter the year you were born: ");
        int birthYear = input.nextInt();

        int currentYear = Year.now().getValue();
        int age = currentYear - birthYear;

        System.out.println("=" .repeat(50));
        System.out.printf("Year born: %d\n", birthYear);
        System.out.printf("Current year: %d\n", currentYear);
        System.out.printf("Your age is: %d years old\n", age);
        System.out.println("=" .repeat(50));

        input.close();
    }
}

