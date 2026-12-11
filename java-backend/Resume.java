public class Resume {

    // Static variable
    private static int resumeCount = 0;

    // Private data members
    private String name;
    private String email;
    private String skills;

    // Default constructor
    public Resume() {
        this("Not Provided", "Not Provided", "Not Provided");
    }

    // Parameterized constructor
    public Resume(String name, String email, String skills) {
        this.name = name;
        this.email = email;
        this.skills = skills;

        resumeCount++;
    }

    // Method overloading
    public void displayResume() {
        displayResume(false);
    }

    public void displayResume(boolean showCount) {

        System.out.println("\n----- RESUME DETAILS -----");

        System.out.println("Name: " + this.name);
        System.out.println("Email: " + this.email);
        System.out.println("Skills: " + this.skills);

        if (showCount) {
            System.out.println("Total Resumes Created: " + resumeCount);
        }
    }

    // Setters
    public void setName(String name) {
        this.name = name;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setSkills(String skills) {
        this.skills = skills;
    }

    // Getters
    public String getName() {
        return this.name;
    }

    public String getEmail() {
        return this.email;
    }

    public String getSkills() {
        return this.skills;
    }

    // Static method
    public static int getResumeCount() {
        return resumeCount;
    }
}