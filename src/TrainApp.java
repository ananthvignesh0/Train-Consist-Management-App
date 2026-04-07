import java.util.ArrayList;
import java.util.List;

public class TrainApp {
    public static void main(String[] args) {
        // Step 1: Application prints welcome message
        System.out.println("=== Train Consist Management App ===");

        // Step 2: Initialize an empty List using ArrayList for passenger bogies
        List<String> bogies = new ArrayList<>();

        // Step 3: Add bogies: Sleeper, AC Chair, First Class
        bogies.add("Sleeper");
        bogies.add("AC Chair");
        bogies.add("First Class");
        System.out.println("Passenger bogies added: " + bogies);

        // Step 4: Display initial state
        System.out.println("Bogie count after addition: " + bogies.size());

        // Step 5: Remove one bogie (e.g., AC Chair)
        String bogieToRemove = "AC Chair";
        bogies.remove(bogieToRemove);
        System.out.println("Removed bogie: " + bogieToRemove);

        // Step 6: Use contains() to check if Sleeper exists
        boolean sleeperExists = bogies.contains("Sleeper");
        System.out.println("Does Sleeper exist? " + sleeperExists);

        // Step 7: Print final list state
        System.out.println("Final Bogie List: " + bogies);
        System.out.println("Final Bogie Count: " + bogies.size());
    }
}
