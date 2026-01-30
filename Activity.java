import java.util.ArrayList;
import java.util.List;

public class Activity {

    private String name;
    private String description;
    private double cost;
    private int capacity;
    private Destination destination;
    private List<Passenger> signedUpPassengers;

    public Activity(String name, String description, double cost, int capacity, Destination destination){
        this.name = name;
        this.description = description;
        this.cost = cost;
        this.capacity = capacity;
        this.destination = destination;
        this.signedUpPassengers = new ArrayList<>();
    }

    public String getName(){
        return name;
    }

    public String getDescription(){
        return description;
    }

    public double getCost(){
        return cost;
    }

    public int getCapacity(){
        return capacity;
    }

    public Destination getDestination(){
        return destination;
    }

    public List<Passenger> getSignedUpPassengers(){
        return signedUpPassengers;
    }

    public void setName(String name){
        this.name = name;
    }

    public void setDescription(String description){
        this.description = description;
    }

    public void setCost (double cost){
        this.cost = cost;
    }

    public void setCapacity(int capacity){
        this.capacity = capacity;
    }

    public void setDestination(Destination destination) {
        this.destination = destination;
    }

    public void setSignedUpPassengers(List<Passenger> signedUpPassengers) {
        this.signedUpPassengers = signedUpPassengers;
    }

    public boolean isFull(){
        return signedUpPassengers.size() >= capacity;
    }

    public int AvailableSpaces(){
        return capacity - signedUpPassengers.size();
    }


    public boolean signUpPassenger(Passenger passenger){
        if(isFull() || passenger.hasActivityAtDestination(destination)){
            return false;
        }signedUpPassengers.add(passenger);
        return true;
    }

    public void printActivityDetails(){
        System.out.println("Name: " + name + ", Description: " + description + ", Cost: " + cost +
                ", Capacity: " + capacity + ", Spaces left: " + AvailableSpaces());
    }

}
