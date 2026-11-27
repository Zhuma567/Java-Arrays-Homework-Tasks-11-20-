
import java.util.Scanner;

public class Task13 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[] numbers = {5, 2, 8, 2, 7, 9, 4, 6};

        System.out.print("Enter a value: ");
        int search = sc.nextInt();

        int index = -1;

        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] == search) {
                index = i;
                break;
            }
        }

        if (index != -1) {
            System.out.println("Index: " + index);
        } else {
            System.out.println("Not found");
        }

        sc.close();
    }
}