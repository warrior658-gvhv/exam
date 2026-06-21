public class q17 {
    public static void main(String args[]) {

        // Sorting according to string length
        for (int i = 0; i < args.length - 1; i++) {

            for (int j = i + 1; j < args.length; j++) {

                if (args[i].length() > args[j].length()) {

                    String temp = args[i];
                    args[i] = args[j];
                    args[j] = temp;
                }
            }
        }

        // Display sorted strings
        System.out.println("Strings after sorting:");

        for (String s : args) {
            System.out.println(s);
        }
    }
}