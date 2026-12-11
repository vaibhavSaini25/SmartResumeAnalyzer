import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class StreamAPIDemo {

    public static void main(String[] args) {

        List<String> candidates = Arrays.asList(
            "Vaibhav", "Aman", "Rahul", "Priya", "Arjun"
        );

        System.out.println("All Candidates:");
        candidates.stream()
                .forEach(System.out::println);

        System.out.println("\nCandidates Starting With A:");
        candidates.stream()
                .filter(name -> name.startsWith("A"))
                .forEach(System.out::println);

        System.out.println("\nUppercase Candidate Names:");
        candidates.stream()
                .map(String::toUpperCase)
                .forEach(System.out::println);

        List<String> sortedCandidates = candidates.stream()
                .sorted()
                .collect(Collectors.toList());

        System.out.println("\nSorted Candidates:");
        System.out.println(sortedCandidates);

        long count = candidates.stream()
                .filter(name -> name.length() > 5)
                .count();

        System.out.println("\nNames With More Than 5 Characters: " + count);
    }
}