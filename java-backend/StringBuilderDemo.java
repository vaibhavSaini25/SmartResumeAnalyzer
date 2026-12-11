public class StringBuilderDemo {

    public static void main(String[] args) {

        StringBuilder report = new StringBuilder();

        // 1. Append
        report.append("SMART RESUME ANALYZER\n");
        report.append("--------------------\n");
        report.append("Candidate Name: Vaibhav\n");
        report.append("Skills: Java, SQL, React\n");
        report.append("Experience: 2 Years\n");

        System.out.println("Original Report:");
        System.out.println(report);

        // 2. Insert
        String heading = "RESUME ANALYSIS REPORT\n";
        report.insert(0, heading);

        System.out.println("\nAfter Inserting:");
        System.out.println(report);

        // 3. Replace
        report.replace(
                0,
                heading.length(),
                "CANDIDATE REPORT\n"
        );

        System.out.println("\nAfter Replacing:");
        System.out.println(report);

        // 4. Delete
        String separator = "--------------------\n";
        int separatorIndex = report.indexOf(separator);

        if (separatorIndex != -1) {
            report.delete(
                    separatorIndex,
                    separatorIndex + separator.length()
            );
        }

        System.out.println("\nAfter Deleting:");
        System.out.println(report);

        // 5. Reverse
        report.reverse();

        System.out.println("\nAfter Reversing:");
        System.out.println(report);

        // 6. Length
        System.out.println("\nReport Length: " + report.length());
    }
}