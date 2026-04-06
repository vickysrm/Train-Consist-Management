import java.util.ArrayList;

public class TrainConsistManagement {

    public static void main(String[] args) {

        // Create ArrayList for passenger bogies
        ArrayList<String> passengerBogies = new ArrayList<>();

        // Adding bogies (CREATE)
        passengerBogies.add("Sleeper");
        passengerBogies.add("AC Chair");
        passengerBogies.add("First Class");

        // Display bogies after insertion (READ)
        System.out.println("Passenger Bogies after addition:");
        System.out.println(passengerBogies);

        // Removing a bogie (DELETE)
        passengerBogies.remove("AC Chair");

        System.out.println("\nPassenger Bogies after removing AC Chair:");
        System.out.println(passengerBogies);

        // Checking existence (SEARCH)
        if (passengerBogies.contains("Sleeper")) {
            System.out.println("\nSleeper bogie exists in the train.");
        } else {
            System.out.println("\nSleeper bogie does NOT exist in the train.");
        }

        // Final state
        System.out.println("\nFinal Passenger Bogies List:");
        System.out.println(passengerBogies);
    }
}