
import java.time.*;
import java.time.format.DateTimeFormatter;

class Days {
    public static String getRemainingDays() {
        LocalDate date = LocalDate.now();

        int totalDays = date.lengthOfYear();
        int completedDays = date.getDayOfYear();
        int remaining = totalDays - completedDays;

        DateTimeFormatter formatter =
            DateTimeFormatter.ofPattern("dd-MM-yyyy");

        String formattedDate = date.format(formatter);

        return "The current date is: " + formattedDate
            + "The remaining days: " + remaining;
    }

    public static void main(String[] args) {
        System.out.println(getRemainingDays());
    }
}
