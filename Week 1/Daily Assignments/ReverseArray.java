import java.util.Scanner;

public class ReverseArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] originalArray = new int[10];
        int[] reversedArray = new int[10];

        System.out.println("Enter 10 integers: ");

        for(int index = 0; index < 10; index++) {
            originalArray[index] = sc.nextInt();
        }

        int iterator = 0;
        for(int index = originalArray.length - 1; index >= 0; index--) {
            reversedArray[iterator] = originalArray[index];
            iterator++;
        }

        System.out.println("Reversed Array: ");
        for(int num: reversedArray) {
            System.out.print(num + " ");
        }

        sc.close();
    }
}
