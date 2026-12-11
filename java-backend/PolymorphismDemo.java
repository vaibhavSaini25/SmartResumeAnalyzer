class ResumeEvaluator {

    void evaluate() {
        System.out.println("Evaluating resume...");
    }

    void evaluate(String candidateName) {
        System.out.println("Evaluating resume of: " + candidateName);
    }

    void evaluate(String candidateName, int experience) {
        System.out.println("Candidate: " + candidateName);
        System.out.println("Experience: " + experience + " years");
    }
}

class TechnicalEvaluator extends ResumeEvaluator {

    @Override
    void evaluate() {
        System.out.println("Evaluating technical skills...");
    }
}

public class PolymorphismDemo {

    public static void main(String[] args) {

        ResumeEvaluator evaluator = new ResumeEvaluator();

        // Method Overloading
        evaluator.evaluate();
        evaluator.evaluate("Vaibhav");
        evaluator.evaluate("Vaibhav", 2);

        // Method Overriding
        ResumeEvaluator technicalEvaluator =
            new TechnicalEvaluator();

        technicalEvaluator.evaluate();
    }
}