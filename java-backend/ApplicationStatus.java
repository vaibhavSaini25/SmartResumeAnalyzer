public enum ApplicationStatus {

    PENDING,
    UNDER_REVIEW,
    SHORTLISTED,
    ACCEPTED,
    REJECTED;

    public void displayStatus() {
        System.out.println("Application Status: " + this);
    }

    public static void main(String[] args) {

        ApplicationStatus status = ApplicationStatus.PENDING;

        status.displayStatus();

        System.out.println("\nAll Application Statuses:");

        for (ApplicationStatus s : ApplicationStatus.values()) {
            System.out.println(s);
        }

        System.out.println("\nStatus Comparison:");

        if (status == ApplicationStatus.PENDING) {
            System.out.println("Application is waiting for review.");
        }

        System.out.println("\nStatus From String:");

        ApplicationStatus newStatus =
                ApplicationStatus.valueOf("ACCEPTED");

        System.out.println(newStatus);
    }
}