package java.singleton;
public class Test {
    public static void main(String[] args) throws InterruptedException {

        Runnable task = () -> {
            Singleton instance = Singleton.getInstance();
            System.out.println(
                Thread.currentThread().getName() + " -> " + instance
            );
        };

        Thread t1 = new Thread(task, "Thread-1");
        Thread t2 = new Thread(task, "Thread-2");
        Thread t3 = new Thread(task, "Thread-3");

        t1.start();
        t2.start();
        t3.start();

        t1.join();
        t2.join();
        t3.join();
    }
}


