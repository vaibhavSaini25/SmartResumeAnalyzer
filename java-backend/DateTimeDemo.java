import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.Period;

public class DateTimeDemo {

    public static void main(String[] args) {

        // Current Date
        LocalDate currentDate = LocalDate.now();

        System.out.println("Current Date: " + currentDate);

        // Current Time
        LocalTime currentTime = LocalTime.now();

        System.out.println("Current Time: " + currentTime);

        // Current Date and Time
        LocalDateTime dateTime = LocalDateTime.now();

        System.out.println("Date and Time: " + dateTime);

        // Formatting Date
        DateTimeFormatter formatter =
            DateTimeFormatter.ofPattern("dd-MM-yyyy");

        System.out.println(
            "Formatted Date: " + currentDate.format(formatter)
        );

        // Adding Days
        System.out.println(
            "After 7 Days: " + currentDate.plusDays(7)
        );

        // Adding Months
        System.out.println(
            "After 1 Month: " + currentDate.plusMonths(1)
        );

        // Comparing Dates
        LocalDate applicationDate = LocalDate.of(2026, 12, 1);

        System.out.println(
            "Application Date: " + applicationDate
        );

        // Calculating Difference
        Period difference =
            Period.between(applicationDate, currentDate);

        System.out.println(
            "Days Between Dates: " + difference.getDays()
        );
    }
}