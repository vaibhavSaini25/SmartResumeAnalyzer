public class StringMethodsDemo {

    public static void main(String[] args) {

        String name = "Vaibhav";
        String skills = "Java, Python, SQL";

        // Length
        System.out.println("Name Length: " + name.length());

        // Uppercase and lowercase
        System.out.println("Uppercase: " + name.toUpperCase());
        System.out.println("Lowercase: " + name.toLowerCase());

        // Character at index
        System.out.println("Character at index 2: " + name.charAt(2));

        // Substring
        System.out.println("Substring: " + name.substring(0, 4));

        // Contains
        System.out.println("Contains Java: " + skills.contains("Java"));

        // Replace
        System.out.println("Replace: " + skills.replace("Python", "React"));

        // Split
        String[] skillArray = skills.split(", ");

        System.out.println("\nCandidate Skills:");

        for (String skill : skillArray) {
            System.out.println(skill);
        }

        // Equals
        System.out.println("\nEquals: " + name.equals("Vaibhav"));

        // Equals Ignore Case
        System.out.println("Ignore Case: " + name.equalsIgnoreCase("VAIBHAV"));

        // Trim
        String email = "  vaibhav@example.com  ";

        System.out.println("Trimmed Email: " + email.trim());

        // Index Of
        System.out.println("Index of Java: " + skills.indexOf("Java"));

        // Starts With and Ends With
        System.out.println("Starts With Java: " + skills.startsWith("Java"));
        System.out.println("Ends With SQL: " + skills.endsWith("SQL"));
    }
}