public class TwoDimensionalArrayDemo {

    public static void main(String[] args) {

        int[][] candidateScores = {
            {85, 90, 88},
            {75, 80, 82},
            {95, 92, 98}
        };

        System.out.println("Candidate Scores:");

        for (int i = 0; i < candidateScores.length; i++) {

            System.out.print("Candidate " + (i + 1) + ": ");

            for (int score : candidateScores[i]) {
                System.out.print(score + " ");
            }

            System.out.println();
        }

        System.out.println("\nAverage Scores:");

        for (int i = 0; i < candidateScores.length; i++) {

            int sum = 0;

            for (int score : candidateScores[i]) {
                sum += score;
            }

            if (candidateScores[i].length == 0) {
                System.out.println("Candidate " + (i + 1) + ": No scores available");
                continue;
            }

            double average = (double) sum / candidateScores[i].length;

            System.out.printf(
                "Candidate %d: %.2f%n",
                i + 1,
                average
            );
        }
    }
}