public class WalkingTour extends Activity{

    private double distance;

    public WalkingTour(String name, String description, double cost, int capacity, Destination destination, double distance){
        super(name, description, cost, capacity, destination);
        this.distance = distance;
    }

    public double getDistance() {
        return distance;
    }

    public void setDistance(double distance){
        this.distance =distance;
    }

    public void printActivityDetails() {
        super.printActivityDetails();
        System.out.println("Distance: " + distance);
    }
}
