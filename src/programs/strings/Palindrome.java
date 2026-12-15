package programs.strings;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.IntStream;

public class Palindrome {
    public static void main(String[] args) {
        String input = "ananad";
        System.out.println("is palindrom=>" + isPalindrome(input));
        List<String> inputList = List.of("madam", "hello", "level", "java", "racecar");
        List<String> palindromes = Palindrome.findPalindromes(inputList);
        System.out.println(palindromes); // [madam, level, racecar]
    }

    public static List<String> findPalindromes(List<String> strings) {
        List<String> palindromes = new ArrayList<>();
        for (String value : strings) {
            if (isPalindrome(value)) {
                palindromes.add(value);
            }
        }
        return palindromes;
    }

    private static boolean isPalindrome(String input) {
        int length = input.length();
        for (int i = 0; i < length / 2; i++) {
            if (input.charAt(i) != input.charAt(length - i - 1)) {
                return false;
            }
        }
        return true;
    }

    private static boolean isPalindromeUsingStringBuilder(String input) {
        String reversed = new StringBuilder(input).reverse().toString();
        return input.equals(reversed);
    }

    private static boolean isPalindromeUsingStreams(String input) {
        return IntStream.range(0, input.length() / 2)
                .allMatch(i -> input.charAt(i) == input.charAt(input.length() - 1 - i));
    }
}
