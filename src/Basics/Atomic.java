package Basics;

import java.util.concurrent.atomic.AtomicInteger;

/**
 * Thread synchronization using atomic variables
 * We use atomic variables whenever we need synchronization with non locking based mechanism (faster) as it used CAS (compare and swap)
 * Provides Atomicity & Visibility Control
 */
public class Atomic {
    static class SharedResource {
        private AtomicInteger counter = new AtomicInteger(0);

        public int getCounter() {
            return counter.get();
        }

        public void increment() {
            counter.incrementAndGet();
        }
    }

    public static void main(String[] args) {
        SharedResource obj = new SharedResource();

        Thread thread1 = new Thread(() -> {
            for (int i = 0; i < 500000; i++) {
                obj.increment();
            }
            System.out.println("THREAD 1 COMPLETED");
        }, "THREAD 1");

        Thread thread2 = new Thread(() -> {
            for (int i = 0; i < 500000; i++) {
                obj.increment();
            }
            System.out.println("THREAD 2 COMPLETED");
        }, "THREAD 2");

        thread1.start();
        thread2.start();
        try {
            thread1.join();
            thread2.join();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        System.out.println(obj.getCounter());
    }
}
