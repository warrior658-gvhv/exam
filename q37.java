package m2;

class Outer {

    // Private data member
    private int num = 100;

    // Private method
    private void display() {
        System.out.println("Private method of Outer class");
    }

    // Inner class
    class Inner {

        void show() {

            // Accessing private data member
            System.out.println("Value of num = " + num);

            // Accessing private method
            display();
        }
    }

    // Method of outer class
    void createInner() {

        Inner in = new Inner();

        in.show();
    }
}

public class q37 {

    public static void main(String args[]) {

        Outer obj = new Outer();

        obj.createInner();
    }
}
