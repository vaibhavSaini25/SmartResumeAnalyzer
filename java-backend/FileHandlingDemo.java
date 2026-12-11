import java.io.File;
import java.io.FileWriter;
import java.io.FileReader;
import java.io.BufferedReader;
import java.io.IOException;

public class FileHandlingDemo {

    public static void main(String[] args) {

        File file = new File("resume.txt");

        // Create File
        try {
            if (file.createNewFile()) {
                System.out.println("File created successfully.");
            } else {
                System.out.println("File already exists.");
            }
        } catch (IOException e) {
            System.out.println("File creation error: " + e.getMessage());
        }

        // Write File
        try (FileWriter writer = new FileWriter(file)) {

            writer.write("SMART RESUME ANALYZER\n");
            writer.write("Candidate: Vaibhav\n");
            writer.write("Skills: Java, Python, SQL\n");

            System.out.println("Data written successfully.");

        } catch (IOException e) {
            System.out.println("Writing error: " + e.getMessage());
        }

        // Read File
        try (FileReader reader = new FileReader(file);
             BufferedReader bufferedReader = new BufferedReader(reader)) {

            String line;

            System.out.println("\nResume Details:");

            while ((line = bufferedReader.readLine()) != null) {
                System.out.println(line);
            }

        } catch (IOException e) {
            System.out.println("Reading error: " + e.getMessage());
        }

        // File Information
        System.out.println("\nFile Name: " + file.getName());
        System.out.println("File Exists: " + file.exists());
        System.out.println("File Size: " + file.length() + " bytes");
    }
}