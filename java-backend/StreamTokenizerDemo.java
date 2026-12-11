import java.io.FileReader;
import java.io.FileWriter;
import java.io.StreamTokenizer;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

public class StreamTokenizerDemo {

    public static void main(String[] args) {

        String fileName = "resume-tokenizer.txt";

        // Write resume data
        try (FileWriter writer = new FileWriter(
                fileName, StandardCharsets.UTF_8)) {

            writer.write("Vaibhav 101 Java 85.5 Python 90 SQL 80");

            System.out.println("File created successfully.");

        } catch (IOException e) {
            System.out.println("Writing Error: " + e.getMessage());
            return;
        }

        // Read using StreamTokenizer
        try (FileReader reader = new FileReader(
                fileName, StandardCharsets.UTF_8)) {

            StreamTokenizer tokenizer = new StreamTokenizer(reader);

            System.out.println("\nResume Tokens:");

            int tokenType;

            while ((tokenType = tokenizer.nextToken())
                    != StreamTokenizer.TT_EOF) {

                if (tokenType == StreamTokenizer.TT_WORD) {

                    System.out.println("Word: " + tokenizer.sval);

                } else if (tokenType == StreamTokenizer.TT_NUMBER) {

                    System.out.println("Number: " + tokenizer.nval);

                } else {
                    System.out.println("Other Token: "
                            + (char) tokenType);
                }
            }

        } catch (IOException e) {
            System.out.println("Reading Error: " + e.getMessage());
        }
    }
}