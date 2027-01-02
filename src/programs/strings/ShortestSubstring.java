package programs.strings;

import java.util.HashMap;
import java.util.Map;

public class ShortestSubstring {

    public static String findShortestSubstring(String s, String p) {

        if (s == null || p == null || p.isEmpty()
                || s.length() < p.length()) {
            return "";
        }

        Map<Character, Integer> map = new HashMap<>();

        // Store frequency of characters in p
        for (char ch : p.toCharArray()) {
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        int left = 0;
        int required = p.length();

        int minLength = Integer.MAX_VALUE;
        int startIndex = 0;

        for (int right = 0; right < s.length(); right++) {

            char ch = s.charAt(right);

            if (map.containsKey(ch)) {

                if (map.get(ch) > 0) {
                    required--;
                }

                map.put(ch, map.get(ch) - 1);
            }

            // Shrink window when all characters are found
            while (required == 0) {

                int windowLength = right - left + 1;

                if (windowLength < minLength) {
                    minLength = windowLength;
                    startIndex = left;
                }

                char leftChar = s.charAt(left);

                if (map.containsKey(leftChar)) {

                    map.put(leftChar, map.get(leftChar) + 1);

                    if (map.get(leftChar) > 0) {
                        required++;
                    }
                }

                left++;
            }
        }

        if (minLength == Integer.MAX_VALUE) {
            return "";
        }

        return s.substring(startIndex, startIndex + minLength);
    }

    public static void main(String[] args) {

        String s = "ADOBECODEBANC";
        String p = "ABC";

        String result = findShortestSubstring(s, p);

        System.out.println("Shortest substring: " + result);
        System.out.println("Length: " + result.length());
    }
}
