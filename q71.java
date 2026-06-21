package m3;
import java.util.Arrays;

public class q71 {

    // Generic method for sorting
    public static <T extends Comparable<T>> void sort(T arr[]) {

        for (int i = 0; i < arr.length - 1; i++) {

            for (int j = i + 1; j < arr.length; j++) {

                // compareTo() for comparison
                if (arr[i].compareTo(arr[j]) > 0) {

                    T temp = arr[i];
                    arr[i] = arr[j];
                    arr[j] = temp;
                }
            }
        }
    }

    public static void main(String args[]) {

        // Integer array
        Integer num[] = {40, 10, 30, 20};

        // String array
        String str[] = {"Banana", "Apple", "Mango"};

        // Sorting arrays
        sort(num);

        sort(str);

        System.out.println("Sorted Integer Array:");
        System.out.println(Arrays.toString(num));

        System.out.println("Sorted String Array:");
        System.out.println(Arrays.toString(str));
    }
}