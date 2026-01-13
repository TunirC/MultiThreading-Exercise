package ThreadUnsafeCollections;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class HashMapSimulation {
    // Simulating hashmap not being thread safe
    public static void main(String[] args) {
        Map<Integer, Integer> map= new HashMap<>();
        int limit = 1000;
        Runnable runnable = () -> {
            for (int i = 0; i < limit; i++) {
                map.put(i, i);
            }
        };

        Thread thread1 = new Thread(runnable, "THREAD 1");
        Thread thread2 = new Thread(runnable, "THREAD 2");

        thread1.start();
        thread2.start();

        try {
            thread1.join();
            thread2.join();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        System.out.println("Expected size: " + limit);
        System.out.println("Actual size:   " + map.size());

        if (map.size() != limit) {
            System.err.println("Data lost! HashMap is not thread-safe.");
        } else {
            System.out.println("Data matching!");
        }
    }
}
