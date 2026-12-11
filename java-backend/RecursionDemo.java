public class RecursionDemo {

    static int calculateFactorial(int number) {

        if (number == 0 || number == 1) {
            return 1;
        }

        return number * calculateFactorial(number - 1);
    }

    static int calculateTotalScore(int[] scores, int index) {

        if (index == scores.length) {
            return 0;
        }

        return scores[index] + calculateTotalScore(scores, index + 1);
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