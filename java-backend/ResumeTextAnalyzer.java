public class ResumeTextAnalyzer {

    private String resumeText;

    // Constructor
    public ResumeTextAnalyzer(String resumeText) {
        this.resumeText = resumeText;
    }

    // String immutability
    public void demonstrateStringImmutability() {

        String original = resumeText;

        String modified = original.concat(" Java Developer");

        System.out.println("Original String: " + original);
        System.out.println("Modified String: " + modified);
    }

    // String Pool
    public void demonstrateStringPool() {

        String s1 = "Java";
        String s2 = "Java";
        String s3 = new String("Java");

        System.out.println("s1 == s2: " + (s1 == s2));
        System.out.println("s1 == s3: " + (s1 == s3));
        System.out.println("s1 equals s3: " + s1.equals(s3));
    }

    // StringBuilder
    public String buildResume() {

        StringBuilder builder = new StringBuilder();

        builder.append("RESUME DETAILS\n");
        builder.append("Skills: ");
        builder.append(resumeText);
        builder.append("\nStatus: Active");

        return builder.toString();
    }

    // StringBuffer
    public String createResumeReport() {

        StringBuffer buffer = new StringBuffer();

        buffer.append("SMART RESUME ANALYZER\n");
        buffer.append("Resume: ");
        buffer.append(resumeText);
        buffer.append("\nAnalysis Completed");

        return buffer.toString();
    }

    // Wrapper Classes
    public void demonstrateWrapperClasses() {

        Integer experience = Integer.valueOf(2);
        Double matchPercentage = Double.valueOf(85.5);
        Boolean eligible = Boolean.valueOf(true);

        System.out.println("Experience: " + experience);
        System.out.println("Match Percentage: " + matchPercentage);
        System.out.println("Eligible: " + eligible);

        // Autoboxing
        int years = experience;

        // Unboxing
        Double percentage = matchPercentage;

        System.out.println("Years: " + years);
        System.out.println("Percentage: " + percentage);
    }

    // Main method
    public static void main(String[] args) {

        ResumeTextAnalyzer analyzer =
            new ResumeTextAnalyzer("Java, Python, SQL");

        analyzer.demonstrateStringImmutability();

        analyzer.demonstrateStringPool();

        System.out.println("\n" + analyzer.buildResume());

        System.out.println("\n" + analyzer.createResumeReport());

        analyzer.demonstrateWrapperClasses();
    }
}