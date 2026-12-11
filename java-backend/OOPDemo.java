public class OOPDemo {

    public static void main(String[] args) {

        // Creating Resume object
        Resume resume = new Resume(
            "Vaibhav",
            "vaibhav@gmail.com",
            "Java, Python, HTML, CSS, SQL"
        );

        // Creating Job object
        Job job = new Job(
            "Java Developer",
            "Java, SQL, Spring Boot",
            500000,
            "Tech Solutions",
            "Chandigarh"
        );

        // Display Resume
        resume.displayResume(true);

        // Display Job
        job.displayJob(true);

        // Creating Candidate object
        Candidate candidate = new Candidate(
            101,
            "Vaibhav",
            "vaibhav@gmail.com",
            resume
        );

        candidate.displayRole();
        candidate.displayUser();

        // Creating Admin object
        Admin admin = new Admin(
            1,
            "Admin",
            "admin@gmail.com",
            "Human Resources"
        );

        admin.displayRole();
        admin.displayUser();

        // Polymorphism
        AppUser user1 = candidate;
        AppUser user2 = admin;

        user1.displayRole();
        user2.displayRole();

        // Resume processing
        ResumeProcessor processor = new BasicResumeProcessor();

        processor.processResume(resume);

        // Resume matching
        ResumeMatcher matcher = new ResumeMatcher(
            resume,
            job.getRequiredSkills()
        );

        matcher.calculateMatchPercentage(
            job.getRequiredSkills()
        );

        matcher.displayMatchResult();

        // Display object counts
        System.out.println("\n===== PROJECT STATISTICS =====");

        System.out.println(
            "Total Resumes: " + Resume.getResumeCount()
        );

        System.out.println(
            "Total Jobs: " + Job.getJobCount()
        );

        System.out.println(
            "Total Users: " + AppUser.getUserCount()
        );
    }
}