package m3;

import java.util.*;

public class q66 {

    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a line of text:");

        String str = sc.nextLine();

        // Creating StringTokenizer object
        StringTokenizer st = new StringTokenizer(str);

        // Creating TreeSet
        TreeSet<String> ts = new TreeSet<>();

        // Tokenizing and adding into TreeSet
        while (st.hasMoreTokens()) {

            String token = st.nextToken();

            ts.add(token);
        }

        // Displaying TreeSet elements
        System.out.println("Elements in TreeSet:");

        for (String s : ts) {

            System.out.println(s);
        }
    }
}

// Example Input
// Java is a powerful programming language

// Output
// Elements in TreeSet:
// Java
// a
// is
// language
// powerful
// programming

// Explanation
// StringTokenizer breaks the input line into tokens (words).
// TreeSet stores elements:
// in sorted order
// without duplicates
// hasMoreTokens() checks availability of tokens.
// nextToken() extracts each token.