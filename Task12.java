
import java.util.Scanner;

public class Task12 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[] numbers = new int[10];
        int count = 0;

        System.out.println("Enter 10 numbers:");

        for (int i = 0; i < numbers.length; i++) {
            numbers[i] = sc.nextInt();

            if (numbers[i] % 3 == 0) {
                count++;
            }
        }

        System.out.println("Count: " + count);

        sc.close();
    }
}
