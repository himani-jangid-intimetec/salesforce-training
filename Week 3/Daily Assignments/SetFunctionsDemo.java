import java.util.HashSet;
import java.util.Set;

public class SetFunctionsDemo {
    public static void main(String[] args) {
        Set<String> plans = new HashSet<>();

        plans.add("4G");
        plans.add("5G");
        plans.add("Fiber");

        System.out.println("Size: " + plans.size());

        System.out.println("Contains 5G: " + plans.contains("5G"));

        plans.remove("4G");

        System.out.println("Is empty: " + plans.isEmpty());

        System.out.println("Plans: " + plans);

        plans.clear();

        System.out.println("After clear: " + plans);
    }
}
