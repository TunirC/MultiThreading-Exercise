package Exercises;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

public class PrintOddEvenInSequence {
    int counter = 0;
    public void print() {

        new Thread(() -> {
            while (counter <= 10) {
                synchronized (this) {

                    notifyAll();
                    if (counter % 2 == 0)
                        System.out.println(Thread.currentThread().getName()+" prints "+counter);
                    counter++;
                    try {
                        wait();
                        Thread.sleep(500);
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                }

            }
        }, "EVEN THREAD").start();
        StringBuilder s = new StringBuilder();
        s.append(new char[]{'1', '4', '5'});

        StringBuilder r = new StringBuilder();
        r.append(s);
        System.out.println(r.toString());
        char[] aa = s.toString().toCharArray();
        s.append(aa);

        System.out.println(s.toString());

        new Thread(() -> {
            while (counter <= 10) {
                synchronized (this) {
                    notifyAll();
                    if (counter % 2 != 0)
                        System.out.println(Thread.currentThread().getName() + " prints " + counter);
                    counter++;
                    try {
                        wait();
                        Thread.sleep(500);
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                }
            }
        }, "ODD THREAD").start();

    }

    public static void main(String[] args) {
        PrintOddEvenInSequence obj = new PrintOddEvenInSequence();
        obj.print();
    }
}
