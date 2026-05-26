import java.util.HashSet;
import java.util.Set;

class Plan {
    int price;
    String type;

    Plan(int price, String type) {
        this.price = price;
        this.type = type;
    }

    @Override
    public String toString() {
        return "Plan price: " + price + ", type: " + type;
    }
}

public class PlanSetDemo {
    public static void main(String[] args) {
        Set<Plan> planSet = new HashSet<>();

        planSet.add(new Plan(499, "4G"));
        planSet.add(new Plan(599, "5G"));
        planSet.add(new Plan(799, "Fiber"));

        System.out.println("Plans in set: ");

        for(Plan plan: planSet) {
            System.out.println(plan);
        }
    }
}
