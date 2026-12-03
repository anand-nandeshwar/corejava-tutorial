package programs;

import com.sun.jdi.Value;

import java.util.*;

public class FindSecondMaxRepeated {

    public static void main(String[] args) {
        String str = "C, Java, C, Java, Node, Node,  Node, Python, C++";
        String[] strings = str.split(",\\s*"); // Split by comma and optional space

        Map<String, Integer> countMap = new HashMap<>();

        // Count frequency of each string
        for (String s : strings) {
            countMap.put(s, countMap.getOrDefault(s, 0) + 1);
        }

        // Sort the map entries by value (count) in descending order
        List<Map.Entry<String, Integer>> sortedEntries = new ArrayList<>(countMap.entrySet());
        sortedEntries.sort((entry1, entry2) -> entry2.getValue() - entry1.getValue());

        // Check if there is a second-highest count
        if (sortedEntries.size() > 1) {
            // The second entry in the sorted list has the second-highest count
            Map.Entry<String, Integer> secondHighest = sortedEntries.get(1);
            System.out.println("String with second highest count: " + secondHighest.getKey() + " with count " + secondHighest.getValue());
        } else {
            System.out.println("There is no second-highest count.");
        }
    }
}
