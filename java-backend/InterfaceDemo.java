interface ResumeAnalyzer {

    void analyzeResume();

    void calculateScore();
}

class TechnicalResumeAnalyzer implements ResumeAnalyzer {

    @Override
    public void analyzeResume() {
        System.out.println("Analyzing technical resume...");
    }

    @Override
    public void calculateScore() {
        System.out.println("Calculating technical match score...");
    }
}

class GeneralResumeAnalyzer implements ResumeAnalyzer {

    @Override
    public void analyzeResume() {
        System.out.println("Analyzing general resume...");
    }

    @Override
    public void calculateScore() {
        System.out.println("Calculating general match score...");
    }
}

public class InterfaceDemo {

    public static void main(String[] args) {

        ResumeAnalyzer technical = new TechnicalResumeAnalyzer();
        ResumeAnalyzer general = new GeneralResumeAnalyzer();

        technical.analyzeResume();
        technical.calculateScore();

        System.out.println();

        general.analyzeResume();
        general.calculateScore();
    }
}