package programs.numbers;

/**
 * This class provides methods to find the minimum and maximum numbers in an array of integers.
 */
public class MinMaxNumber {

    public static void main(String[] args) {
        int[] numbers = {5, 2, 9, 1, 7};
        int min = findMin(numbers);
        int max = findMax(numbers);

        System.out.println("Minimum number: " + min);
        System.out.println("Maximum number: " + max);
    }

    public static int findMin(int[] numbers) {
        int min = Integer.MAX_VALUE;
        for (int num : numbers) {
            if (num < min) {
                min = num;
            }
        }
        return min;
    }

    public static int findMax(int[] numbers) {
        int max = Integer.MIN_VALUE;
        for (int num : numbers) {
            if (num > max) {
                max = num;
            }
        }
        return max;
    }

    private void findMinMax(int[] numbers) {
        int min = Integer.MAX_VALUE;
        int max = Integer.MIN_VALUE;

        for (int num : numbers) {
            if (num < min) {
                min = num;
            }
            if (num > max) {
                max = num;
            }
        }
        System.out.println("Minimum number: " + min);
        System.out.println("Maximum number: " + max);
    }
}
