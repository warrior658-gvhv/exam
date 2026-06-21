class Outer {

    // Private field
    private int num = 10;

    // Private method
    private void display() {
        System.out.println("Value of num = " + num);
    }

    // Inner class
    class Inner {

        void modify() {

            // Modifying outer class field
            num = 50;
            System.out.println("Value to be modified:");
            // Calling outer class method
            display();
        }
    }

    // Method of outer class
    void showEffect() {

        System.out.println("Before modification:");
        display();

        // Creating object of inner class
        Inner in = new Inner();

        // Calling inner class method
        in.modify();

        System.out.println("After modification:");
        display();
    }
}

public class q30 {

    public static void main(String args[]) {

        Outer obj = new Outer();
        obj.showEffect();
    }
} 