
public class Task11 {
    public static void main(String[] args) {

        int[] numbers = {2, 4, 6, 8, 1, 3, 5, 7};

        int sum = 0;

        for (int i = 1; i < numbers.length; i += 2) {
            sum += numbers[i];
        }

        System.out.println("Sum: " + sum);
    }
}