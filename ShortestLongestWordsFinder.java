import java.util.Scanner;

public class ShortestLongestWordsFinder {

    // Method to find length without length()
    public static int findLength(String str) {
        int count = 0;
        try {
            while (true) {
                str.charAt(count);
                count++;
            }
        } catch (IndexOutOfBoundsException e) {
            // end of string
        }
        return count;
    }

    // Method to split text into words without split()
    public static String[] customSplit(String text) {
        int length = findLength(text);
        int spaceCount = 0;
        for (int i = 0; i < length; i++) {
            if (text.charAt(i) == ' ') {
                spaceCount++;
            }
        }

        int wordCount = spaceCount + 1;
        int[] spaceIndexes = new int[spaceCount];
        int index = 0;
        for (int i = 0; i < length; i++) {
            if (text.charAt(i) == ' ') {
                spaceIndexes[index++] = i;
            }
        }

        String[] words = new String[wordCount];
        int start = 0;
        for (int i = 0; i < wordCount; i++) {
            int end = (i == spaceCount) ? length : spaceIndexes[i];
            StringBuilder word = new StringBuilder();
            for (int j = start; j < end; j++) {
                word.append(text.charAt(j));
            }
            words[i] = word.toString();
            start = end + 1;
        }
        return words;
    }

    // Create 2D array of word and its length as string
    public static String[][] createWordLengthArray(String[] words) {
        String[][] wordLengthArr = new String[words.length][2];
        for (int i = 0; i < words.length; i++) {
            int len = findLength(words[i]);
            wordLengthArr[i][0] = words[i];
            wordLengthArr[i][1] = String.valueOf(len);
        }
        return wordLengthArr;
    }

    // Find indexes of shortest and longest strings
    public static int[] findShortestLongest(String[][] wordLengthArr) {
        int shortestIndex = 0;
        int longestIndex = 0;

        // Parse length strings back to int
        int shortestLen = Integer.parseInt(wordLengthArr[0][1]);
        int longestLen = shortestLen;

        for (int i = 1; i < wordLengthArr.length; i++) {
            int len = Integer.parseInt(wordLengthArr[i][1]);
            if (len < shortestLen) {
                shortestLen = len;
                shortestIndex = i;
            }
            if (len > longestLen) {
                longestLen = len;
                longestIndex = i;
            }
        }
        return new int[]{shortestIndex, longestIndex};
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a line of text:");
        String input = sc.nextLine();

        String[] words = customSplit(input);
        String[][] wordLengthArr = createWordLengthArray(words);
        int[] shortestLongestIndexes = findShortestLongest(wordLengthArr);

        System.out.println("\nWords with their lengths:");
        for (String[] pair : wordLengthArr) {
            System.out.println(pair[0] + " : " + pair[1]);
        }

        System.out.println("\nShortest word: " + wordLengthArr[shortestLongestIndexes[0]][0] + 
                           " (Length: " + wordLengthArr[shortestLongestIndexes[0]][1] + ")");
        System.out.println("Longest word: " + wordLengthArr[shortestLongestIndexes[1]][0] + 
                           " (Length: " + wordLengthArr[shortestLongestIndexes[1]][1] + ")");

        sc.close();
    }
}
