import java.util.Scanner;

public class q10 {

    // Function to check prime number
    static boolean isPrime(int n) {

        if (n < 2)
            return false;

        for (int i = 2; i <= n / 2; i++) {
            if (n % i == 0)
                return false;
        }

        return true;
    }

    // Function to count digits
    static int countDigits(int n) {

        int count = 0;

        while (n > 0) {
            count++;
            n = n / 10;
        }

        return count;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        int original = num;
        int digits = countDigits(num);

        boolean circularPrime = true;

        for (int i = 0; i < digits; i++) {

            // Check prime
            if (!isPrime(num)) {
                circularPrime = false;
                break;
            }

            // Cyclic shift
            int firstDigit = num / (int)Math.pow(10, digits - 1);

            int remaining = num % (int)Math.pow(10, digits - 1);

            num = remaining * 10 + firstDigit;
        }

        if (circularPrime)
            System.out.println(original + " is a Circular Prime");
        else
            System.out.println(original + " is not a Circular Prime");
    }
}