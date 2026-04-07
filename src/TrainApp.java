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

// Custom Exception for UC14
class InvalidCapacityException extends Exception {
    public InvalidCapacityException(String message) {
        super(message);
    }
}

// Custom Bogie class
class Bogie {
    private String name;
    private int capacity;

    public Bogie(String name, int capacity) throws InvalidCapacityException {
        if (capacity <= 0) {
            throw new InvalidCapacityException("Capacity must be greater than zero");
        }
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

// Custom GoodsBogie class for UC12
class GoodsBogie {
    String type;
    String cargo;

    public GoodsBogie(String type, String cargo) {
        this.type = type;
        this.cargo = cargo;
    }

    @Override
    public String toString() {
        return "GoodsBogie{type='" + type + "', cargo='" + cargo + "'}";
    }
}

public class TrainApp {
    public static void main(String[] args) {
        try {
            runApp();
        } catch (InvalidCapacityException e) {
            System.out.println("Critical Error during App Initialization: " + e.getMessage());
        }
    }

    public static void runApp() throws InvalidCapacityException {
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
        bogieList.add(new Bogie("Sleeper", 72)); 

        Map<String, List<Bogie>> groupedBogies = bogieList.stream()
                .collect(Collectors.groupingBy(Bogie::getName));

        System.out.println("Grouped Bogies (by Type):");
        groupedBogies.forEach((type, list) -> {
            System.out.println("Type: " + type + " -> " + list);
        });

        // --- UC10: Count Total Seats in Train (reduce) ---
        int totalSeats = bogieList.stream()
                .map(Bogie::getCapacity)
                .reduce(0, Integer::sum);
        System.out.println("Total Seating Capacity: " + totalSeats);

        // --- UC11: Validate Train ID & Cargo Codes (Regex) ---
        String trainIdRegex = "TRN-\\d{4}";
        String cargoCodeRegex = "PET-[A-Z]{2}";
        java.util.regex.Pattern trainIdPattern = java.util.regex.Pattern.compile(trainIdRegex);
        java.util.regex.Pattern cargoCodePattern = java.util.regex.Pattern.compile(cargoCodeRegex);

        String testId = "TRN-1234", testCode = "PET-AB";
        System.out.println("Train ID TRN-1234 Valid: " + trainIdPattern.matcher(testId).matches());
        System.out.println("Cargo Code PET-AB Valid: " + cargoCodePattern.matcher(testCode).matches());

        // --- UC12: Safety Compliance Check for Goods Bogies (allMatch) ---
        List<GoodsBogie> goodsBogies = new ArrayList<>();
        goodsBogies.add(new GoodsBogie("Cylindrical", "Petroleum"));
        goodsBogies.add(new GoodsBogie("Open", "Coal"));
        goodsBogies.add(new GoodsBogie("Box", "Grain"));

        boolean isSafe = goodsBogies.stream()
                .allMatch(b -> !b.type.equals("Cylindrical") || b.cargo.equals("Petroleum"));

        System.out.println("Goods Bogie Safety Compliance Check:");
        goodsBogies.forEach(System.out::println);
        System.out.println("Is the Train Safety Compliant? " + isSafe);

        goodsBogies.add(new GoodsBogie("Cylindrical", "Coal"));
        boolean isNowSafe = goodsBogies.stream()
                .allMatch(b -> !b.type.equals("Cylindrical") || b.cargo.equals("Petroleum"));
        System.out.println("Is the Train Safety Compliant? " + isNowSafe);

        // --- UC13: Performance Comparison (Loops vs Streams) ---
        List<Bogie> largeBogieList = new ArrayList<>(bogieList);
        for (int i = 0; i < 1000; i++) {
            largeBogieList.add(new Bogie("Sleeper", 72));
            largeBogieList.add(new Bogie("AC Chair", 56));
        }

        long startLoop = System.nanoTime();
        List<Bogie> loopFiltered = new ArrayList<>();
        for (Bogie b : largeBogieList) {
            if (b.getCapacity() > 60) {
                loopFiltered.add(b);
            }
        }
        long endLoop = System.nanoTime();
        long loopDuration = endLoop - startLoop;

        long startStream = System.nanoTime();
        List<Bogie> streamFiltered = largeBogieList.stream()
                .filter(b -> b.getCapacity() > 60)
                .collect(Collectors.toList());
        long endStream = System.nanoTime();
        long streamDuration = endStream - startStream;

        System.out.println("Performance Comparison (1000+ bogies):");
        System.out.println("Loop-Based Filtering Time:  " + loopDuration + " ns");
        System.out.println("Stream-Based Filtering Time: " + streamDuration + " ns");

        // --- UC14: Handle Invalid Bogie Capacity (Custom Exception) ---
        System.out.println("Testing InvalidCapacityException (Capacity = -10):");
        try {
            Bogie invalidBogie = new Bogie("Invalid", -10);
        } catch (InvalidCapacityException e) {
            System.out.println("Caught Expected Exception: " + e.getMessage());
        }
    }
}
