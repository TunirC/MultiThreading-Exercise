package Basics;

public class RunnerClass {
    public static void main(String[] args) {
        CreationViaThreadClass thread1 = new CreationViaThreadClass();
        //Thread thread1 = new Thread(obj, "THREAD 1");
        thread1.start();

        CreationViaRunnable runObj = new CreationViaRunnable();
        Thread thread2 = new Thread(runObj, "THREAD 2");
        thread2.start();
    }
}
