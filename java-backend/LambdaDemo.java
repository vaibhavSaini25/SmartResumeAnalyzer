import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class LambdaDemo {

    public static void main(String[] args) {

        List<String> candidates = new ArrayList<>(
            Arrays.asList("Vaibhav", "Aman", "Rahul", "Priya")
        );

        System.out.println("All Candidates:");

        candidates.forEach(name -> System.out.println(name));

        System.out.println("\nCandidates Starting With A:");

        candidates.forEach(name -> {
            if (name.startsWith("A")) {
                System.out.println(name);
            }
        });

        System.out.println("\nSorted Candidates:");

        candidates.sort((a, b) -> a.compareTo(b));

        candidates.forEach(System.out::println);
    }
}