import java.util.ArrayList;

public class GenericsDemo<T> {

    private T data;

    public GenericsDemo(T data) {
        this.data = data;
    }

    public T getData() {
        return data;
    }

    public void setData(T data) {
        this.data = data;
    }

    public static <E> void displayArray(E[] array) {
        for (E element : array) {
            System.out.println(element);
        }
    }

    public static void main(String[] args) {

        GenericsDemo<String> candidate =
                new GenericsDemo<>("Vaibhav");

        GenericsDemo<Integer> candidateId =
                new GenericsDemo<>(101);

        GenericsDemo<Double> matchPercentage =
                new GenericsDemo<>(85.5);

        System.out.println("Candidate Name: " + candidate.getData());
        System.out.println("Candidate ID: " + candidateId.getData());
        System.out.println("Match Percentage: " + matchPercentage.getData());

        String[] skills = {"Java", "Python", "SQL"};

        System.out.println("\nCandidate Skills:");
        GenericsDemo.displayArray(skills);
    }
}