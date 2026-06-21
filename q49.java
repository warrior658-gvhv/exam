package m2;

class Vehicle {

    // Protected instance variables
    protected String regnNumber;
    protected int speed;
    protected String color;
    protected String ownerName;

    // Constructor
    Vehicle(String r, int s, String c, String o) {

        regnNumber = r;
        speed = s;
        color = c;
        ownerName = o;
    }

    // Method of Vehicle class
    void showData() {

        System.out.println("This is a vehicle class");
    }
}

// Bus class
class Bus extends Vehicle {

    // Private instance variable
    private int routeNumber;

    // Constructor
    Bus(String r, int s, String c, String o, int rn) {

        super(r, s, c, o);

        routeNumber = rn;
    }

    // Overriding showData()
    void showData() {

        super.showData();

        System.out.println("Bus Details:");
        System.out.println("Registration Number : " + regnNumber);
        System.out.println("Speed               : " + speed);
        System.out.println("Color               : " + color);
        System.out.println("Owner Name          : " + ownerName);
        System.out.println("Route Number        : " + routeNumber);
    }
}

// Car class
class Car extends Vehicle {

    // Private instance variable
    private String manufacturerName;

    // Constructor
    Car(String r, int s, String c, String o, String m) {

        super(r, s, c, o);

        manufacturerName = m;
    }

    // Overriding showData()
    void showData() {

        super.showData();

        System.out.println("Car Details:");
        System.out.println("Registration Number : " + regnNumber);
        System.out.println("Speed               : " + speed);
        System.out.println("Color               : " + color);
        System.out.println("Owner Name          : " + ownerName);
        System.out.println("Manufacturer Name   : " + manufacturerName);
    }
}

// Main class
public class q49 {

    public static void main(String args[]) {

        Bus b = new Bus("WB1234", 60, "Red", "Rahul", 45);

        Car c = new Car("WB5678", 120, "Black", "Amit", "Honda");

        b.showData();

        System.out.println();

        c.showData();
    }
}
