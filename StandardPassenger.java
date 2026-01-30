public class StandardPassenger extends Passenger{
    private double balance;

    public StandardPassenger(String name, int passengerNum, double balance){
        super(name, passengerNum);
        this.balance = balance;
    }

    public double getBalance(){
        return balance;
    }

    public void setBalance(double balance){
        this.balance = balance;
    }

    public boolean canSignUpForActivity(Activity activity){
        return balance >= activity.getCost();
    }

    public double calculatePrice(Activity activity){
        return activity.getCost();
    }

    public void recordPayment(Activity activity, double price){
        balance = balance - price;
    }

    public String getPassengerType(){
        return "Standard";
    }

    public String getBalanceInfo(){
        return "Balance: " + balance;
    }

}
