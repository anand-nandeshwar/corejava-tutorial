package programs.algorithm;

import java.util.HashMap;
import java.util.Map;

/**
 * Implement LRU Cache using LinkedHashMap
 */
public class LRUImplementation {

    public static void main(String[] args) {

        lruCacheImplementation();

    }

    public static void lruCacheImplementation() {
        Map<Integer, String> lruCache = new HashMap<>(3);

        lruCache.put(1, "One");
        lruCache.put(2, "Two");
        lruCache.put(3, "Three");

        System.out.println("Initial Cache: " + lruCache);

        // Access some elements
        lruCache.get(1);
        lruCache.get(2);

        // Add a new element, which should evict the least recently used (key 3)
        lruCache.put(4, "Four");

        System.out.println("Cache after adding key 4: " + lruCache);
    }
}
