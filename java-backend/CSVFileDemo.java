import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class CSVFileDemo {

    public static void main(String[] args) {

        String fileName = "candidates.csv";

        // Write CSV File
        try (FileWriter writer = new FileWriter(fileName)) {

            writer.append("ID,Name,Email,Skills,MatchPercentage\n");
            writer.append("101,Vaibhav,vaibhav@gmail.com,Java,85.5\n");
            writer.append("102,Aman,aman@gmail.com,Python,90.0\n");
            writer.append("103,Rahul,rahul@gmail.com,SQL,75.5\n");

            System.out.println("CSV file created successfully.");

        } catch (IOException e) {
            System.out.println("Writing Error: " + e.getMessage());
            return;
        }

        // Read CSV File
        try (BufferedReader reader =
                     new BufferedReader(new FileReader(fileName))) {

            String line;

            System.out.println("\nCandidate Records:");

            while ((line = reader.readLine()) != null) {

                String[] data = line.split(",");

                for (String value : data) {
                    System.out.print(value + "\t");
                }

                System.out.println();
            }

        } catch (IOException e) {
            System.out.println("Reading Error: " + e.getMessage());
        }
    }
}