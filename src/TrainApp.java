import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

// Custom Bogie class
class Bogie {
    private String name;
    private int capacity;

    public Bogie(String name, int capacity) {
        this.name = name;
        this.capacity = capacity;
    }

    public String getName() { return name; }
    public int getCapacity() { return capacity; }

    @Override
    public String toString() {
        return "Bogie{name='" + name + "', capacity=" + capacity + "}";
    }
}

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
        Map<String, Integer> bogieCapacities = new HashMap<>();
        bogieCapacities.put("Sleeper", 72);
        bogieCapacities.put("AC Chair", 56);
        bogieCapacities.put("First Class", 24);
        System.out.println("Bogie Capacity Details (HashMap): " + bogieCapacities);

        // --- UC7: Sorting Bogies by Capacity (Comparator) ---
        List<Bogie> bogieList = new ArrayList<>();
        bogieList.add(new Bogie("Sleeper", 72));
        bogieList.add(new Bogie("AC Chair", 56));
        bogieList.add(new Bogie("First Class", 24));

        bogieList.sort(Comparator.comparingInt(Bogie::getCapacity));
        System.out.println("Sorted Bogies by Capacity: " + bogieList);

        // --- UC8: Filter Passenger Bogies Using Streams ---
        List<Bogie> highCapacityBogies = bogieList.stream()
                .filter(b -> b.getCapacity() > 60)
                .collect(Collectors.toList());

        System.out.println("Filtered High-Capacity Bogies (Capacity > 60):");
        highCapacityBogies.forEach(System.out::println);

        // --- UC9: Group Bogies by Type (Collectors.groupingBy) ---
        // Adding another bogie of the same type to demonstrate grouping
        bogieList.add(new Bogie("Sleeper", 72)); 

        // Use Collectors.groupingBy() to group bogies into a Map by their name
        Map<String, List<Bogie>> groupedBogies = bogieList.stream()
                .collect(Collectors.groupingBy(Bogie::getName));

        // Display the grouped bogie structure
        System.out.println("Grouped Bogies (by Type):");
        groupedBogies.forEach((type, list) -> {
            System.out.println("Type: " + type + " -> " + list);
        });

        // --- UC10: Count Total Seats in Train (reduce) ---
        // Use map() to extract capacities and reduce() to sum them
        int totalSeats = bogieList.stream()
                .map(Bogie::getCapacity)
                .reduce(0, Integer::sum);

        // Display the total seating capacity
        System.out.println("Total Seating Capacity of the Train: " + totalSeats);

        // --- UC11: Validate Train ID & Cargo Codes (Regex) ---
        // Regex patterns for Train ID and Cargo Code
        String trainIdRegex = "TRN-\\d{4}";
        String cargoCodeRegex = "PET-[A-Z]{2}";

        java.util.regex.Pattern trainIdPattern = java.util.regex.Pattern.compile(trainIdRegex);
        java.util.regex.Pattern cargoCodePattern = java.util.regex.Pattern.compile(cargoCodeRegex);

        // Test Inputs
        String[] testTrainIds = {"TRN-1234", "TRN-123", "TRAIN-1234", "TRN-12345"};
        String[] testCargoCodes = {"PET-AB", "PET-abc", "PET12", "PET-A1"};

        System.out.println("Train ID Validation (Regex TRN-\\d{4}):");
        for (String id : testTrainIds) {
            java.util.regex.Matcher matcher = trainIdPattern.matcher(id);
            System.out.println("Train ID: " + id + " -> Valid: " + matcher.matches());
        }

        System.out.println("Cargo Code Validation (Regex PET-[A-Z]{2}):");
        for (String code : testCargoCodes) {
            java.util.regex.Matcher matcher = cargoCodePattern.matcher(code);
            System.out.println("Cargo Code: " + code + " -> Valid: " + matcher.matches());
        }
    }
}
