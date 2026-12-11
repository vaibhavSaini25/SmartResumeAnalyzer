package collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class CollectionUtilsDemo {

    public static void main(String[] args) {

        ArrayList<String> skills = new ArrayList<>();

        skills.add("Java");
        skills.add("Python");
        skills.add("HTML");
        skills.add("SQL");
        skills.add("CSS");

        System.out.println("Original Skills: " + skills);

        Collections.sort(skills);
        System.out.println("Sorted Skills: " + skills);

        Collections.reverse(skills);
        System.out.println("Reversed Skills: " + skills);

        Collections.shuffle(skills);
        System.out.println("Shuffled Skills: " + skills);

        System.out.println("Minimum Skill: " +
                Collections.min(skills));

        System.out.println("Maximum Skill: " +
                Collections.max(skills));

        System.out.println("Frequency of Java: " +
                Collections.frequency(skills, "Java"));

        Collections.replaceAll(skills, "Java", "Core Java");
        System.out.println("After Replacement: " + skills);

        ArrayList<Integer> scores = new ArrayList<>();

        scores.add(75);
        scores.add(95);
        scores.add(85);
        scores.add(60);

        scores.sort(Comparator.reverseOrder());

        System.out.println("Candidate Scores: " + scores);
    }
}