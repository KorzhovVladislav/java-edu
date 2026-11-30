package pro.korgo.education.java.day_11_14;

import java.util.LinkedHashMap;
import java.util.Map;

public class CollectionsTest {
    private static class LruCache<K, V> extends LinkedHashMap<K, V> {

        private final int capacity;

        LruCache(int capacity) {
            super(capacity, 0.75f, true);
            this.capacity = capacity;
        }

        protected boolean removeEldestEntry(Map.Entry<K, V> eldest) {
            return size() > this.capacity;
        }
    }

    static void main() {
        LruCache<String, String> cache = new  LruCache<>(3);
        cache.put("1", "11");
        cache.put("2", "22");
        cache.put("3", "33");
        System.out.println(cache);
        cache.put("4", "44");
        System.out.println(cache);
        cache.get("2");
        cache.put("5", "55");
        System.out.println(cache);
    }
}
