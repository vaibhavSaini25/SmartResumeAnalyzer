import java.util.Arrays;

public class ResumeStatistics {

    private final int[] matchScores;

    // Constructor
    public ResumeStatistics(int[] matchScores) {

        if (matchScores == null || matchScores.length == 0) {
            throw new IllegalArgumentException(
                    "Match scores cannot be null or empty."
            );
        }

        // Validate scores
        for (int score : matchScores) {

            if (score < 0 || score > 100) {
                throw new IllegalArgumentException(
                        "Match scores must be between 0 and 100."
                );
            }
        }

        // Defensive copy
        this.matchScores = Arrays.copyOf(
                matchScores,
                matchScores.length
        );
    }

    // Calculate average score
    public double calculateAverage() {

        int sum = 0;

        for (int score : matchScores) {
            sum += score;
        }

        return (double) sum / matchScores.length;
    }

    // Find highest score
    public int findHighestScore() {

        int highest = matchScores[0];

        for (int score : matchScores) {

            if (score > highest) {
                highest = score;
            }
        }

        return highest;
    }

    // Find lowest score
    public int findLowestScore() {

        int lowest = matchScores[0];

        for (int score : matchScores) {

            if (score < lowest) {
                lowest = score;
            }
        }

        return lowest;
    }

    // Display all scores
    public void displayScores() {

        System.out.println("Candidate Match Scores:");

        for (int i = 0; i < matchScores.length; i++) {

            System.out.println(
                    "Candidate " + (i + 1)
                            + ": " + matchScores[i] + "%"
            );
        }
    }

    // Display sorted scores without changing original array
    public void displaySortedScores() {

        int[] sortedScores = Arrays.copyOf(
                matchScores,
                matchScores.length
        );

        Arrays.sort(sortedScores);

        System.out.println("\nSorted Match Scores:");

        for (int score : sortedScores) {
            System.out.println(score + "%");
        }
    }

    // Main method
    public static void main(String[] args) {

        int[] scores = {85, 70, 95, 60, 90};

        try {

            ResumeStatistics statistics =
                    new ResumeStatistics(scores);

            statistics.displayScores();

            System.out.printf(
                    "\nAverage Score: %.2f%%%n",
                    statistics.calculateAverage()
            );

            System.out.println(
                    "Highest Score: "
                            + statistics.findHighestScore() + "%"
            );

            System.out.println(
                    "Lowest Score: "
                            + statistics.findLowestScore() + "%"
            );

            statistics.displaySortedScores();

        } catch (IllegalArgumentException e) {

            System.out.println(
                    "Error: " + e.getMessage()
            );
        }
    }
}