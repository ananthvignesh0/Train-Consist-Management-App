import java.util.ArrayList;
import java.util.List;

public class TrainApp {
    public static void main(String[] args) {
        // Step 2: Application prints welcome message
        System.out.println("=== Train Consist Management App ===");

        // Step 3: Train consist is initialized
        // Using ArrayList to store bogies dynamically
        List<String> bogies = new ArrayList<>();

        // Step 4: Initial bogie count is displayed
        System.out.println("Initial Bogie Count: " + bogies.size());

        // Step 5: Program continues
        System.out.println("Train consist initialized.");
    }
}
