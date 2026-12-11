import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class ByteStreamDemo {

    public static void main(String[] args) {

        String fileName = "resume-data.txt";

        // Write using Byte Stream
        try (FileOutputStream output =
                     new FileOutputStream(fileName)) {

            String data = "Smart Resume Analyzer\nJava, Python, SQL";

            byte[] bytes = data.getBytes();

            output.write(bytes);

            System.out.println("Data written successfully.");

        } catch (IOException e) {
            System.out.println("Writing Error: " + e.getMessage());
        }

        // Read using Byte Stream
        try (FileInputStream input =
                     new FileInputStream(fileName)) {

            int data;

            System.out.println("\nReading File:");

            while ((data = input.read()) != -1) {
                System.out.print((char) data);
            }

        } catch (IOException e) {
            System.out.println("Reading Error: " + e.getMessage());
        }
    }
}