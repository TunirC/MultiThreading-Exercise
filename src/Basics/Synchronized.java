package Basics;

/**
 * Thread synchronization using synchronized method (lock based and provides mutual exclusion).
 * Provides Atomicity, Visibility Control and Mutual Exclusion
 */
public class Synchronized {
    static class SharedCounter {
        private int counter = 0;

        public int getCounter() {
            return counter;
        }

        public synchronized void increment() {
            counter++;

        }
    }

    public static void main(String[] args) {
        SharedCounter obj = new SharedCounter();

        new Thread(() -> {
            for (int i = 0; i < 100000; i++) {
                obj.increment();
            }
            System.out.println("THREAD 1 COMPLETED");
        }, "THREAD 1").start();

        new Thread(() -> {
            for (int i = 0; i < 100000; i++) {
                obj.increment();
            }
            System.out.println("THREAD 2 COMPLETED");
        }, "THREAD 2").start();

        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        System.out.println(obj.getCounter());
    }
}
