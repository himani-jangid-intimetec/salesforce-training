import java.util.ArrayList;
import java.util.List;

class InternetPlan {
    int price;

    InternetPlan(int price) {
        this.price = price;
    }

    @Override
    public String toString() {
        return "Plan Price: " + price;
    }
}

public class PlanSearchDemo {
    public static void main(String[] args) {
        List<InternetPlan> plans = new ArrayList<>();

        plans.add(new InternetPlan(600));
        plans.add(new InternetPlan(800));
        plans.add(new InternetPlan(1000));

        int customerBudget = 900;

        System.out.println("Recommended plans: ");
        
        for(InternetPlan plan: plans) {
            if(Math.abs(plan.price - customerBudget) <= 100) {
                System.out.println(plan);
            }
        }
    }
}
