package programs.strings;

import java.util.*;

public class GroupAnagramsSolution {
    // Groups anagrams together and returns list of groups.
    public static List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> map = new HashMap<>();
        for (String s : strs) {
            // Count characters (26 letters)
            int[] count = new int[26];
            for (char c : s.toCharArray()) {
                count[c - 'a']++;
            }
            // Build a key from counts, e.g. "1#0#0#2#..."
            StringBuilder keyBuilder = new StringBuilder();
            for (int freq : count) {
                keyBuilder.append(freq).append('#');
            }
            String key = keyBuilder.toString();

            // Add string to the corresponding anagram group
            map.computeIfAbsent(key, k -> new ArrayList<>()).add(s);
        }
        // Return grouped anagrams
        return new ArrayList<>(map.values());
    }


    static List<List<String>> groupAnagramsUsingSorting(String[] strs) {
        Map<String, List<String>> map = new HashMap<>();
        for (String s : strs) {
            char[] chars = s.toCharArray();
            Arrays.sort(chars);
            String key = new String(chars);
            map.computeIfAbsent(key, k -> new ArrayList<>()).add(s);
        }
        return new ArrayList<>(map.values());
    }

    public static void main(String[] args) {
        String[] input = {"eat","tea","tan","ate","nat","bat"};
        List<List<String>> groups = groupAnagrams(input);
        System.out.println(groups);
        System.out.println("Using sorting: " + groupAnagramsUsingSorting(input));
        // Example output (order may vary): [["eat","tea","ate"], ["tan","nat"], ["bat"]]
    }
}

