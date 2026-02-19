import java.util.Scanner;
public class CharCounter {

    // Method that demonstrates recursion with chars and ints, using ASCII table values.
    public static void countChars(char[] chars, int index, int[] counts) {
        // Index will continue until meeting array length.
        if (index >= chars.length) {
            return;
        }

        // Create variable to quantify the incoming chars as ints.
        int charValue = chars[index];
        /*
        Instructing program to ignore any value that isn't related to lowercase letters
        and their ASCII table values.
         */
        if (charValue >= 97 && charValue <= 122) {
            // Subtract 97 to reflect ASCII table for the entire alphabet(a-z).
            counts[charValue - 97]++;
        }

        /*
        Recursion call, instructs to index applicable chars within array while increasing
        by 1 every time. The counts array is passed for tracking totals.
         */
        countChars(chars, index + 1, counts);
    }

    // Recursion method to display the results of each letter alongside their quantity.
    public static void printCounts(int[] counts, int index) {
        // Base case, instructing to stop after all 26 alphabetic letters are covered,
        if (index >= 26) {
            return;
        }

        /*
        Instructing program to only index and print chars that appeared from user input.
        If counts[index] is 0, the letter isn't found and is therefore skipped.
         */
        if (counts[index] > 0) {
            // Add 97 to reverse mapping of array index back into char.
            char letter = (char) (index + 97);
            System.out.println("" + letter + " : " + counts[index]);
        }

        // Recursion call, instructing to move on to the next letter within the array.
        printCounts(counts, index + 1);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Please enter at least two sentences, so we can quantify " +
                "how many of each letter you used:");
        String input = scanner.nextLine();

        // Converting the string of letters into an array to process each individually.
        char[] charArray = input.toCharArray();

        // Create new variable starting at 0 that matches the array length.
        int[] counts = new int[charArray.length];

        /*
        Recursion call, passing user input as singular chars. Starting with an index of 0.
        Along with the counts array to track accumulated totals of each letter.
         */
        countChars(charArray, 0, counts);

        System.out.println("Results from user input: ");
        // Start recursive printing from an index of 0 or 'a' on ASCII table.
        printCounts(counts, 0);

        scanner.close();
    }
}
