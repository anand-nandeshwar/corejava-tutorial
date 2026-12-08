package test.epam;

import java.util.Arrays;
import java.util.stream.IntStream;

public class MergeAndSortArray {


    public static void main(String[] args) {
        int[] arr1 = {1, 3, 5, 7};
        int[] arr2 = {2, 4, 6, 8};

        int[] mergedAndSortedArray = mergeAndSortArrays(arr1, arr2);

        System.out.print("Merged and Sorted Array: ");
        for (int num : mergedAndSortedArray) {
            System.out.print(num + " ");
        }
    }

    /**
     * Merges two sorted arrays into a single sorted array.
     *
     * @param arr1 The first sorted array.
     * @param arr2 The second sorted array.
     * @return A new array containing all elements from arr1 and arr2, sorted in ascending order.
     */
    public static int[] mergeAndSortArrays(int[] arr1, int[] arr2) {
        int[] mergedArray = new int[arr1.length + arr2.length];
        int i = 0, j = 0, k = 0;

        while (i < arr1.length && j < arr2.length) {
            if (arr1[i] < arr2[j]) {
                mergedArray[k++] = arr1[i++];
            } else {
                mergedArray[k++] = arr2[j++];
            }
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

    static int[] mergeAndSortArraysUsingStreams(int[] arr1, int[] arr2) {
        return IntStream.concat(Arrays.stream(arr1), Arrays.stream(arr2))
                .sorted()
                .toArray();
    }
}
