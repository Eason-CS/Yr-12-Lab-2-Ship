import java.util.ArrayList;
import java.util.List;

public class Passenger {

    private String name;
    private int passengerNum;
    private List<ActivitySignup> signedUpActivities;

    public Passenger(String name, int passengerNum) {
        this.name = name;
        this.passengerNum = passengerNum;
        this.signedUpActivities = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public int getPassengerNum() {
        return passengerNum;
    }

    public List<ActivitySignup> getSignedUpActivities() {
        return signedUpActivities;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPassengerNum(int passengerNum) {
        this.passengerNum = passengerNum;
    }

    public void setSignedUpActivities(List<ActivitySignup> signedUpActivities) {
        this.signedUpActivities = signedUpActivities;
    }

    public boolean hasActivityAtDestination(Destination destination) {
        for (ActivitySignup i : signedUpActivities) {
            if (i.getActivity().getDestination().equals(destination)) {
                return true;
            }
        }
        return false;
    }

    public boolean canSignUpForActivity(Activity activity) {
        return true;
    }

    public double calculatePrice(Activity activity) {
        return activity.getCost();
    }

    public void recordPayment(Activity activity, double price) {
    }


    public boolean signUpForActivity(Activity activity) {
        if (hasActivityAtDestination(activity.getDestination())) {
            return false;
        }
        if (canSignUpForActivity(activity)) {
            if (activity.signUpPassenger(this)) {
                double pricePaid = calculatePrice(activity);
                ActivitySignup signup = new ActivitySignup(activity, pricePaid);
                signedUpActivities.add(signup);
                recordPayment(activity, pricePaid);
                return true;
            }
        }
        return false;
    }

    public void printPassengerDetails() {
        System.out.println("Passenger Name: " + name);
        System.out.println("Passenger Number: " + passengerNum);
        System.out.println("Passenger Type: " + getPassengerType());
        System.out.println(getBalanceInfo());
        System.out.println("Activities Signed Up For:");

        if (signedUpActivities.isEmpty()) {
            System.out.println("  None");
        } else {
            for (ActivitySignup signup : signedUpActivities) {
                Activity activity = signup.getActivity();
                System.out.println("  - Destination: " + activity.getDestination().getName() +
                        ", Activity: " + activity.getName() +
                        ", Price Paid: " + signup.getPricePaid());
            }
        }
    }


    public String getPassengerType() {
        return "Passenger";
    }

    public String getBalanceInfo() {
        return "Balance: Not applicable";
    }
}



