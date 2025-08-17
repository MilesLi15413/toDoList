import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class DateSelector {
    private Map<String, Function> dayLists = new HashMap<>();
    private Scanner prompt = new Scanner(System.in);

    public void run() {
        while (true) {
            System.out.println("\nEnter the day you want to work on (or type 'quit' to exit):");
            String day = prompt.nextLine().trim().toLowerCase();

            if (day.equalsIgnoreCase("quit")) {
                System.out.println("Goodbye!");
                break;
            }

            // If this day doesn’t exist yet, create it
            if (!dayLists.containsKey(day)) {
                dayLists.put(day, new Function(day));
                System.out.println("Created a new list for " + day + ".");
            }

            // Retrieve the Function object for this day
            Function currentDay = dayLists.get(day);

            // Let the user manage this day’s tasks
            currentDay.Selection();
        }
    }


    public Map<String, Function> getDayLists(){
        return dayLists;
    }
}