import java.util.ArrayList;
import java.util.List;

public class TheatreShow extends Activity {

    private List<Star> stars;

    public TheatreShow(String name, String description, double cost, int capacity, Destination destination) {
        super(name, description, cost, capacity, destination);
        this.stars = new ArrayList<>();
    }

    public List<Star> getStars(){
        return stars;
    }

    public void setStars(List<Star> stars){
        this.stars = stars;
    }

    public void addStars(String actorName, String characterName){
        stars.add(new Star(actorName,characterName));
    }

    public void printActivityDetails(){
        super.printActivityDetails();
        System.out.println("Stars Listed Here:");
        for(Star i: stars){
            System.out.println(i + ",");
        }
    }

}

