import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class TrainApp {
    public static void main(String[] args) {
        // Step 1: Application prints welcome message
        System.out.println("=== Train Consist Management App ===");

        // --- UC2: ArrayList Operations ---
        List<String> bogies = new ArrayList<>();
        bogies.add("Sleeper");
        bogies.add("AC Chair");
        bogies.add("First Class");
        System.out.println("Passenger bogies added: " + bogies);

        String bogieToRemove = "AC Chair";
        bogies.remove(bogieToRemove);
        System.out.println("Removed bogie: " + bogieToRemove);

        boolean sleeperExists = bogies.contains("Sleeper");
        System.out.println("Does Sleeper exist? " + sleeperExists);
        System.out.println("Final Bogie List: " + bogies);

        // --- UC3: HashSet Operations (Tracking Unique Bogie IDs) ---
        // Create a HashSet<String> for bogie IDs
        Set<String> bogieIds = new HashSet<>();

        // Add bogie IDs, including duplicate values intentionally
        bogieIds.add("BG101");
        bogieIds.add("BG102");
        bogieIds.add("BG101"); // Duplicate entry

        // Print the final set to observe automatic deduplication
        System.out.println("Bogie IDs (HashSet): " + bogieIds);
        System.out.println("Total Unique Bogie IDs: " + bogieIds.size());
    }
}
