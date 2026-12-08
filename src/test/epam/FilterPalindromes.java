package test.epam;

import java.util.Arrays;
import java.util.List;
import java.util.stream.IntStream;

public class FilterPalindromes {
    public static void main(String[] args) {
        List<String> words = Arrays.asList("Radar", "Java", "Level", "Stream", "Madam", "Code", "Civic");

        List<String> palindromes = words.stream()
                .filter(FilterPalindromes::isPalindrome)
                .toList(); // Use .collect(Collectors.toList()) if on Java 8-15

        System.out.println("Palindromes found: " + palindromes);
    }

    // Helper method using IntStream to check a single string
    private static boolean isPalindrome(String str) {
        if (str == null || str.isEmpty()) {
            return false;
        }
        String cleanStr = str.toLowerCase();
        return IntStream.range(0, cleanStr.length() / 2)
                .allMatch(i -> cleanStr.charAt(i) == cleanStr.charAt(cleanStr.length() - i - 1));
    }
}

