public class PremiumPassenger extends Passenger{

    public PremiumPassenger(String name, int passengerNum){
        super(name, passengerNum);
    }

    public boolean canSignUpForActivity(Activity activity){
        return true;
    }

    public double calculatePrice(Activity activity) {
        return 0.0;
    }

    public String getPassengerType(){
        return "Premium";
    }

    public String getBalanceInfo(){
        return "Free activities :)";
    }

}
