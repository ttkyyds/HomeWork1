//!!!The text in the basic code was written by me to prompt the AI!!!//
public class DidiRide {
    private String startLocation;
    private String endLocation;
    private String riderName;
    private double estimatedCost;

    public DidiRide(String start, String end, String name, double cost) {
        this.startLocation = start;
        this.endLocation = end;
        this.riderName = name;
        this.estimatedCost = cost;
    }

    public String getStartLocation() {
        return startLocation;
    }

    public String getEndLocation() {
        return endLocation;
    }

    public String getRiderName() {
        return riderName;
    }

    public double getEstimatedCost() {
        return estimatedCost;
    }

    public void startTrip() {
        System.out.println("Didi Trip started.");
        System.out.println("Hello, " + riderName + ".");
        System.out.println("From [" + startLocation + "] to [" + endLocation + "]");
    }

    public void endAndPay() {
        System.out.println("Destination arrived.");
        System.out.println("Please pay the fare: $" + estimatedCost);
        System.out.println("Thank you for using Didi");
    }
}