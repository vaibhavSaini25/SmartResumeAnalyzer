public class TwoDimensionalArrayDemo {

    // Calculate average score
    public static double calculateAverage(int[] scores) {

        if (scores == null || scores.length == 0) {
            return 0.0;
        }

        int sum = 0;

        for (int score : scores) {
            sum += score;
        }

        return (double) sum / scores.length;
    }

    // Find highest score
    public static int findHighestScore(int[] scores) {

        if (scores == null || scores.length == 0) {
            return -1;
        }

        int highest = scores[0];

        for (int score : scores) {
            if (score > highest) {
                highest = score;
            }
        }

        return highest;
    }

    public static void main(String[] args) {

        int[][] candidateScores = {
            {85, 90, 88},
            {75, 80, 82},
            {95, 92, 98}
        };

        System.out.println("===== CANDIDATE SCORES =====");

        for (int i = 0; i < candidateScores.length; i++) {

            System.out.print("Candidate " + (i + 1) + ": ");

            for (int score : candidateScores[i]) {
                System.out.print(score + " ");
            }

            System.out.println();
        }

        System.out.println("\n===== CANDIDATE ANALYSIS =====");

        for (int i = 0; i < candidateScores.length; i++) {

            double average =
                    calculateAverage(candidateScores[i]);

            int highest =
                    findHighestScore(candidateScores[i]);

            System.out.println("\nCandidate " + (i + 1));
            System.out.printf("Average Score: %.2f%n", average);
            System.out.println("Highest Score: " + highest);
        }
    }
}
