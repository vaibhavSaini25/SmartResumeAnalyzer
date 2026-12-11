public class StringBuilderDemo {

    public static void main(String[] args) {

        StringBuilder report = new StringBuilder();

        // Append
        report.append("SMART RESUME ANALYZER\n");
        report.append("---------------------\n");
        report.append("Candidate Name: Vaibhav\n");
        report.append("Skills: Java, SQL, React\n");
        report.append("Experience: 2 Years\n");

        System.out.println("Original Report:");
        System.out.println(report);

        // Insert
        report.insert(0, "RESUME ANALYSIS REPORT\n");

        System.out.println("\nAfter Inserting:");
        System.out.println(report);

        // Replace
        int experienceIndex = report.indexOf("2 Years");

        if (experienceIndex != -1) {
            report.replace(
                    experienceIndex,
                    experienceIndex + "2 Years".length(),
                    "3 Years"
            );
        }

        System.out.println("\nAfter Replacing:");
        System.out.println(report);

        // Delete
        int skillsIndex = report.indexOf("Skills:");
        int experienceStart = report.indexOf(
                "Experience:",
                skillsIndex
        );

        if (skillsIndex != -1 && experienceStart != -1) {
            report.delete(skillsIndex, experienceStart);
        }

        System.out.println("\nAfter Deleting:");
        System.out.println(report);

        // Reverse a copy
        StringBuilder reversedReport =
                new StringBuilder(report).reverse();

        System.out.println("\nReversed Report:");
        System.out.println(reversedReport);

        // Length
        System.out.println(
                "\nReport Length: " + report.length()
        );
    }
}