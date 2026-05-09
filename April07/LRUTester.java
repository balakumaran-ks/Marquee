import java.util.*;

public class LRUTester {
    static class RefLRU extends LinkedHashMap<Integer, Integer> {
        int capacity;

        RefLRU(int cap) {
            super(cap, 0.75f, true);
            this.capacity = cap;
        }

        protected boolean removeEldestEntry(Map.Entry<Integer, Integer> eldest) {
            return size() > capacity;
        }
    }

    public static void main(String[] args) {
        int capacity = 10;
        Random random = new Random();
        boolean allPassed = true;

        for (int test = 0; test < 100; test++) {
            LRUCache cache = new LRUCache(capacity);
            RefLRU ref = new RefLRU(capacity);

            for (int i = 0; i < 1000; i++) {
                int op = random.nextInt(2); // 0: put, 1: get
                int key = random.nextInt(20); // keys 0-19

                if (op == 0) {
                    int val = random.nextInt(100);
                    cache.put(key, val);
                    ref.put(key, val);
                } else {
                    int res1 = cache.get(key);
                    Integer res2 = ref.get(key);
                    int expected = (res2 == null) ? -1 : res2;
                    if (res1 != expected) {
                        System.out.println("Test " + test + " failed at operation " + i + ": key=" + key + ", got "
                                + res1 + ", expected " + expected);
                        allPassed = false;
                        break;
                    }
                }
            }
            if (!allPassed)
                break;
        }

        if (allPassed) {
            System.out.println("All tests passed!");
        } else {
            System.out.println("Some tests failed.");
        }
    }
}
