
import java.util.Scanner;

public class Task16 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[] scores = new int[6];
        int count = 0;

        System.out.println("Enter 6 scores:");

        for (int i = 0; i < scores.length; i++) {
            scores[i] = sc.nextInt();

            if (scores[i] >= 60) {
                count++;
            }
        }

        System.out.println("Passed: " + count);

        sc.close();
    }
}