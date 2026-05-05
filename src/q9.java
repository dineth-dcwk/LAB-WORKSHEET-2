package Q9;
import java.util.Scanner;

public class q9 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter principal amount (P): $");
        double P = input.nextDouble();

        System.out.print("Enter annual interest rate (R in %): ");
        double R = input.nextDouble();

        System.out.print("Enter number of years (N): ");
        int N = input.nextInt();

        double amount = P * Math.pow((1 + (R / 100)), N);
        double interestEarned = amount - P;

        System.out.println("=" .repeat(50));
        System.out.printf("Initial Investment: $%.2f\n", P);
        System.out.printf("Interest Rate: %.2f%%\n", R);
        System.out.printf("Time Period: %d years\n", N);
        System.out.printf("Final Amount: $%.2f\n", amount);
        System.out.printf("Interest Earned: $%.2f\n", interestEarned);
        System.out.println("=" .repeat(50));

        input.close();
    }
}
