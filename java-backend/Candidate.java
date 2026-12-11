public class Candidate extends AppUser {

    private int candidateId;
    private Resume resume;

    // Constructor
    public Candidate(int candidateId, String name, String email) {
        super(name, email);
        this.candidateId = candidateId;
    }

    // Constructor overloading
    public Candidate(int candidateId, String name,
                     String email, Resume resume) {

        super(name, email);
        this.candidateId = candidateId;
        this.resume = resume;
    }

    // Method overriding
    @Override
    public void displayRole() {
        System.out.println("Role: Candidate");
    }

    // Display candidate details
    @Override
    public void displayUser() {
        System.out.println("\n----- CANDIDATE DETAILS -----");

        System.out.println("Candidate ID: " + candidateId);

        super.displayUser();

        if (resume != null) {
            resume.displayResume();
        }
    }

    // Getters
    public int getCandidateId() {
        return candidateId;
    }

    public Resume getResume() {
        return resume;
    }

    // Setters
    public void setCandidateId(int candidateId) {
        this.candidateId = candidateId;
    }

    public void setResume(Resume resume) {
        this.resume = resume;
    }
}