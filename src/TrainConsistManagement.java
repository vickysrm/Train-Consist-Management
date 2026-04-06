import java.util.LinkedHashSet;

public class TrainConsistUC5 {

    public static void main(String[] args) {

        // Create LinkedHashSet to maintain order + uniqueness
        LinkedHashSet<String> trainFormation = new LinkedHashSet<>();

        // Adding bogies (insertion order will be preserved)
        trainFormation.add("Engine");
        trainFormation.add("Sleeper");
        trainFormation.add("Cargo");
        trainFormation.add("Guard");

        // Adding duplicate bogie (will be ignored automatically)
        trainFormation.add("Sleeper");

        // Display final train formation
        System.out.println("Final Train Formation (Insertion Order Preserved):");
        System.out.println(trainFormation);
    }
}