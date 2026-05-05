package Q10;
import java.util.Scanner;

public class q10 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        final int MONTHS_IN_YEAR = 12;

        System.out.print("Enter loan amount: $");
        double loanAmount = input.nextDouble();

        System.out.print("Enter annual interest rate (%): ");
        double annualInterestRate = input.nextDouble();

        System.out.print("Enter loan period (years): ");
        int loanPeriod = input.nextInt();

        // 1. Calculate monthly interest rate
        double monthlyInterestRate = annualInterestRate / 100.0 / MONTHS_IN_YEAR;

        // 2. Calculate number of payments
        int numberOfPayments = loanPeriod * MONTHS_IN_YEAR;

        // 3. Calculate monthly payment
        double monthlyPayment = (loanAmount * monthlyInterestRate) /
                (1 - Math.pow(1 / (1 + monthlyInterestRate), numberOfPayments));

        // 4. Calculate total payment
        double totalPayment = monthlyPayment * numberOfPayments;

        double totalInterest = totalPayment - loanAmount;

        // Display results
        System.out.println("\n" + "=" .repeat(60));
        System.out.println("LOAN CALCULATOR RESULTS");
        System.out.println("=" .repeat(60));
        System.out.printf("Loan Amount: $%.2f\n", loanAmount);
        System.out.printf("Annual Interest Rate: %.2f%%\n", annualInterestRate);
        System.out.printf("Loan Period: %d years (%d months)\n", loanPeriod, numberOfPayments);
        System.out.println("-" .repeat(60));
        System.out.printf("Monthly Interest Rate: %.4f%%\n", monthlyInterestRate * 100);
        System.out.printf("Monthly Payment: $%.2f\n", monthlyPayment);
        System.out.printf("Total Payment: $%.2f\n", totalPayment);
        System.out.printf("Total Interest Paid: $%.2f\n", totalInterest);
        System.out.println("=" .repeat(60));

        input.close();
    }
}

