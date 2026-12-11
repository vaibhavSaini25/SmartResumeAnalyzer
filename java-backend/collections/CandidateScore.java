package collections;

public class CandidateScore implements Comparable<CandidateScore> {

    private final int candidateId;
    private final String candidateName;
    private final double matchPercentage;

    // Constructor
    public CandidateScore(
            int candidateId,
            String candidateName,
            double matchPercentage) {

        if (candidateId <= 0) {
            throw new IllegalArgumentException(
                    "Candidate ID must be positive."
            );
        }

        if (candidateName == null || candidateName.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Candidate name cannot be empty."
            );
        }

        if (!Double.isFinite(matchPercentage)
                || matchPercentage < 0
                || matchPercentage > 100) {

            throw new IllegalArgumentException(
                    "Match percentage must be between 0 and 100."
            );
        }

        this.candidateId = candidateId;
        this.candidateName = candidateName.trim();
        this.matchPercentage = matchPercentage;
    }

    // Getters
    public int getCandidateId() {
        return candidateId;
    }

    public String getCandidateName() {
        return candidateName;
    }

    public double getMatchPercentage() {
        return matchPercentage;
    }

    // Sort candidates by highest match percentage first
    @Override
    public int compareTo(CandidateScore other) {

        if (other == null) {
            throw new NullPointerException(
                    "Cannot compare with null."
            );
        }

        return Double.compare(
                other.matchPercentage,
                this.matchPercentage
        );
    }

    // Display candidate details
    @Override
    public String toString() {

        return "Candidate ID: " + candidateId
                + ", Name: " + candidateName
                + ", Match: " + matchPercentage + "%";
    }
}