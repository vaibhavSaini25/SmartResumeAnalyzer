public interface Matchable {

    boolean matches(String requiredSkills);

    double calculateMatchPercentage(String requiredSkills);

    void displayMatchResult();
}