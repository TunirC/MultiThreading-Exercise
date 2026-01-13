package Basics;

/**
 * ThreadLocal and InheritableThreadLocal
 * */
public class ThreadLocalExample {
    public static void main(String[] args) {
        ThreadLocal<Long> userIdLocal = new ThreadLocal<>();
        InheritableThreadLocal<String> userGender = new InheritableThreadLocal<>();
        Long userId1 = 20001L;
        Long userId2 = 20051L;

        Thread userThread1 = new Thread(() -> {
            userIdLocal.set(userId1);
            System.out.println("THREAD 1 user id: "+userIdLocal.get());
            userGender.set("MALE");
            System.out.println("THREAD 1 user gender: "+userGender.get());

            try {
                Thread.sleep(10000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            Thread childThread = new Thread(() -> {
                System.out.println("THREAD 1 CHILD | user id: "+userIdLocal.get());
                System.out.println("THREAD 1 CHILD | user gender: "+userGender.get());
            });

            childThread.start();
            userIdLocal.remove();
        }, "USER THREAD 1");

        Thread userThread2 = new Thread(() -> {
            userIdLocal.set(userId2);
            System.out.println("THREAD 2 user id: "+userIdLocal.get());
            userIdLocal.remove();
        }, "USER THREAD 2");

        userThread1.start();
        userThread2.start();
    }
}

