public class q18 {
    public static void main(String args[]) {

        // Join command line arguments
        String str = String.join(" ", args);

        // Remove punctuation
        str = str.replaceAll("[^a-zA-Z ]", "");

        // Split into words
        String words[] = str.split(" ");

        System.out.println("Output:");

        // Reverse order of words
        for (int i = words.length - 1; i >= 0; i--) {

            // Reverse each word
            StringBuffer sb = new StringBuffer(words[i]);

            System.out.print(sb.reverse() + " ");
        }
    }
}