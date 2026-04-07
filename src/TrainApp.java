import java.util.ArrayList;
import java.util.Arrays;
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
        // Create a list of goods bogies
        List<GoodsBogie> goodsBogies = new ArrayList<>();
        goodsBogies.add(new GoodsBogie("Cylindrical", "Petroleum"));
        goodsBogies.add(new GoodsBogie("Open", "Coal"));
        goodsBogies.add(new GoodsBogie("Box", "Grain"));

        // Use allMatch() to validate all bogies against safety rules
        // Constraint: If Cylindrical bogie exists, its cargo must be petroleum
        boolean isSafe = goodsBogies.stream()
                .allMatch(b -> !b.type.equals("Cylindrical") || b.cargo.equals("Petroleum"));

        // Display results
        System.out.println("Goods Bogie Safety Compliance Check:");
        goodsBogies.forEach(System.out::println);
        System.out.println("Is the Train Safety Compliant? " + isSafe);

        // Intentionally add an unsafe bogie to test
        goodsBogies.add(new GoodsBogie("Cylindrical", "Coal"));
        boolean isNowSafe = goodsBogies.stream()
                .allMatch(b -> !b.type.equals("Cylindrical") || b.cargo.equals("Petroleum"));
        // After adding an unsafe bogie (Cylindrical with Coal):
        System.out.println("Is the Train Safety Compliant? " + isNowSafe);

        // --- UC13: Performance Comparison (Loops vs Streams) ---
        // Create a larger collection of bogies for testing
        List<Bogie> largeBogieList = new ArrayList<>(bogieList);
        for (int i = 0; i < 1000; i++) {
            largeBogieList.add(new Bogie("Sleeper", 72));
            largeBogieList.add(new Bogie("AC Chair", 56));
        }

        // --- 1. Loop-Based Filtering ---
        long startLoop = System.nanoTime();
        List<Bogie> loopFiltered = new ArrayList<>();
        for (Bogie b : largeBogieList) {
            if (b.getCapacity() > 60) {
                loopFiltered.add(b);
            }
        }
        long endLoop = System.nanoTime();
        long loopDuration = endLoop - startLoop;

        // --- 2. Stream-Based Filtering ---
        long startStream = System.nanoTime();
        List<Bogie> streamFiltered = largeBogieList.stream()
                .filter(b -> b.getCapacity() > 60)
                .collect(Collectors.toList());
        long endStream = System.nanoTime();
        long streamDuration = endStream - startStream;

        // Display the performance comparison results
        System.out.println("Performance Comparison (1000+ bogies):");
        System.out.println("Loop-Based Filtering Time:  " + loopDuration + " ns");
        System.out.println("Stream-Based Filtering Time: " + streamDuration + " ns");
        System.out.println("Results consistency check: " + (loopFiltered.size() == streamFiltered.size()));

        // --- UC15: Safe Cargo Assignment Using try-catch-finally ---
        GoodsBogie testBogie = new GoodsBogie("Rectangular", "Grain");
        
        System.out.println("\nAttempting to assign unsafe cargo (Petroleum to Rectangular bogie)...");
        try {
            // Assigning unsafe cargo to trigger exception
            assignCargo(testBogie, "Petroleum");
        } catch (CargoSafetyException e) {
            System.out.println("Caught Exception: " + e.getMessage());
        } finally {
            System.out.println("Cargo assignment validation completed.");
        }

        System.out.println("Attempting to assign safe cargo (Grain to Rectangular bogie)...");
        try {
            assignCargo(testBogie, "Grain");
            System.out.println("Successfully assigned " + testBogie.cargo + " to " + testBogie.type + " bogie.");
        } catch (CargoSafetyException e) {
            System.out.println("Caught Exception: " + e.getMessage());
        } finally {
            System.out.println("Cargo assignment validation completed.");
        }

        // --- UC16: Sort Passenger Bogies by Capacity (Bubble Sort) ---
        // Create an array of passenger bogie capacities for manual sorting
        int[] capacities = {72, 56, 24, 70, 60};
        System.out.println("\n--- UC16: Manual Sorting (Bubble Sort) ---");
        System.out.print("Original Capacities: ");
        for (int c : capacities) System.out.print(c + " ");
        System.out.println();

        // Implement Bubble Sort algorithm
        int n = capacities.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                // If adjacent elements are out of order, swap them
                if (capacities[j] > capacities[j + 1]) {
                    // Swapping logic using a temporary variable
                    int temp = capacities[j];
                    capacities[j] = capacities[j + 1];
                    capacities[j + 1] = temp;
                }
            }
        }

        // Display the sorted result
        System.out.print("Sorted Capacities (Bubble Sort): ");
        for (int c : capacities) System.out.print(c + " ");
        System.out.println("\nBubble Sort completed successfully.");

        // --- UC17: Sort Bogie Names Using Arrays.sort() ---
        // Create an array of bogie type names for alphabetical sorting
        String[] bogieNames = {"Sleeper", "AC Chair", "First Class", "General", "Luxury"};
        System.out.println("\n--- UC17: Built-in Sorting (Arrays.sort) ---");
        System.out.println("Original Bogie Names: " + Arrays.toString(bogieNames));

        // Use Arrays.sort() to sort the array alphabetically (natural ordering)
        Arrays.sort(bogieNames);

        // Display the sorted result using Arrays.toString()
        System.out.println("Sorted Bogie Names (Alphabetical): " + Arrays.toString(bogieNames));
        System.out.println("Arrays.sort completed successfully.");

        // --- UC18: Linear Search for Bogie ID (Array-Based Searching) ---
        // Create an array of bogie IDs for manual searching
        String[] bIds = {"BG101", "BG205", "BG309", "BG412", "BG550"};
        String searchKey = "BG309";
        boolean found = false;

        System.out.println("\n--- UC18: Linear Search ---");
        System.out.println("Searching for Bogie ID: " + searchKey);

        // Implement Linear Search algorithm
        for (int i = 0; i < bIds.length; i++) {
            // Sequential traversal: compare each element with the search key
            if (bIds[i].equals(searchKey)) {
                found = true;
                System.out.println("Bogie ID " + searchKey + " found at index: " + i);
                break; // Early termination once match is found
            }
        }

        if (!found) {
            System.out.println("Bogie ID " + searchKey + " not found in the consist.");
        }

        // Test case for a bogie ID that doesn't exist
        String missingKey = "BG999";
        boolean missingFound = false;
        System.out.println("Searching for missing Bogie ID: " + missingKey);
        for (String id : bIds) {
            if (id.equals(missingKey)) {
                missingFound = true;
                break;
            }
        }
        System.out.println("Bogie ID " + missingKey + " exists? " + missingFound);
        System.out.println("Linear Search completed successfully.");

        // --- UC19: Binary Search for Bogie ID (Optimized Searching) ---
        // Ensure the array is sorted before applying Binary Search
        Arrays.sort(bIds); // Precondition for binary search
        String bSearchKey = "BG309";
        int low = 0, high = bIds.length - 1;
        int resultIndex = -1;

        System.out.println("\n--- UC19: Binary Search ---");
        System.out.println("Sorted IDs for searching: " + Arrays.toString(bIds));
        System.out.println("Searching for Bogie ID: " + bSearchKey);

        // Implement Binary Search algorithm (Divide-and-Conquer)
        while (low <= high) {
            int mid = low + (high - low) / 2; // Midpoint calculation
            
            // Lexicographical comparison using compareTo()
            int comparison = bSearchKey.compareTo(bIds[mid]);
            
            if (comparison == 0) {
                resultIndex = mid; // Match found
                break;
            } else if (comparison > 0) {
                low = mid + 1; // Narrow search to the right half
            } else {
                high = mid - 1; // Narrow search to the left half
            }
        }

        if (resultIndex != -1) {
            System.out.println("Bogie ID " + bSearchKey + " found at index: " + resultIndex);
        } else {
            System.out.println("Bogie ID " + bSearchKey + " not found in the consist.");
        }

        // Test case for a bogie ID that doesn't exist
        String bMissingKey = "BG999";
        int bLow = 0, bHigh = bIds.length - 1;
        boolean bFound = false;
        while (bLow <= bHigh) {
            int mid = bLow + (bHigh - bLow) / 2;
            int res = bMissingKey.compareTo(bIds[mid]);
            if (res == 0) { bFound = true; break; }
            else if (res > 0) bLow = mid + 1;
            else bHigh = mid - 1;
        }
        System.out.println("Bogie ID " + bMissingKey + " found using Binary Search? " + bFound);
        System.out.println("Binary Search completed successfully.");

        // --- UC20: Exception Handling During Search Operations ---
        // Scenario 1: Searching an empty array (Expect Exception)
        String[] emptyBogies = {};
        System.out.println("\n--- UC20: Defensive Search Validation ---");
        System.out.println("Searching an empty bogie list...");
        try {
            // This should trigger IllegalStateException because the list is empty
            performBinarySearch(emptyBogies, "BG101");
        } catch (IllegalStateException e) {
            System.out.println("Caught Expected Exception: " + e.getMessage());
        }

        // Scenario 2: Searching a valid array (Expect Success)
        String[] validBogies = {"BG101", "BG205", "BG309"};
        System.out.println("Searching a valid bogie list for BG205...");
        try {
            boolean result = performBinarySearch(validBogies, "BG205");
            System.out.println("Search Result: Bogie Found? " + result);
        } catch (IllegalStateException e) {
            System.out.println("Unexpected Error: " + e.getMessage());
        }
        System.out.println("Defensive Searching completed successfully.");
    }

    /**
     * Helper method for UC20: Performs binary search with state validation.
     * @throws IllegalStateException if the bogie array is empty.
     */
    public static boolean performBinarySearch(String[] ids, String searchKey) {
        // Defensive Check: Validate if the consist is empty before searching
        if (ids == null || ids.length == 0) {
            throw new IllegalStateException("Search failed: No bogies available in the train consist!");
        }

        // Binary Search Logic
        int low = 0, high = ids.length - 1;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            int res = searchKey.compareTo(ids[mid]);
            if (res == 0) return true;
            if (res > 0) low = mid + 1;
            else high = mid - 1;
        }
        return false;
    }

    // Static helper method for UC15
    public static void assignCargo(GoodsBogie bogie, String newCargo) {
        if (bogie.type.equals("Rectangular") && newCargo.equals("Petroleum")) {
            throw new CargoSafetyException("Safety Violation: Petroleum cannot be assigned to a Rectangular bogie!");
        }
        bogie.cargo = newCargo;
    }
}

// Custom Runtime Exception for UC15
class CargoSafetyException extends RuntimeException {
    public CargoSafetyException(String message) {
        super(message);
    }
}
