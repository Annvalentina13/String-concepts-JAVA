import java.util.Scanner;

public class TrimUsingCharAt {

    // Method to find start and end index without leading/trailing spaces
    public static int[] findTrimIndexes(String str) {
        int length = 0;
        try {
            while (true) {
                str.charAt(length);
                length++;
            }
        } catch (IndexOutOfBoundsException e) {}

        int start = 0;
        // Find first non-space from start
        while (start < length && str.charAt(start) == ' ') {
            start++;
        }

        int end = length - 1;
        // Find first non-space from end
        while (end >= start && str.charAt(end) == ' ') {
            end--;
        }

        return new int[] {start, end};
    }

    // Method to create substring from start to end index (inclusive) using charAt()
    public static String customSubstring(String str, int start, int end) {
        if (start > end) {
            return ""; // no characters if start > end
        }
        StringBuilder sb = new StringBuilder();
        for (int i = start; i <= end; i++) {
            sb.append(str.charAt(i));
        }
        return sb.toString();
    }

    // Method to compare two strings using charAt()
    public static boolean compareStrings(String s1, String s2) {
        int len1 = 0;
        int len2 = 0;
        try {
            while (true) {
                s1.charAt(len1);
                len1++;
            }
        } catch (IndexOutOfBoundsException e) {}
        try {
            while (true) {
                s2.charAt(len2);
                len2++;
            }
        } catch (IndexOutOfBoundsException e) {}

        if (len1 != len2) {
            return false;
        }

        for (int i = 0; i < len1; i++) {
            if (s1.charAt(i) != s2.charAt(i)) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a string with leading and trailing spaces:");
        String input = sc.nextLine();

        int[] trimIndexes = findTrimIndexes(input);
        String trimmedCustom = customSubstring(input, trimIndexes[0], trimIndexes[1]);

        String trimmedBuiltIn = input.trim();

        System.out.println("Trimmed using custom method: '" + trimmedCustom + "'");
        System.out.println("Trimmed using built-in trim(): '" + trimmedBuiltIn + "'");

        boolean areEqual = compareStrings(trimmedCustom, trimmedBuiltIn);
        System.out.println("Are both trimmed strings equal? " + areEqual);

        sc.close();
    }
}
