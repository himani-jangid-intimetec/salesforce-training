import java.util.ArrayList;
import java.util.List;

public class ReverseListDemo {
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>();

        list.add(10);
        list.add(20);
        list.add(30);
        list.add(40);

        System.out.print("Original list: ");
        System.out.println(list);

        List<Integer> reversedList = new ArrayList<>();

        for(int index = list.size() - 1; index >= 0; index--) {
            reversedList.add(list.get(index));
        }

        System.out.print("Reversed list: ");
        System.out.println(reversedList);
    }
}
