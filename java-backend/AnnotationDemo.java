import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.reflect.Method;

@Retention(RetentionPolicy.RUNTIME)
@interface ResumeInfo {

    String author();

    String version();
}

@ResumeInfo(author = "SmartResumeAnalyzer", version = "1.0")
class ResumeModule {

    @Deprecated
    public void oldAnalysis() {
        System.out.println("Old resume analysis method.");
    }

    public void analyzeResume() {
        System.out.println("Analyzing candidate resume...");
    }
}

public class AnnotationDemo {

    public static void main(String[] args) {

        ResumeModule module = new ResumeModule();

        module.analyzeResume();

        ResumeInfo info =
            ResumeModule.class.getAnnotation(ResumeInfo.class);

        System.out.println("\nAnnotation Details:");

        System.out.println("Author: " + info.author());
        System.out.println("Version: " + info.version());

        System.out.println("\nAvailable Methods:");

        for (Method method : ResumeModule.class.getDeclaredMethods()) {
            System.out.println(method.getName());
        }
    }
}