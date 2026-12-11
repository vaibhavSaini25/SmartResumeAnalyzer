class ResumeDetails {

    public String candidateName = "Vaibhav";

    private String email = "vaibhav@example.com";

    protected String skill = "Java";

    String qualification = "B.Tech";

    public void displayEmail() {
        System.out.println("Email: " + email);
    }
}

public class AccessModifierDemo {

    public static void main(String[] args) {

        ResumeDetails resume = new ResumeDetails();

        System.out.println("Candidate Name: " + resume.candidateName);

        resume.displayEmail();

        System.out.println("Skill: " + resume.skill);

        System.out.println("Qualification: " + resume.qualification);
    }
}