abstract class ResumeAnalysis {

    abstract void analyze();

    void displayMessage() {
        System.out.println("Smart Resume Analyzer");
    }
}

class SkillAnalysis extends ResumeAnalysis {

    @Override
    void analyze() {
        System.out.println("Analyzing candidate skills...");
    }
}

class ExperienceAnalysis extends ResumeAnalysis {

    @Override
    void analyze() {
        System.out.println("Analyzing candidate experience...");
    }
}

public class AbstractionDemo {

    public static void main(String[] args) {

        ResumeAnalysis skill = new SkillAnalysis();
        ResumeAnalysis experience = new ExperienceAnalysis();

        skill.displayMessage();

        skill.analyze();
        experience.analyze();
    }
}