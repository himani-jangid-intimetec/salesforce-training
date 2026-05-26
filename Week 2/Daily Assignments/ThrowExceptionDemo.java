public class ThrowExceptionDemo {
    public static void main(String[] args) {
        try {
            throw new ArithmeticException("Invalid arithmetic operation");
        } catch (ArithmeticException e) {
            System.out.println("Exception handled: " + e.getMessage());
        }
    }
}
