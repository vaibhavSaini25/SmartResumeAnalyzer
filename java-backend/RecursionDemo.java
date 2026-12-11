public class RecursionDemo {

    // Calculate factorial using recursion
    static int calculateFactorial(int number) {

        if (number < 0 || number > 12) {
            throw new IllegalArgumentException(
                    "Number must be between 0 and 12."
            );
        }

        // Base condition
        if (number == 0 || number == 1) {
            return 1;
        }

        // Recursive call
        return number * calculateFactorial(number - 1);
    }

    // Calculate total candidate score using recursion
    static int calculateTotalScore(int[] scores, int index) {

        if (scores == null) {
            throw new IllegalArgumentException(
                    "Scores array cannot be null."
            );
        }

        if (index < 0 || index > scores.length) {
            throw new IllegalArgumentException(
                    "Invalid array index."
            );
        }

        // Base condition
        if (index == scores.length) {
            return 0;
        }

        // Recursive call
        return Math.addExact(
                scores[index],
                calculateTotalScore(scores, index + 1)
        );
    }

    public static void main(String[] args) {

        int number = 5;

        System.out.println("Number: " + number);

        System.out.println(
                "Factorial: " + calculateFactorial(number)
        );

        int[] scores = {85, 90, 75, 95, 80};

        System.out.println(
                "Total Candidate Score: "
                + calculateTotalScore(scores, 0)
        );
    }
}