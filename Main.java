// Main.java
//!!!The text in the basic code was written by me to prompt the AI!!!//
public class Main {
    public static void main(String[] args) {
        DidiRide myRide = new DidiRide("NJIT", "BAJIAHU", "Student", 25.5);

        myRide.startTrip();

        System.out.println("Driver: Master Wang (Plate: SUA D1234) is serving you.");
        System.out.println("Driving... Passing Tianyuan Road...");

        myRide.endAndPay();

        System.out.println("\n--- Trip Details (via Getters) ---");
        System.out.println("Rider: " + myRide.getRiderName());
        System.out.println("Route: " + myRide.getStartLocation() + " -> " + myRide.getEndLocation());
        System.out.println("Amount Paid: $" + myRide.getEstimatedCost());
    }
}
