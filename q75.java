package m3;

import java.util.HashMap;
import java.util.Map;

public class q75 {

    public static void main(String args[]) {

        // Creating HashMap
        HashMap<String, Integer> hm =
                new HashMap<>();

        // Storing student names and marks
        hm.put("Rahul", 85);
        hm.put("Amit", 92);
        hm.put("Sneha", 78);
        hm.put("Riya", 95);

        // Displaying all entries
        System.out.println("Student Details:");

        for (Map.Entry<String, Integer> e : hm.entrySet()) {

            System.out.println(
                e.getKey() + " : " + e.getValue()
            );
        }

        // Finding highest scorer
        String topper = "";
        int highest = 0;

        for (Map.Entry<String, Integer> e : hm.entrySet()) {

            if (e.getValue() > highest) {

                highest = e.getValue();

                topper = e.getKey();
            }
        }

        System.out.println("\nHighest Scorer:");
        System.out.println(
            topper + " : " + highest
        );
    }
}


// Output
// Student Details:
// Rahul : 85
// Amit : 92
// Sneha : 78
// Riya : 95

// Highest Scorer:
// Riya : 95


// Explanation
// HashMap stores data in key-value pairs.
// Key → Student Name
// Value → Marks
// entrySet() is used to access all entries.
// Loop is used to find the highest marks and corresponding student.