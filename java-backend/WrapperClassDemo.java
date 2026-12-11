public class WrapperClassDemo {

    public static void main(String[] args) {

        // Autoboxing
        int marks = 95;
        Integer wrappedMarks = marks;

        System.out.println("Autoboxing:");
        System.out.println("Primitive Value: " + marks);
        System.out.println("Wrapper Value: " + wrappedMarks);

        // Unboxing
        Integer score = 90;
        int primitiveScore = score;

        System.out.println("\nUnboxing:");
        System.out.println("Wrapper Value: " + score);
        System.out.println("Primitive Value: " + primitiveScore);

        // String to Integer
        String experience = "3";
        int years = Integer.parseInt(experience);

        System.out.println("\nString to Integer:");
        System.out.println("Experience: " + years);

        // Integer to String
        int salary = 50000;
        String salaryText = Integer.toString(salary);

        System.out.println("\nInteger to String:");
        System.out.println("Salary: " + salaryText);

        // Useful wrapper methods
        System.out.println("\nWrapper Methods:");
        System.out.println("Maximum Integer: " + Integer.MAX_VALUE);
        System.out.println("Minimum Integer: " + Integer.MIN_VALUE);
        System.out.println("Compare: " + Integer.compare(90, 95));
    }
}