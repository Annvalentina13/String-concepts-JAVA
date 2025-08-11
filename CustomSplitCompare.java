import java.util.Scanner;

public class CustomSplitCompare {

    // Method to find length without using length()
    public static int findLength(String str) {
        int count = 0;
        try {
            while (true) {
                str.charAt(count);
                count++;
            }
        } catch (IndexOutOfBoundsException e) {
            // End of string
        }
        return count;
    }

    // Method to split string into words without using split()
    public static String[] customSplit(String text) {
        // 1. Count words by counting spaces + 1
        int length = findLength(text);
        int spaceCount = 0;
        for (int i = 0; i < length; i++) {
            if (text.charAt(i) == ' ') {
                spaceCount++;
            }
        }
        int wordCount = spaceCount + 1;

        // 2. Store indexes of spaces in an array
        int[] spaceIndexes = new int[spaceCount];
        int index = 0;
        for (int i = 0; i < length; i++) {
            if (text.charAt(i) == ' ') {
                spaceIndexes[index++] = i;
            }
        }

        // 3. Extract words using indexes of spaces
        String[] words = new String[wordCount];

        int start = 0;
        for (int i = 0; i < wordCount; i++) {
            int end;
            if (i == spaceCount) {
                // Last word till end of string
                end = length;
            } else {
                end = spaceIndexes[i];
            }

            // Build word character by character
            StringBuilder word = new StringBuilder();
            for (int j = start; j < end; j++) {
                word.append(text.charAt(j));
            }
            words[i] = word.toString();

            start = end + 1;
        }
        return words;
    }

    // Method to compare two string arrays
    public static boolean compareStringArrays(String[] arr1, String[] arr2) {
        if (arr1 == null || arr2 == null) return false;
        if (arr1.length != arr2.length) return false;

        for (int i = 0; i < arr1.length; i++) {
            if (!arr1[i].equals(arr2[i])) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a line of text:");
        String input = sc.nextLine();

        // Custom split method
        String[] customSplitWords = customSplit(input);

        // Built-in split method
        String[] builtInSplitWords = input.split(" ");

        // Compare arrays
        boolean arraysEqual = compareStringArrays(customSplitWords, builtInSplitWords);

        System.out.println("Custom split result:");
        for (String w : customSplitWords) {
            System.out.println("'" + w + "'");
        }

        System.out.println("\nBuilt-in split result:");
        for (String w : builtInSplitWords) {
            System.out.println("'" + w + "'");
        }

        System.out.println("\nAre both split results equal? " + arraysEqual);

        sc.close();
    }
}
