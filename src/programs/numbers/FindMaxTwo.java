package programs.numbers;

import java.util.*;

/**
 * Find top two max numbers
 */
public class FindMaxTwo {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(1,11,6,9,5,10);
        findTopTwoMaxWithSort(numbers);
        findTopTwoMaxWithStreams(numbers);
        findTopMax(numbers);
    }

    static void findTopTwoMaxWithStreams(List<Integer> numbers){
      int[] topMax = numbers.stream().sorted(Comparator.reverseOrder())
              .limit(2)
              .mapToInt(Integer::intValue)
                      .toArray();
        System.out.println(Arrays.toString(topMax));
    }

    static void findTopTwoMaxWithSort(List<Integer> numbers){
        Collections.sort(numbers);
        int secondMax = numbers.get(numbers.size() -2);
        int max = numbers.getLast();
        System.out.println(secondMax+","+max);
    }

    static void findTopMax(List<Integer> numbers){
        int max = Integer.MIN_VALUE;
        int secondMax = Integer.MIN_VALUE;
        for (Integer num : numbers){ // 1, 5,10,2,11
            if(num > max){
                secondMax = max;
                max = num;
            } else if (num > secondMax) {
                secondMax = num;
            }
        }
        System.out.println(secondMax+","+max);
    }
}
