package collections;

import java.util.Comparator;

public class JobComparator implements Comparator<CandidateScore> {

    @Override
    public int compare(CandidateScore c1, CandidateScore c2) {

        return Double.compare(
            c2.getMatchPercentage(),
            c1.getMatchPercentage()
        );
    }
}