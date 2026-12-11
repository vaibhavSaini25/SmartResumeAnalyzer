public abstract class AppUser {

    private String name;
    private String email;
    private static int userCount = 0;

    // Constructor
    public AppUser(String name, String email) {
        this.name = name;
        this.email = email;
        userCount++;
    }

    // Abstract method
    public abstract void displayRole();

    // Display user details
    public void displayUser() {
        System.out.println("Name: " + this.name);
        System.out.println("Email: " + this.email);
    }

    // Getters
    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    // Setters
    public void setName(String name) {
        this.name = name;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    // Static method
    public static int getUserCount() {
        return userCount;
    }
}