import java.util.ArrayList;
import java.util.Arrays;

public class ConversionDemo {
    public static void main(String[] args) {
        ArrayList<String> list = new ArrayList<>();

        list.add("4G");
        list.add("5G");

        String[] arr = list.toArray(new String[0]);

        System.out.println("Array elements: ");

        for(String s : arr) {
            System.out.println(s);
        }

        String[] plans = {"Fiber", "Broadband"};
        ArrayList<String> newList = new ArrayList<>(Arrays.asList(plans));

        System.out.println(newList);
    }
}
