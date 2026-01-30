import java.util.ArrayList;
import java.util.List;

public class CruiseShip {
    private String name;
    private int passengerCapacity;
    private List<Destination> itinerary;
    private List<Passenger> passengers;

    public CruiseShip(String name, int passengerCapacity){
        this.name = name;
        this.passengerCapacity = passengerCapacity;
        this.itinerary = new ArrayList<>();
        this.passengers = new ArrayList<>();
    }

    public String getName(){
        return name;
    }

    public int getPassengerCapacity() {
        return passengerCapacity;
    }

    public List<Destination> getItinerary() {
        return itinerary;
    }

    public List<Passenger> getPassengers(){
        return passengers;
    }

    public void setName(String name){
        this.name = name;
    }

    public void setPassengerCapacity(int passengerCapacity){
        this.passengerCapacity = passengerCapacity;
    }

    public void setItinerary(List<Destination> itinerary){
        this.itinerary = itinerary;
    }

    public void setPassengers(List<Passenger> passengers){
        this.passengers = passengers;
    }

    public boolean addDestination(Destination destination){
        return itinerary.add(destination);
    }

    public boolean addPassenger(Passenger passenger){
        if(passengers.size()<passengerCapacity){
            return passengers.add(passenger);
        }
        return false;
    }

    public void printItinerary(){
        System.out.println("Cruise Ship: " + name);
        System.out.println("Itinerary:");
        for (Destination i : itinerary) {
            System.out.println("\nDestination: " + i.getName());
            System.out.println("Activities:");

            for (Activity activity : i.getActivities()) {
                activity.printActivityDetails();
            }
        }
    }

    public void printPassengerList() {
        System.out.println("Cruise Ship: " + name);
        System.out.println("Passenger Capacity: " + passengerCapacity);
        System.out.println("Number of Passengers: " + passengers.size());

        for (Passenger passenger : passengers) {
            System.out.println("Passenger #" + passenger.getPassengerNum() +
                    ": " + passenger.getName() +
                    " (" + passenger.getPassengerType() + ")");
        }
    }

    public void printAvailableActivities() {
        System.out.println("Activities with Available Spaces:");

        boolean foundActivities = false;
        for (Destination destination : itinerary) {
            for (Activity activity : destination.getActivities()) {
                if (!activity.isFull()) {
                    foundActivities = true;
                    System.out.println("Destination: " + destination.getName() +
                            " - " + activity.getName() +
                            " (Available Spaces: " + activity.AvailableSpaces() + ")");
                }
            }
        }

        if (!foundActivities) {
            System.out.println("No activities with available spaces.");
        }
    }


}
