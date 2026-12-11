import java.util.Arrays;

public class ArrayOperationsDemo {

    public static void main(String[] args) {

        int[] scores = {85, 92, 76, 95, 88};

        System.out.println("Original Scores:");
        System.out.println(Arrays.toString(scores));

        // Sorting
        Arrays.sort(scores);

        System.out.println("\nSorted Scores:");
        System.out.println(Arrays.toString(scores));

        // Searching
        int index = Arrays.binarySearch(scores, 92);

        System.out.println("\nIndex of 92: " + index);

        // Copying
        int[] copiedScores = Arrays.copyOf(scores, scores.length);

        System.out.println("\nCopied Array:");
        System.out.println(Arrays.toString(copiedScores));

        // Reversing
        int[] reversedScores = new int[scores.length];

        for (int i = 0; i < scores.length; i++) {
            reversedScores[i] = scores[scores.length - 1 - i];
        }

        System.out.println("\nReversed Array:");
        System.out.println(Arrays.toString(reversedScores));

        // Finding maximum and minimum
        System.out.println("\nMaximum Score: " + scores[scores.length - 1]);
        System.out.println("Minimum Score: " + scores[0]);

        // Sum and average
        int sum = 0;

        for (int score : scores) {
            sum += score;
        }

        double average = (double) sum / scores.length;

        System.out.println("\nTotal Score: " + sum);
        System.out.println("Average Score: " + average);
    }
}