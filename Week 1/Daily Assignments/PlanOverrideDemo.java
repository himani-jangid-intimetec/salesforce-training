class User {
    public void showBenefits() {
        System.out.println("Normal User Benefits: ");
        System.out.println("5% Discount");
    }
}

class PrimeUser extends User {
    @Override
    public void showBenefits() {
        System.out.println("Prime User Benefits: ");
        System.out.println("20% Discount");
        System.out.println("Free OTT Subscription");
        System.out.println("Priority Customer Support");
    }
}

public class PlanOverrideDemo {
    public static void main(String[] args) {
        User user1 = new User();
        User user2 = new PrimeUser();

        System.out.println("--------- Normal User ---------");
        user1.showBenefits();

        System.out.println();

        System.out.println("------------- Prime User ------------");
        user2.showBenefits();
    }
}
