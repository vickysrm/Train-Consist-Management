import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.regex.Pattern;
import java.util.regex.Matcher;

public class TrainConsistManagement {

    private static final class Bogie {
        private final String id;
        private final String type;
        private final int capacity;
        private final String shape;

        private Bogie(String id, String type, int capacity, String shape) {
            this.id = id;
            this.type = type;
            this.capacity = capacity;
            this.shape = shape;
        }

        private String getId() {
            return id;
        }

        private String getType() {
            return type;
        }

        private int getCapacity() {
            return capacity;
        }

        private String getShape() {
            return shape;
        }
    }

    private static final class CargoAssignment {
        private final Bogie bogie;
        private final String cargoType;
        private final boolean isCompliant;

        private CargoAssignment(Bogie bogie, String cargoType, boolean isCompliant) {
            this.bogie = bogie;
            this.cargoType = cargoType;
            this.isCompliant = isCompliant;
        }

        private Bogie getBogie() {
            return bogie;
        }

        private String getCargoType() {
            return cargoType;
        }

        private boolean isCompliant() {
            return isCompliant;
        }
    }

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

    private static void printBogieCapacitiesSortedByCapacity(Map<String, Integer> bogieCapacities) {
        if (bogieCapacities.isEmpty()) {
            System.out.println("No bogies available for sorting.");
            return;
        }

        List<Map.Entry<String, Integer>> sortedBogieList = new ArrayList<>(bogieCapacities.entrySet());
        sortedBogieList.sort(
                Comparator.comparingInt(Map.Entry<String, Integer>::getValue)
                        .reversed()
                        .thenComparing(Map.Entry::getKey)
        );

        System.out.println("Bogies sorted by capacity (high to low):");
        for (Map.Entry<String, Integer> entry : sortedBogieList) {
            System.out.println("- " + entry.getKey() + " => " + entry.getValue() + " seats/load units");
        }
    }

    private static void printPassengerBogiesUsingStreams(Map<String, Integer> bogieCapacities, int minimumCapacity) {
        if (bogieCapacities.isEmpty()) {
            System.out.println("No bogies available for passenger filtering.");
            return;
        }

        List<Map.Entry<String, Integer>> passengerBogies = bogieCapacities.entrySet().stream()
                .filter(entry -> entry.getValue() >= minimumCapacity)
                .sorted(
                        Comparator.comparingInt(Map.Entry<String, Integer>::getValue)
                                .reversed()
                                .thenComparing(Map.Entry::getKey)
                )
                .collect(Collectors.toList());

        if (passengerBogies.isEmpty()) {
            System.out.println("No passenger bogies found with capacity >= " + minimumCapacity + ".");
            return;
        }

        System.out.println("Passenger bogies with capacity >= " + minimumCapacity + " using Stream API:");
        for (Map.Entry<String, Integer> entry : passengerBogies) {
            System.out.println("- " + entry.getKey() + " => " + entry.getValue() + " seats");
        }
    }

    private static void printBogiesGroupedByType(List<Bogie> bogies) {
        if (bogies.isEmpty()) {
            System.out.println("No bogies available for grouping.");
            return;
        }

        Map<String, List<Bogie>> bogiesByType = bogies.stream()
                .collect(Collectors.groupingBy(Bogie::getType));

        System.out.println("Bogies grouped by type using Collectors.groupingBy:");
        bogiesByType.entrySet().stream()
                .sorted(Map.Entry.comparingByKey())
                .forEach(entry -> {
                    List<Bogie> sortedBogies = entry.getValue().stream()
                            .sorted(
                                    Comparator.comparingInt(Bogie::getCapacity)
                                            .reversed()
                                            .thenComparing(Bogie::getId)
                            )
                            .collect(Collectors.toList());

                    System.out.println("- " + entry.getKey() + " (" + sortedBogies.size() + " bogies)");
                    for (Bogie bogie : sortedBogies) {
                        System.out.println("  * " + bogie.getId() + " => " + bogie.getCapacity() + " seats/load units");
                    }
                });
    }

    private static void printTotalSeatingCapacityUsingReduce(List<Bogie> bogies) {
        if (bogies.isEmpty()) {
            System.out.println("No bogies available for seat aggregation.");
            return;
        }

        int totalSeats = bogies.stream()
                .map(Bogie::getCapacity)
                .reduce(0, Integer::sum);

        System.out.println("Total seating capacity in train using reduce(): " + totalSeats + " seats");
    }

    private static boolean isValidTrainId(String trainId) {
        if (trainId == null) {
            return false;
        }
        Pattern pattern = Pattern.compile("^TRN-\\d{4}$");
        Matcher matcher = pattern.matcher(trainId);
        return matcher.matches();
    }

    private static boolean isValidCargoCode(String cargoCode) {
        if (cargoCode == null) {
            return false;
        }
        Pattern pattern = Pattern.compile("^CRG-\\d{3}[A-Z]{2}$");
        Matcher matcher = pattern.matcher(cargoCode);
        return matcher.matches();
    }

    private static void validateInputUsingRegex() {
        System.out.println("UC11: Validate Train ID and Cargo Codes using Regex:");

        String[] trainIds = {"TRN-1234", "TRAIN-1234", "TRN-123", "TRN-12345", "trn-1234", "TRN-ABCD"};
        System.out.println("Train ID validation:");
        for (String trainId : trainIds) {
            boolean isValid = isValidTrainId(trainId);
            System.out.println("- " + trainId + " => " + (isValid ? "VALID" : "INVALID"));
        }

        String[] cargoCodes = {"CRG-001AB", "CRG-123XY", "CRG-999ZZ", "CARGO-001AB", "CRG-001ab", "CRG-12AB"};
        System.out.println("Cargo Code validation:");
        for (String cargoCode : cargoCodes) {
            boolean isValid = isValidCargoCode(cargoCode);
            System.out.println("- " + cargoCode + " => " + (isValid ? "VALID" : "INVALID"));
        }
    }

    private static boolean isCargoCompatible(String bogieShape, String cargoType) {
        switch (bogieShape) {
            case "Cylindrical":
                return cargoType.equals("Liquid");
            case "Boxed":
                return cargoType.equals("Coal") || cargoType.equals("Grain");
            case "Open":
                return true;
            default:
                return false;
        }
    }

    private static void validateCargoCompliance(List<CargoAssignment> assignments) {
        if (assignments.isEmpty()) {
            System.out.println("No cargo assignments to validate.");
            return;
        }

        System.out.println("UC12: Safety Compliance Check for Goods Bogies:");

        long compliantCount = assignments.stream()
                .filter(CargoAssignment::isCompliant)
                .peek(assignment -> System.out.println("- " + assignment.getBogie().getId() + " (" +
                        assignment.getBogie().getShape() + ") carrying " + assignment.getCargoType() +
                        " => SAFE"))
                .count();

        assignments.stream()
                .filter(assignment -> !assignment.isCompliant())
                .forEach(assignment -> System.out.println("- " + assignment.getBogie().getId() + " (" +
                        assignment.getBogie().getShape() + ") carrying " + assignment.getCargoType() +
                        " => UNSAFE"));

        System.out.println("Compliance Summary: " + compliantCount + " of " + assignments.size() + " assignments are safe.");
    }

    public static void main(String[] args) {

        // Welcome message
        System.out.println("=== Train Consist Management App ===");

        // UC6/UC7: Initialize bogie to capacity mapping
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

        // UC7: Sort bogies by capacity using a Comparator
        printBogieCapacitiesSortedByCapacity(bogieCapacities);

        // UC8: Filter passenger bogies using Streams
        printPassengerBogiesUsingStreams(bogieCapacities, 50);

        // UC9: Group bogies by type using Stream collectors
        List<Bogie> bogies = new ArrayList<>();
        bogies.add(new Bogie("BG-201", "Sleeper", 72, "Open"));
        bogies.add(new Bogie("BG-202", "AC Chair", 56, "Boxed"));
        bogies.add(new Bogie("BG-203", "Sleeper", 64, "Open"));
        bogies.add(new Bogie("BG-204", "First Class", 48, "Boxed"));
        bogies.add(new Bogie("BG-205", "Goods", 100, "Cylindrical"));
        bogies.add(new Bogie("BG-206", "AC Chair", 60, "Boxed"));
        printBogiesGroupedByType(bogies);

        // UC10: Aggregate total seating capacity using reduce
        printTotalSeatingCapacityUsingReduce(bogies);

        // UC11: Validate Train ID and Cargo Codes using Regex
        validateInputUsingRegex();

        // UC12: Safety compliance check for goods bogies
        List<CargoAssignment> cargoAssignments = new ArrayList<>();
        cargoAssignments.add(new CargoAssignment(new Bogie("GDS-001", "Goods", 50, "Cylindrical"), "Liquid", true));
        cargoAssignments.add(new CargoAssignment(new Bogie("GDS-002", "Goods", 80, "Cylindrical"), "Coal", false));
        cargoAssignments.add(new CargoAssignment(new Bogie("GDS-003", "Goods", 60, "Boxed"), "Grain", true));
        cargoAssignments.add(new CargoAssignment(new Bogie("GDS-004", "Goods", 70, "Boxed"), "Liquid", false));
        cargoAssignments.add(new CargoAssignment(new Bogie("GDS-005", "Goods", 90, "Open"), "Coal", true));
        validateCargoCompliance(cargoAssignments);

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
        System.out.println("UC12: Safety Compliance Check initialized successfully.");
    }
}