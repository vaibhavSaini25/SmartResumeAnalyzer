public class Job {

    private static int jobCount = 0;

    private String jobTitle;
    private String requiredSkills;
    private double salary;
    private String companyName;
    private String location;

    // Default constructor
    public Job() {
        this("Not Provided", "Not Provided", 0.0,
             "Not Provided", "Not Provided");
    }

    // Parameterized constructor
    public Job(String jobTitle, String requiredSkills) {
        this(jobTitle, requiredSkills, 0.0,
             "Not Provided", "Not Provided");
    }

    // Constructor overloading
    public Job(String jobTitle, String requiredSkills,
               double salary, String companyName, String location) {

        this.jobTitle = jobTitle;
        this.requiredSkills = requiredSkills;
        this.salary = salary;
        this.companyName = companyName;
        this.location = location;

        jobCount++;
    }

    // Display method
    public void displayJob() {
        displayJob(false);
    }

    // Method overloading
    public void displayJob(boolean showCount) {

        System.out.println("\n----- JOB DETAILS -----");

        System.out.println("Job Title: " + this.jobTitle);
        System.out.println("Required Skills: " + this.requiredSkills);
        System.out.println("Salary: " + this.salary);
        System.out.println("Company: " + this.companyName);
        System.out.println("Location: " + this.location);

        if (showCount) {
            System.out.println("Total Jobs Created: " + jobCount);
        }
    }

    // Setters
    public void setJobTitle(String jobTitle) {
        this.jobTitle = jobTitle;
    }

    public void setRequiredSkills(String requiredSkills) {
        this.requiredSkills = requiredSkills;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    // Getters
    public String getJobTitle() {
        return this.jobTitle;
    }

    public String getRequiredSkills() {
        return this.requiredSkills;
    }

    public double getSalary() {
        return this.salary;
    }

    public String getCompanyName() {
        return this.companyName;
    }

    public String getLocation() {
        return this.location;
    }

    // Static method
    public static int getJobCount() {
        return jobCount;
    }
}