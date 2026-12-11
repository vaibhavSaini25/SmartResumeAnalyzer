public class SkillMatrix {

    private final String[][] skillMatrix;

    // Constructor
    public SkillMatrix(int candidates, int skills) {

        if (candidates <= 0 || skills <= 0) {
            throw new IllegalArgumentException(
                    "Candidates and skills must be greater than zero."
            );
        }

        skillMatrix = new String[candidates][skills];
    }

    // Add skill
    public void addSkill(
            int candidateIndex,
            int skillIndex,
            String skill) {

        validateIndexes(candidateIndex, skillIndex);

        if (skill == null || skill.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Skill cannot be empty."
            );
        }

        skillMatrix[candidateIndex][skillIndex] = skill.trim();
    }

    // Validate array indexes
    private void validateIndexes(
            int candidateIndex,
            int skillIndex) {

        if (candidateIndex < 0
                || candidateIndex >= skillMatrix.length) {

            throw new IndexOutOfBoundsException(
                    "Invalid candidate index."
            );
        }

        if (skillIndex < 0
                || skillIndex >= skillMatrix[candidateIndex].length) {

            throw new IndexOutOfBoundsException(
                    "Invalid skill index."
            );
        }
    }

    // Display matrix
    public void displayMatrix() {

        System.out.println("\n===== CANDIDATE SKILL MATRIX =====");

        for (int i = 0; i < skillMatrix.length; i++) {

            System.out.print("Candidate " + (i + 1) + ": ");

            for (int j = 0; j < skillMatrix[i].length; j++) {

                String skill = skillMatrix[i][j];

                System.out.print(
                        (skill == null ? "Not Assigned" : skill) + " | "
                );
            }

            System.out.println();
        }
    }

    // Search skill
    public boolean searchSkill(String skill) {

        if (skill == null || skill.trim().isEmpty()) {
            return false;
        }

        for (int i = 0; i < skillMatrix.length; i++) {

            for (int j = 0; j < skillMatrix[i].length; j++) {

                if (skillMatrix[i][j] != null
                        && skillMatrix[i][j].equalsIgnoreCase(
                                skill.trim())) {

                    return true;
                }
            }
        }

        return false;
    }

    // Main method
    public static void main(String[] args) {

        try {

            SkillMatrix matrix = new SkillMatrix(3, 3);

            matrix.addSkill(0, 0, "Java");
            matrix.addSkill(0, 1, "SQL");
            matrix.addSkill(1, 0, "Python");
            matrix.addSkill(1, 1, "HTML");
            matrix.addSkill(2, 0, "JavaScript");

            matrix.displayMatrix();

            System.out.println(
                    "\nJava Found: " + matrix.searchSkill("java")
            );

            System.out.println(
                    "C++ Found: " + matrix.searchSkill("C++")
            );

        } catch (IllegalArgumentException
                | IndexOutOfBoundsException e) {

            System.out.println("Error: " + e.getMessage());
        }
    }
}