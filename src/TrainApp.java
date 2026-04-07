import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedList;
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
        Set<String> bogieIds = new HashSet<>();
        bogieIds.add("BG101");
        bogieIds.add("BG102");
        bogieIds.add("BG101"); // Duplicate entry
        System.out.println("Unique Bogie IDs (HashSet): " + bogieIds);

        // --- UC4: LinkedList Operations (Maintaining Ordered Train Consist) ---
        // Create a LinkedList<String> for the consist to maintain physical sequence
        LinkedList<String> consist = new LinkedList<>();

        // Add bogies forming the initial train sequence
        consist.add("Engine");
        consist.add("Sleeper");
        consist.add("AC");
        consist.add("Cargo");
        consist.add("Guard");
        System.out.println("Initial Train Consist (LinkedList): " + consist);

        // Insert a Pantry Car at position 2 (after Engine and Sleeper)
        consist.add(2, "Pantry Car");
        System.out.println("After inserting Pantry Car at pos 2: " + consist);

        // Remove the first and last bogie (e.g., detaching Engine and Guard Coach)
        consist.removeFirst();
        consist.removeLast();
        System.out.println("After removing first and last bogies: " + consist);

        // Display final ordered train consist
        System.out.println("Final Ordered Train Consist: " + consist);
    }
}
