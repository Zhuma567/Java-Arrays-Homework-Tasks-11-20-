
public class Task17 {
    public static void main(String[] args) {

        int[] numbers = {1, 3, 5, 2, 4, 6};
        int[] doubled = new int[6];

        for (int i = 0; i < numbers.length; i++) {
            doubled[i] = numbers[i] * 2;
        }

        System.out.print("Original: ");

        for (int i = 0; i < numbers.length; i++) {
            System.out.print(numbers[i] + " ");
        }

        System.out.println();

        System.out.print("Doubled: ");

        for (int i = 0; i < doubled.length; i++) {
            System.out.print(doubled[i] + " ");
        }
    }
}