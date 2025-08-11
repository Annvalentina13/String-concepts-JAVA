import java.util.Random;
import java.util.Scanner;

public class VotingEligibility {

    // a. Generate random 2-digit ages for n students (10-99)
    public static int[] generateRandomAges(int n) {
        int[] ages = new int[n];
        Random rand = new Random();
        for (int i = 0; i < n; i++) {
            // Random age between 10 and 99
            ages[i] = 10 + rand.nextInt(90);
        }
        return ages;
    }

    // b. Check voting eligibility and return 2D array with age and voting status
    // Format: [[ageString, "true"/"false"], ...]
    public static String[][] checkVotingEligibility(int[] ages) {
        String[][] result = new String[ages.length][2];
        for (int i = 0; i < ages.length; i++) {
            int age = ages[i];
            boolean canVote;
            if (age < 0) {
                canVote = false; // invalid age cannot vote
            } else {
                canVote = age >= 18;
            }
            result[i][0] = String.valueOf(age);
            result[i][1] = String.valueOf(canVote);
        }
        return result;
    }

    // c. Display the 2D array in tabular format
    public static void displayEligibilityTable(String[][] arr) {
        System.out.println("+---------+--------------+");
        System.out.println("| Age     | Can Vote?    |");
        System.out.println("+---------+--------------+");
        for (String[] row : arr) {
            System.out.printf("| %-7s | %-12s |\n", row[0], row[1]);
        }
        System.out.println("+---------+--------------+");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        final int NUM_STUDENTS = 10;
        System.out.println("Generating random ages for " + NUM_STUDENTS + " students...");

        // Generate random ages
        int[] ages = generateRandomAges(NUM_STUDENTS);

        // Check voting eligibility
        String[][] eligibility = checkVotingEligibility(ages);

        // Display results
        displayEligibilityTable(eligibility);

        sc.close();
    }
}
