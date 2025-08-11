import java.util.Scanner;

public class StringLength {

    // Method to find length without using length()
    public static int findLength(String str) {
        int count = 0;
        try {
            while (true) {
                // Try to access character at current index
                str.charAt(count);
                count++;
            }
        } catch (IndexOutOfBoundsException e) {
            // Exception means we've reached the end of the string
        }
        return count;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String input = sc.next();

        int lengthUsingCustomMethod = findLength(input);
        int lengthUsingBuiltIn = input.length();

        System.out.println("Length found by custom method: " + lengthUsingCustomMethod);
        System.out.println("Length found by built-in length() method: " + lengthUsingBuiltIn);

        sc.close();
    }
}
