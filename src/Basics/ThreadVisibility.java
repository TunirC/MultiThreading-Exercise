package Basics;

/**
 * Thread visibility problem : solved via volatile
 * Provides visibility and ordering
 */
public class ThreadVisibility {
    public static volatile int counter;

    public void setCounter(int value) {
        counter = value;
    }

    public int getCounter() {return counter;}

    public static void main(String[] args) {
        ThreadVisibility obj = new ThreadVisibility();
        new Thread(() -> {
            System.out.println("THREAD1 STARTED");

            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            obj.setCounter(1);
            System.out.println("THREAD1 | counter: " + obj.getCounter());
            System.out.println("THREAD1 ENDED");
        }, "THREAD 1").start();

        new Thread(() -> {
            System.out.println("THREAD2 STARTED");
            while (obj.getCounter() == 0) {

            }
            System.out.println("THREAD2 | counter: " + obj.getCounter());
            System.out.println("THREAD2 ENDED");
        }, "THREAD 2").start();
    }
}
