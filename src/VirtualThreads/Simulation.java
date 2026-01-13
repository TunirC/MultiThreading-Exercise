package VirtualThreads;

import java.util.ArrayList;
import java.util.List;
import java.lang.*;

public class Simulation {
    public static void main(String[] args) {
        int threadCount = 1_000_000;
        List<Thread> threadList = new ArrayList<>();

        Runnable objRunnable = () -> {
            // Simulating external API fetch call
            try {
                System.out.println("-- "+Thread.currentThread().getName()+ " started fetching response --");
                Thread.sleep(5000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            //System.out.println("DATA FETCHED from API!");
        };

        // Platform Thread simulation
        for (int i = 0; i < threadCount; i++) {
            Thread thread = new Thread(objRunnable);
            // CPU Capacity and memory
            // Platform threads typically have a large thread stack and other responses
            thread.setDaemon(true);
            thread.setName("PLATFORM THREAD "+i);
            thread.start();
            threadList.add(thread);
        }

        /* Virtual Thread simulation
        for (int i = 0; i < threadCount; i++) {
            Thread thread = Thread.ofVirtual().name("VIRTUAL THREAD "+i).unstarted(objRunnable);
            threadList.add(thread);
            thread.start();

        }*/

        try {
            for (Thread thread : threadList) {
                thread.join();
                System.out.println(thread.getName()+" COMPLETED");
            }
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

    }
}
