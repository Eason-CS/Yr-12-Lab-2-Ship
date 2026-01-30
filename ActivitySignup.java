public class ActivitySignup {

    private Activity activity;
    private double pricePaid;

    public ActivitySignup(Activity activity, double pricePaid){
        this.activity = activity;
        this.pricePaid = pricePaid;
    }

    public Activity getActivity(){
        return activity;
    }

    public double getPricePaid(){
        return pricePaid;
    }

    public void setActivity(Activity activity){
        this.activity = activity;
    }

    public void setPricePaid(double pricePaid){
        this.pricePaid = pricePaid;
    }

}
