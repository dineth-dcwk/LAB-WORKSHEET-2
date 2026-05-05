package Q1;

public class q1 {
    public static void main(String[] args) {
        // Question 1a: Square root of B² + 4AC
        double A = 2.0, B = 3.0, C = 4.0;
        double resultA = Math.sqrt(Math.pow(B, 2) + 4 * A * C);
        System.out.println("1a: √(B² + 4AC) = " + resultA);

        // Question 1b: Square root of X + 4Y³
        double X = 5.0, Y = 2.0;
        double resultB = Math.sqrt(X + 4 * Math.pow(Y, 3));
        System.out.println("1b: √(X + 4Y³) = " + resultB);

        // Question 1c: Cube root of the product of X and Y
        double resultC = Math.cbrt(X * Y);
        System.out.println("1c: ∛(X × Y) = " + resultC);

        // Question 1d: Area of a circle
        double radius = 5.0;
        double area = Math.PI * Math.pow(radius, 2);
        System.out.println("1d: Area of circle = " + area);
    }
}


