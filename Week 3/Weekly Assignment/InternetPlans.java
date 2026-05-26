import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

class InternetPlan {
    private int id;
    private String name;
    private double price;
    private int speed;
    private int validity;
    private String type;

    public InternetPlan(int id, String name, double price, int speed, int validity, String type) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.speed = speed;
        this.validity = validity;
        this.type = type;
    }

    public double getPrice() {
        return price;
    }

    public int getSpeed() {
        return speed;
    }

    public int getValidity() {
        return validity;
    }

    public String getType() {
        return type;
    }

    @Override
    public String toString() {
        return "Internet Plan={" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", price=" + price +
                ", speed=" + speed +
                ", validity=" + validity +
                ", type='" + type + '\'' +
                "}";
    }
}

public class InternetPlans {
    public static void main(String[] args) {
        List<InternetPlan> plans = new ArrayList<>();

        plans.add(new InternetPlan(1, "Basic Plan", 299, 20, 28, "4G"));
        plans.add(new InternetPlan(2, "Premium Plan", 599, 100, 56, "5G"));
        plans.add(new InternetPlan(3, "Starter Plan", 199, 10, 14, "2G"));
        plans.add(new InternetPlan(4, "Ultra Plan", 799, 200, 84, "5G"));

        System.out.println("\nPlans under 500:");
        for (InternetPlan plan : plans) {
            if (plan.getPrice() < 500) {
                System.out.println(plan);
            }
        }

        System.out.println("\nPlans with speed above 50 Mbps:");
        for (InternetPlan plan : plans) {
            if (plan.getSpeed() > 50) {
                System.out.println(plan);
            }
        }

        System.out.println("\nPlans with validity above 30 days:");
        for (InternetPlan plan : plans) {
            if (plan.getValidity() > 30) {
                System.out.println(plan);
            }
        }

        Collections.sort(plans, Comparator.comparingDouble(InternetPlan::getPrice));
        System.out.println("\nSorted by price:");
        for (InternetPlan plan : plans) {
            System.out.println(plan);
        }

        Collections.sort(plans, Comparator.comparingInt(InternetPlan::getSpeed));
        System.out.println("\nSorted by speed:");
        for (InternetPlan plan : plans) {
            System.out.println(plan);
        }

        Collections.sort(plans, Comparator.comparing(InternetPlan::getType));
        System.out.println("\nSorted by network type:");
        for (InternetPlan plan : plans) {
            System.out.println(plan);
        }
    }
}
