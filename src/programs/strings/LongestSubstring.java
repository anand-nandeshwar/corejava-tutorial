package programs.strings;

import java.util.*;

public class LongestSubstring {

    public static int longestUniqueSubstringLength(String str) {

        Set<Character> set = new HashSet<>();

        int left = 0;
        int maxLength = 0;

        for (int right = 0; right < str.length(); right++) {

            char ch = str.charAt(right);

            while (set.contains(ch)) {
                set.remove(str.charAt(left));
                left++;
            }

            set.add(ch);

            maxLength = Math.max(
                    maxLength, right - left + 1
            );
        }

        return maxLength;
    }

    public static String longestSubstring(String str) {

        Set<Character> set = new HashSet<>();

        int left = 0;
        int maxLength = 0;
        int startIndex = 0;

        for (int right = 0; right < str.length(); right++) {

            char current = str.charAt(right);

            // Remove duplicate characters
            while (set.contains(current)) {
                set.remove(str.charAt(left));
                left++;
            }

            set.add(current);

            // Update maximum length
            if (right - left + 1 > maxLength) {

                maxLength = right - left + 1;
                startIndex = left;
            }
        }

        return str.substring(startIndex, startIndex + maxLength);
    }

    public static void main(String[] args) {

        System.out.println(
                longestUniqueSubstringLength("abcabcbb")
        );
    }
}
