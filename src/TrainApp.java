import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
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
        LinkedList<String> consist = new LinkedList<>();
        consist.add("Engine");
        consist.add("Sleeper");
        consist.add("AC");
        consist.add("Cargo");
        consist.add("Guard");
        System.out.println("Initial Train Consist (LinkedList): " + consist);

        consist.add(2, "Pantry Car");
        System.out.println("After inserting Pantry Car at pos 2: " + consist);

        consist.removeFirst();
        consist.removeLast();
        System.out.println("After removing first and last bogies: " + consist);
        System.out.println("Final Ordered Train Consist: " + consist);

        // --- UC5: LinkedHashSet Operations (Preserving Insertion Order & Uniqueness) ---
        Set<String> formation = new LinkedHashSet<>();
        formation.add("Engine");
        formation.add("Sleeper");
        formation.add("Cargo");
        formation.add("Guard");
        boolean isAdded = formation.add("Sleeper");
        System.out.println("Was duplicate Sleeper added again? " + isAdded);
        System.out.println("Final Train Formation (LinkedHashSet): " + formation);

        // --- UC6: HashMap Operations (Mapping Bogie to Capacity) ---
        // Create a HashMap<String, Integer> to store bogie names as keys and capacities as values
        Map<String, Integer> bogieCapacities = new HashMap<>();

        // Use the put() method to map each bogie to its capacity
        bogieCapacities.put("Sleeper", 72);
        bogieCapacities.put("AC Chair", 56);
        bogieCapacities.put("First Class", 24);

        // Iterate over the map using entrySet() to display capacities
        System.out.println("Bogie Capacity Details (HashMap):");
        for (Map.Entry<String, Integer> entry : bogieCapacities.entrySet()) {
            System.out.println("Bogie Type: " + entry.getKey() + ", Seating Capacity: " + entry.getValue());
        }
    }
}
