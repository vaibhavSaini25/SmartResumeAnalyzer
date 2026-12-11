import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.StreamTokenizer;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class StreamTokenizerDemo {

    public static void main(String[] args) {

        Path filePath = Paths.get("resume-tokenizer.txt");

        // Write resume data
        try (BufferedWriter writer = Files.newBufferedWriter(
                filePath, StandardCharsets.UTF_8)) {

            writer.write(
                    "Vaibhav 101 Java 85.5 Python 90 SQL 80"
            );

            System.out.println("File created successfully.");

        } catch (IOException e) {
            System.out.println("Writing Error: " + e.getMessage());
            return;
        }

        // Read using StreamTokenizer
        try (BufferedReader reader = Files.newBufferedReader(
                filePath, StandardCharsets.UTF_8)) {

            StreamTokenizer tokenizer = new StreamTokenizer(reader);

            System.out.println("\nResume Tokens:");

            while (tokenizer.nextToken() != StreamTokenizer.TT_EOF) {

                if (tokenizer.ttype == StreamTokenizer.TT_WORD) {

                    System.out.println("Word: " + tokenizer.sval);

                } else if (tokenizer.ttype == StreamTokenizer.TT_NUMBER) {

                    System.out.println("Number: " + tokenizer.nval);
                }
            }

        } catch (IOException e) {
            System.out.println("Reading Error: " + e.getMessage());
        }
    }
}