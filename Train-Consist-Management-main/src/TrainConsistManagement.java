import java.util.HashMap;
import java.util.Map;

public class TrainConsistManagement {

    private static void addBogieCapacity(Map<String, Integer> bogieCapacities, String bogieId, int capacity) {
        if (bogieId == null || bogieId.trim().isEmpty()) {
            System.out.println("Invalid bogie id. Skipping entry.");
            return;
        }

        if (capacity < 0) {
            System.out.println("Invalid capacity for " + bogieId + ": " + capacity + ". Capacity must be non-negative.");
            return;
        }

        if (bogieCapacities.containsKey(bogieId)) {
            System.out.println("Duplicate bogie detected: " + bogieId + ". Existing capacity kept as " + bogieCapacities.get(bogieId));
            return;
        }

        bogieCapacities.put(bogieId, capacity);
    }

    private static void printBogieCapacities(Map<String, Integer> bogieCapacities) {
        if (bogieCapacities.isEmpty()) {
            System.out.println("No bogies available in the train consist.");
            return;
        }

        System.out.println("Bogies and their capacities:");
        for (Map.Entry<String, Integer> entry : bogieCapacities.entrySet()) {
            System.out.println("- " + entry.getKey() + " => " + entry.getValue() + " seats/load units");
        }
    }

    public static void main(String[] args) {

        // Welcome message
        System.out.println("=== Train Consist Management App ===");

        // UC6: Initialize bogie to capacity mapping
        Map<String, Integer> bogieCapacities = new HashMap<>();

        addBogieCapacity(bogieCapacities, "BG-101", 72);
        addBogieCapacity(bogieCapacities, "BG-102", 48);
        addBogieCapacity(bogieCapacities, "BG-103", 60);
        addBogieCapacity(bogieCapacities, "BG-104", 0);

        // Demonstrate validation for duplicate and invalid values
        addBogieCapacity(bogieCapacities, "BG-102", 55);
        addBogieCapacity(bogieCapacities, "BG-105", -10);

        // Display bogie capacity summary
        System.out.println("Total bogies mapped: " + bogieCapacities.size());
        printBogieCapacities(bogieCapacities);

        // Demonstrate bogie lookup
        String searchBogieId = "BG-102";
        Integer capacity = bogieCapacities.get(searchBogieId);
        if (capacity != null) {
            System.out.println("Capacity for " + searchBogieId + ": " + capacity);
        } else {
            System.out.println("Bogie " + searchBogieId + " not found.");
        }

        // Demonstrate missing bogie lookup
        String missingBogieId = "BG-999";
        Integer missingCapacity = bogieCapacities.get(missingBogieId);
        if (missingCapacity != null) {
            System.out.println("Capacity for " + missingBogieId + ": " + missingCapacity);
        } else {
            System.out.println("Bogie " + missingBogieId + " not found.");
        }

        // Program continues...
        System.out.println("UC6: Map Bogie to Capacity initialized successfully.");
    }
}