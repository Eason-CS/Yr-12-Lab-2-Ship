import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args){

        System.out.println("---Test 1: Setting up Hong Kong cruise---");
        CruiseShip HKCruise = new CruiseShip("CIS", 5);

        Destination CausewayBay = new Destination("Causeway Bay");
        Destination Central = new Destination("Central");
        Destination Wanchai = new Destination("Wanchai");

        Attraction eatingFood = new Attraction("Food","HK Food", 100, 20, CausewayBay);
        TheatreShow Show = new TheatreShow("HK show", "Amazing performance",100, 50,Central);
        Show.addStars("Actor one","King");
        Show.addStars("Actor two", "Queen");

        WalkingTour cityWalk = new WalkingTour("HK Walk","HK island",50, 30, Wanchai,20);

        CausewayBay.addActivity(eatingFood);
        Central.addActivity(Show);
        Wanchai.addActivity(cityWalk);

        HKCruise.addDestination(CausewayBay);
        HKCruise.addDestination(Central);
        HKCruise.addDestination(Wanchai);

        HKCruise.printItinerary();

        System.out.println(" ");
        System.out.println("---Test 2: Creating passengers---");

        StandardPassenger Eason = new StandardPassenger("Eason", 1,20);
        SeniorPassenger Jonathan = new SeniorPassenger("Jonathan", 1, 300);
        PremiumPassenger Allen = new PremiumPassenger("Allen", 1);

        HKCruise.addPassenger(Eason);
        HKCruise.addPassenger(Jonathan);
        HKCruise.addPassenger(Allen);
        HKCruise.printPassengerList();


        System.out.println(" ");
        System.out.println("---Test 3: Signing up for activities---");
        System.out.println("Eason (Standard, Balance: $20) signing up:");
        System.out.println("- eatingfood (100): " +
                (Eason.signUpForActivity(eatingFood) ? "SUCCESS" : "FAILED"));

        System.out.println("Jonathan (Senior, Balance: 300, 10% discount) signing up:");
        System.out.println("- Show ($90 after discount): " +
                (Jonathan.signUpForActivity(Show) ? "SUCCESS" : "FAILED"));

        System.out.println("Allen (Premium) signing up:");
        System.out.println("- All activities: FREE");
        Allen.signUpForActivity(eatingFood);
        Allen.signUpForActivity(cityWalk);
        System.out.println();

        System.out.println(" ");
        System.out.println("---Test 4: Pasenger details---");

        Eason.printPassengerDetails();
        System.out.println(" ");
        Jonathan.printPassengerDetails();
        System.out.println(" ");
        Allen.printPassengerDetails();

        System.out.println(" ");
        System.out.println("---Test 5: Available activities---");

        HKCruise.printAvailableActivities();

        System.out.println(" ");
        System.out.println("---Test 6: Cruiseship capacity---");
        System.out.println("HK Cruise is a small yacht, with the maximum capacity of 5 people");


        int count = 0;
        for(int i=1; i<=7; i++){
            StandardPassenger temp = new StandardPassenger("Passenger" +i, 100+i,100);
            boolean added = HKCruise.addPassenger(temp);
            if(added){
                count++;
            }
        }

        System.out.println("Trying to add 10 people to the cruise");
        System.out.println("Successfully added (there are alreday 3 ppl in the cruise): " + count);
        System.out.println("Final passenger count: " + HKCruise.getPassengers().size());

        System.out.println(" ");
        System.out.println("---Test 7: Activity capacity---");
        System.out.println("eatingFood has a maximum capacity of 20 people. I am trying to sign up 21st passenger");

        List<Passenger> test = new ArrayList<>();
        for(int i = 1; i<=25; i++){
            StandardPassenger temp = new StandardPassenger("temp passenger"+i, 100+i, 100);
            HKCruise.addPassenger(temp);
            test.add(temp);
            if(i<=20){
                temp.signUpForActivity(eatingFood);
            }
        }

        StandardPassenger extra = new StandardPassenger("Extra Passenger", 3000, 100.00);
        System.out.println("Sign up result: " +
                (extra.signUpForActivity(eatingFood) ? "SUCCESS" : "FAILED - Activity full"));
        System.out.println();


    }




}

