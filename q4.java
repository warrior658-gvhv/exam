import java.util.Scanner;

public class q4 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter value of x in degree: ");
        double x = sc.nextDouble();

        // Convert degree to radian
        x = x * Math.PI / 180;

        double term = x;
        double sum = 0;
        int n = 1;

        while (Math.abs(term) >= 1e-5) {

            sum = sum + term;

            // Calculate next term
            term = (-term * x * x) / ((2 * n) * (2 * n + 1));

            n++;
        }

        System.out.println("sin(x) = " + sum);
    }
}

///Formula:
///term = (-term * x * x) / ((2 * n) * (2 * n + 1));