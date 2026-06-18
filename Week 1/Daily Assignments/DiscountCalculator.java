import java.util.Scanner;

public class DiscountCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter User Type(Premium/Normal): ");
        String userType = sc.nextLine();

        System.out.println("Enter plan price: ");
        double price = sc.nextDouble();

        double finalPrice;

        if(userType.equalsIgnoreCase("Premium")) {
            finalPrice = price - (price * 20 / 100);
        } else {
            finalPrice = price - (price * 5 / 100);
        }

        System.out.println("Final price after discount: " + finalPrice);

        sc.close();
    }
}
