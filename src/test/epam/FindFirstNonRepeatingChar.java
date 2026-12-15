package test.epam;

import java.util.Arrays;
import java.util.Collections;

public class FindFirstNonRepeatingChar {

    public static void main(String[] args) {
        String input = "swiss";
        char result = findFirstNonRepeatingChar(input);
        System.out.println("First non-repeating character: " + result);
        System.out.println("First non-repeating character java8: " + findFirstNonRepeatingCharUsingStreams(input));
        System.out.println("First non-repeating character java8: " + findFirstNonRepeatingCharUsingStreams2(input));
    }

    public static char findFirstNonRepeatingChar(String input) {
        int[] charCount = new int[256]; // Assuming ASCII characters

        // Count occurrences of each character
        for (char c : input.toCharArray()) {
            charCount[c]++;
        }

        // Find the first non-repeating character
        for (char c : input.toCharArray()) {
            if (charCount[c] == 1) {
                return c;
            }
        }

        throw new IllegalArgumentException("No non-repeating character found");
    }

    static char findFirstNonRepeatingCharUsingStreams(String input) {
        return input.chars()
                .mapToObj(c -> (char) c)
                .filter(c -> !isDuplicate(c, input))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("No non-repeating character found"));
    }

    static boolean isDuplicate (char ch, String str){
        return str.chars().filter(c ->  c == ch).count() > 1;
    }


    static boolean isDuplicateInteger (int[] numArray, int num) {
        return Arrays.stream(numArray).filter(n -> n == num).count() > 1;
    }

    static char findFirstNonRepeatingCharUsingStreams2(String input) {
        for (char c : input.toCharArray()) {
            if (!isDuplicate(c, input)) {
                return c;
            }
        }
        throw new IllegalArgumentException("No non-repeating character found");
    }
}
