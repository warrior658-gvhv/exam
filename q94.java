package m4;

interface Add {

    int sum(int a, int b);
}

public class q94 {

    public static void main(String args[]) {

        // Lambda expression for addition
        Add obj = (a, b) -> a + b;

        int result = obj.sum(10, 20);

        System.out.println("Sum = " + result);
    }
}
