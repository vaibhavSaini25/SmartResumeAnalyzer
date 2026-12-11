package collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class CandidateRankingDemo {

    public static void main(String[] args) {

        ArrayList<CandidateScore> candidates = new ArrayList<>();

        candidates.add(new CandidateScore(101, "Vaibhav", 85.5));
        candidates.add(new CandidateScore(102, "Aman", 95.0));
        candidates.add(new CandidateScore(103, "Rahul", 75.0));
        candidates.add(new CandidateScore(104, "Priya", 90.0));

        System.out.println("Original Candidate List:");

        for (CandidateScore candidate : candidates) {
            System.out.println(candidate);
        }

        // Sorting using Comparable
        Collections.sort(candidates);

        System.out.println("\nRanking Using Comparable:");

        for (CandidateScore candidate : candidates) {
            System.out.println(candidate);
        }

        // Sorting using Comparator
        Collections.sort(
            candidates,
            Comparator.comparing(CandidateScore::getCandidateName)
        );

        System.out.println("\nSorting By Candidate Name:");

        for (CandidateScore candidate : candidates) {
            System.out.println(candidate);
        }

        // Sorting by match percentage
        candidates.sort(
            Comparator.comparingDouble(
                CandidateScore::getMatchPercentage
            ).reversed()
        );

        System.out.println("\nHighest Match First:");

        for (CandidateScore candidate : candidates) {
            System.out.println(candidate);
        }
    }
}