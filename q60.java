package m3;

// Load Factor in Hashing-Based Collection

// Load factor is the measure of how full a hashing collection like HashMap or Hashtable is.

// It is defined as:

// Load Factor=
// Capacity of Hash Table
// Number of Elements
// 	​


// Default load factor in Java is:

// 0.75

// which means:

// when 75% of the hash table becomes full,
// Java automatically increases the size of the hash table.

// This process is called Rehashing.

// What Happens When Load Factor Exceeds Default Value?

// When the number of elements exceeds:

// capacity × load factor

// then:

// A new larger hash table is created.
// Existing elements are rehashed and copied into new table.
// Capacity increases automatically.

// This improves searching and insertion efficiency.
import java.util.HashMap;

public class q60 {

    public static void main(String args[]) {

        // Initial capacity = 4
        // Load factor = 0.75
        HashMap<Integer, String> map =
                new HashMap<>(4, 0.75f);

        // Adding elements
        map.put(1, "A");
        map.put(2, "B");
        map.put(3, "C");
        map.put(4, "D");

        // Display map
        System.out.println(map);
    }
}

// Explanation

// Initial capacity:

// 4

// Load factor:

// 0.75

// Threshold value:

// 4 × 0.75 = 3

// So after inserting more than 3 elements:

// rehashing occurs
// capacity increases automatically.
// Conclusion
// Load factor controls performance of hashing collections.
// Higher load factor saves memory but may reduce speed.
// Lower load factor increases speed but uses more memory.
// Java automatically performs rehashing when threshold is exceeded.