public class InnerClassDemo {

    private String candidateName = "Vaibhav";

    class ResumeDetails {

        private String qualification = "B.Tech";
        private String skill = "Java";

        void displayDetails() {

            System.out.println("Candidate Name: " + candidateName);
            System.out.println("Qualification: " + qualification);
            System.out.println("Primary Skill: " + skill);
        }
    }

    public static void main(String[] args) {

        InnerClassDemo analyzer = new InnerClassDemo();

        InnerClassDemo.ResumeDetails resume =
            analyzer.new ResumeDetails();

        resume.displayDetails();
    }
}