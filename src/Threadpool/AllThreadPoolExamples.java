package Threadpool;

import java.util.concurrent.*;

public class AllThreadPoolExamples {
    public void createNewThreadPool() {

        System.out.println("Total CPU Cores: "+Runtime.getRuntime().availableProcessors());

        // SINGLE THREAD POOL
        ExecutorService singleThreadExecutor = Executors.newSingleThreadExecutor();
        System.out.println("\nINITIATING SINGLE THREAD POOL EXECUTOR -- ");
        for (int i = 0; i <= 10; i++) {
            int temp = i;
            singleThreadExecutor.execute(() -> {
                System.out.println("THREAD: "+Thread.currentThread().getName()+" - temp: "+temp);
            });
        }
        singleThreadExecutor.shutdown();

        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        // FIXED THREAD POOL
        ExecutorService fixedThreadExecutor = Executors.newFixedThreadPool(4);
        System.out.println("\nINITIATING FIXED THREAD POOL EXECUTOR -- ");
        for (int i = 0; i <= 10; i++) {
            int temp = i;
            fixedThreadExecutor.execute(() -> {
                System.out.println("THREAD: "+Thread.currentThread().getName()+" - temp: "+temp);
            });
        }
        fixedThreadExecutor.shutdown();

        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        // CACHED THREAD POOL
        ExecutorService cachedThreadExecutor = Executors.newCachedThreadPool();
        System.out.println("\nINITIATING CACHED THREAD POOL EXECUTOR -- ");
        for (int i = 0; i <= 10; i++) {
            int temp = i;
            cachedThreadExecutor.execute(() -> {
                System.out.println("THREAD: "+Thread.currentThread().getName()+" - temp: "+temp);
            });
        }
        cachedThreadExecutor.shutdown();

        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        //SCHEDULED THREAD POOL
        ScheduledExecutorService scheduledThreadExecutor = Executors.newScheduledThreadPool(2);
        System.out.println("\nINITIATING SCHEDULED THREAD POOL EXECUTOR -- ");
        for (int i = 0; i <= 10; i++) {
            int temp = i;
            scheduledThreadExecutor.schedule(() -> {
                System.out.println("THREAD: "+Thread.currentThread().getName()+" - temp: "+temp);
            }, 2, TimeUnit.SECONDS);
        }
        scheduledThreadExecutor.shutdown();

        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }


        /*
           Executor service is easy to use and provides an abstract layer but thread pool executor
           provides greater flexibility and customization option
        */
        // CUSTOM THREAD POOL EXECUTOR
        ExecutorService customThreadpoolExecutor = new ThreadPoolExecutor(
                2,
                5,
                1,
                TimeUnit.SECONDS,
                new LinkedBlockingQueue<Runnable>(2));
        System.out.println("\nINITIATING CUSTOM THREAD POOL EXECUTOR -- ");
        for (int i = 0; i <= 10; i++) {
            int temp = i;
            customThreadpoolExecutor.execute(() -> {
                System.out.println("THREAD: "+Thread.currentThread().getName()+" - temp: "+temp);
            });
        }
        customThreadpoolExecutor.shutdown();
    }

    public static void main(String[] args) {
        AllThreadPoolExamples obj = new AllThreadPoolExamples();
        obj.createNewThreadPool();


    }
}
