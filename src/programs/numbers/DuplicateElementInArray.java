package programs.numbers;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Find duplicate elements in an array
 * Input: {1, 2, 3, 2, 4, 5, 1}
 * Output: 1, 2
 */
public class DuplicateElementInArray {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 2, 4, 5, 1};
        usingNestedLoop(arr);
        usingStreams(arr);
        usingStreamWithSet(arr);
    }

    private static void usingNestedLoop(int[] arr) {
        System.out.println("Duplicate elements in the array:");
        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] == arr[j]) {
                    System.out.println(arr[i]);
                }
            }
        }
    }

    static void usingStreams(int[] arr) {
        System.out.println("Duplicate elements in the array using streams:");
        Arrays.stream(arr)
                .filter(i -> isDuplicate(arr, i))
                .distinct()
                .forEach(System.out::println);
    }

    static boolean isDuplicate(int[] arr, int num) {
        return Arrays.stream(arr).filter(i -> i == num).count() > 1;
    }


    static void usingStreamWithSet(int[] arr) {
        List<Integer> list = Arrays.stream(arr).boxed().toList();
        Set<Integer> uniqueElements = new HashSet<>();
        // If add() returns false, it's a duplicate
        list.stream().filter(number -> !uniqueElements.add(number))
                .forEach(System.out::println);
    }
}
