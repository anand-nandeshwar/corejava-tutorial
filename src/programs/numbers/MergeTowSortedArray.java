package programs.numbers;

import java.util.Arrays;
import java.util.stream.IntStream;

public class MergeTowSortedArray {
    public static void main(String[] args) {
        int[] arr1 = {1, 3, 5, 8};
        int[] arr2 = {2, 4, 7};

        int[] mergedArray = mergeSortedArrays(arr1, arr2);

        System.out.println("Optimized merge: " + Arrays.toString(mergedArray));
        System.out.println("Stream merge: "
                + Arrays.toString(mergeSortedArraysUsingStreams(arr1, arr2)));
    }

    public static int[] mergeSortedArraysUsingStreams(int[] arr1, int[] arr2) {
        return IntStream.concat(Arrays.stream(arr1), Arrays.stream(arr2))
                .sorted()
                .toArray();
    }

    public static int[] mergeSortedArrays(int[] arr1, int[] arr2) {
        int[] mergedArray = new int[arr1.length + arr2.length];
        int i = 0, j = 0, k = 0;

        while (i < arr1.length && j < arr2.length) {
            if (arr1[i] < arr2[j]) {
                mergedArray[k++] = arr1[i++];
            } else {
                mergedArray[k++] = arr2[j++];
            }
            System.out.println("Merged array so far: " + Arrays.toString(Arrays.copyOf(mergedArray, k)));
        }

        // Copy any remaining elements from either array
        while (i < arr1.length) {
            mergedArray[k++] = arr1[i++];
        }

        while (j < arr2.length) {
            mergedArray[k++] = arr2[j++];
        }

        return mergedArray;
    }
}
