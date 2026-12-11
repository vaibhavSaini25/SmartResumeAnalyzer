import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class CharacterStreamDemo {

    public static void main(String[] args) {

        String fileName = "candidate-resume.txt";

        // Write using Character Stream
        try (FileWriter writer = new FileWriter(fileName)) {

            writer.write("SMART RESUME ANALYZER\n");
            writer.write("Candidate: Vaibhav\n");
            writer.write("Skills: Java, Python, SQL\n");

            System.out.println("File written successfully.");

        } catch (IOException e) {
            System.out.println("Writing Error: " + e.getMessage());
        }

        // Read using Character Stream
        try (FileReader reader = new FileReader(fileName)) {

            int character;

            System.out.println("\nResume Details:");

            while ((character = reader.read()) != -1) {
                System.out.print((char) character);
            }

        } catch (IOException e) {
            System.out.println("Reading Error: " + e.getMessage());
        }
    }
}