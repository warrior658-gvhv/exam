public class q2 {
    public static void main(String[] args) {

        int[][][] arr = new int[3][4][6];

        int largest, smallest;

        // Filling array with random values
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 4; j++) {
                for (int k = 0; k < 6; k++) {

                    arr[i][j][k] = (int)(Math.random() * 100);

                }
            }
        }

        // Assume first element as largest and smallest
        largest = arr[0][0][0];
        smallest = arr[0][0][0];

        // Finding largest and smallest values
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 4; j++) {
                for (int k = 0; k < 6; k++) {

                    if (arr[i][j][k] > largest)
                        largest = arr[i][j][k];

                    if (arr[i][j][k] < smallest)
                        smallest = arr[i][j][k];
                }
            }
        }

        // Displaying result
        System.out.println("Largest value = " + largest);
        System.out.println("Smallest value = " + smallest);
    }
}