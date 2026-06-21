package m3;

import java.io.*;

// Class implementing Serializable interface
class Student implements Serializable {

    int roll;
    String name;

    Student(int r, String n) {

        roll = r;
        name = n;
    }
}

public class q58 {

    public static void main(String args[]) {

        try {

            // Creating object
            Student s1 = new Student(101, "Rahul");

            // Serialization
            FileOutputStream fout =
                    new FileOutputStream("student.txt");

            ObjectOutputStream out =
                    new ObjectOutputStream(fout);

            out.writeObject(s1);

            out.close();
            fout.close();

            System.out.println("Object Serialized");

            // Deserialization
            FileInputStream fin =
                    new FileInputStream("student.txt");

            ObjectInputStream in =
                    new ObjectInputStream(fin);

            Student s = (Student) in.readObject();

            in.close();
            fin.close();

            System.out.println("Object Deserialized");
            System.out.println("Roll = " + s.roll);
            System.out.println("Name = " + s.name);

        } catch(Exception e) {

            System.out.println(e);
        }
    }
}

// Object Serialization in Java

// Object Serialization is the process of converting an object into a byte stream so that it can be:

// stored in a file
// transferred over a network
// saved for later use

// The reverse process is called Deserialization.

// In Java, serialization is achieved using:

// Serializable interface
// ObjectOutputStream
// ObjectInputStream