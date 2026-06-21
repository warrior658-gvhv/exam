package m3;

import java.util.*;

public class q65 {

    // Generic method for searching
    public static <T> boolean search(List<T> list, T key) {

        for (T element : list) {

            if (element.equals(key)) {
                return true;
            }
        }

        return false;
    }

    public static void main(String args[]) {

        // Integer list
        List<Integer> numList =
                Arrays.asList(10, 20, 30, 40);

        // String list
        List<String> strList =
                Arrays.asList("Red", "Blue", "Green");

        System.out.println(
            search(numList, 30)
        );

        System.out.println(
            search(strList, "Blue")
        );
    }
}
// Output
// true
// true

// Explanation
// <T> represents generic type.
// Method can work with any type of list:
// Integer
// String
// Double
// etc.
// equals() is used to compare list elements with the search key.