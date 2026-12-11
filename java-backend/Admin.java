public class Admin extends AppUser {

    private int adminId;
    private String department;

    // Constructor
    public Admin(int adminId, String name, String email,
                 String department) {

        super(name, email);

        this.adminId = adminId;
        this.department = department;
    }

    // Method overriding
    @Override
    public void displayRole() {
        System.out.println("Role: Administrator");
    }

    // Display admin details
    @Override
    public void displayUser() {

        System.out.println("\n----- ADMIN DETAILS -----");

        System.out.println("Admin ID: " + adminId);

        super.displayUser();

        System.out.println("Department: " + department);
    }

    // Getters
    public int getAdminId() {
        return adminId;
    }

    public String getDepartment() {
        return department;
    }

    // Setters
    public void setAdminId(int adminId) {
        this.adminId = adminId;
    }

    public void setDepartment(String department) {
        this.department = department;
    }
}