public class SeniorPassenger extends Passenger {
    private double balance;
    private static final double DISCOUNT_RATE = 0.10;

    public SeniorPassenger(String name, int passengerNumber, double balance) {
        super(name, passengerNumber);
        this.balance = balance;
    }

    private double calculateDiscountedCost(double cost) {
        return cost * (1 - DISCOUNT_RATE);
    }

    public boolean canSignUpForActivity(Activity activity) {
        return balance >= calculateDiscountedCost(activity.getCost());
    }

    public double calculatePrice(Activity activity) {
        return calculateDiscountedCost(activity.getCost());
    }

    public void recordPayment(Activity activity, double price) {
        balance = balance - price;
    }

    public String getPassengerType() {
        return "Senior";
    }

    public String getBalanceInfo() {
        return "Balance: " + balance + " (10% discount on activities)";
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }
}