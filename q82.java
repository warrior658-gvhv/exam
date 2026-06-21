package m3;
interface CheckNumber {

    boolean check(int n);
}

public class q82 {

    // Method returning lambda expression for odd check
    static CheckNumber isOdd() {

        return (n) -> (n % 2 != 0);
    }

    // Method returning lambda expression for prime check
    static CheckNumber isPrime() {

        return (n) -> {

            if (n < 2)
                return false;

            for (int i = 2; i <= n / 2; i++) {

                if (n % i == 0)
                    return false;
            }

            return true;
        };
    }

    public static void main(String args[]) {

        CheckNumber odd = isOdd();

        CheckNumber prime = isPrime();

        System.out.println("15 is odd: " +
                odd.check(15));

        System.out.println("17 is prime: " +
                prime.check(17));
    }
}