package test.wipro;

import java.util.*;

/**
 * Write a program to print only unique number from the list keeping the number order same as given inputs.
 */
public class WiproUniqueAndPreserveSequence {

    public static void main(String[] args) {
       List<Integer> numbers = Arrays.asList(9, 2, 3, 4, 5, 6, 4, 1, 2);

        List<Integer> uniqueNumbers = getUniqueNumbers(numbers);
        System.out.println(uniqueNumbers);
        System.out.println(getUniqueNumbersLinkedList(numbers));
    }

    static List<Integer> getUniqueNumbers(List<Integer> numbers){
        List<Integer> uniqueNumbers = new ArrayList<>();
        for (Integer number : numbers) {
            if (!uniqueNumbers.contains(number)) {
                uniqueNumbers.add(number);
            }
        }
        return uniqueNumbers;
    }

    static List<Integer> getUniqueNumbersLinkedList(List<Integer> numbers){
        List<Integer> uniqueNumbers = new LinkedList<>();
        for (Integer number : numbers) {

            boolean isPresent = uniqueNumbers.stream().anyMatch(existing -> existing.equals(number));
            if (!isPresent) {
                uniqueNumbers.add(number);
            }
        }
        return new LinkedList<>(uniqueNumbers);
    }
}
