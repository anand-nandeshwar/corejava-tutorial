package test.epam;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class TwoSumIndices {

    public static void main(String[] args) {
        int[] nums = {2, 7, 11, 15, 1, 8, 3, 4};
        int target = 9;

        for (List<Integer> indices : findPairIndices(nums, target)) {
          System.out.println("Using nested loop: " + indices);
        }
        System.out.println("Using streams: ");
        findAllIndices(nums, target).forEach(System.out::println);
    }

    static List<List<Integer>> findPairIndices(int[] nums, int target) {
        List<List<Integer>> pairs = new ArrayList<>();

        for (int i = 0; i < nums.length; i++) {
            for (int j = i + 1; j < nums.length; j++) {
                if (nums[i] + nums[j] == target) {
                    pairs.add(Arrays.asList(i, j));
                }
            }
        }

        return pairs;
    }

    static List<List<Integer>> findPairIndicesOptimized(int[] nums, int target) {
        List<List<Integer>> pairs = new ArrayList<>();
        java.util.Map<Integer, Integer> numToIndex = new java.util.HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            int complement = target - nums[i];
            if (numToIndex.containsKey(complement)) {
                pairs.add(Arrays.asList(numToIndex.get(complement), i));
            }
            numToIndex.put(nums[i], i);
        }

        return pairs;
    }

    static List<List<Integer>> findPairIndicesUsingStreams(int[] nums, int target) {
        List<List<Integer>> pairs = new ArrayList<>();
        java.util.Map<Integer, Integer> numToIndex = new java.util.HashMap<>();

        Arrays.stream(nums).forEach(num -> {
            int complement = target - num;
            if (numToIndex.containsKey(complement)) {
                pairs.add(Arrays.asList(numToIndex.get(complement), java.util.Arrays.asList(nums).indexOf(num)));
            }
            numToIndex.put(num, Arrays.asList(nums).indexOf(num));
        });

        return pairs;
    }
    
    static List<List<Integer>> findAllIndices(int[] nums, int target) {
        List<List<Integer>> allIndices = new ArrayList<>();
        findAllIndices(nums, target, 0, 0L, new ArrayList<>(), allIndices);
        return allIndices;
    }

    private static void findAllIndices(int[] nums, int target, int start,
                                       long sum, List<Integer> current,
                                       List<List<Integer>> allIndices) {
        for (int i = start; i < nums.length; i++) {
            current.add(i);
            long newSum = sum + nums[i];

            if (newSum == target) {
                allIndices.add(new ArrayList<>(current));
            }

            findAllIndices(nums, target, i + 1, newSum, current, allIndices);
            current.remove(current.size() - 1);
        }
    }
}
