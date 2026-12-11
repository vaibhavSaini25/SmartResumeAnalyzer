class PersonDetails {

    String name;
    int age;

    PersonDetails(String name, int age) {
        this.name = name;
        this.age = age;
    }

    void displayInfo() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
}

class JobApplicant extends PersonDetails {

    String qualification;

    JobApplicant(String name, int age, String qualification) {
        super(name, age);
        this.qualification = qualification;
    }

    @Override
    void displayInfo() {
        super.displayInfo();
        System.out.println("Qualification: " + qualification);
    }
}

class ExperiencedApplicant extends JobApplicant {

    int experience;

    ExperiencedApplicant(
        String name,
        int age,
        String qualification,
        int experience
    ) {
        super(name, age, qualification);
        this.experience = experience;
    }

    @Override
    void displayInfo() {
        super.displayInfo();
        System.out.println("Experience: " + experience + " years");
    }
}

public class InheritanceDemo {

    public static void main(String[] args) {

        ExperiencedApplicant applicant =
            new ExperiencedApplicant(
                "Vaibhav",
                21,
                "B.Tech",
                2
            );

        applicant.displayInfo();
    }
}