class InvalidRechargeException extends Exception {
    public InvalidRechargeException(String message) {
        super(message);
    }
}

public class CustomExceptionDemo {
    public static void rechargePlan(int amount) throws InvalidRechargeException {
        if (amount < 100) {
            throw new InvalidRechargeException("Recharge Amount must be greater than 100");
        }

        System.out.println("Recharge successfull");
    }
    public static void main(String[] args) {
        try {
            rechargePlan(90);
        } catch (InvalidRechargeException e) {
            System.out.println("Custom exception caught: ");
            System.out.println(e.getMessage());
        }
    }
}
