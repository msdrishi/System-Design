/**
 * Thread-Safe Singleton Pattern
 */

class ThreadSafeSingleton {
    private static volatile ThreadSafeSingleton instance;

    private ThreadSafeSingleton() {
    }

    public static ThreadSafeSingleton getInstance() {
        if (instance == null) {
            synchronized (ThreadSafeSingleton.class) {
                if (instance == null) { // Double-check
                    instance = new ThreadSafeSingleton();
                }
            }
        }
        return instance;
    }

    public void doSomething() {
        System.out.println("Thread-safe singleton operation from: " +
                Thread.currentThread().getName());
    }
}

public class ThreadSafeSingletonPattern {
    public static void main(String[] args) {
        // Test with multiple threads
        for (int i = 0; i < 5; i++) {
            new Thread(() -> {
                ThreadSafeSingleton singleton = ThreadSafeSingleton.getInstance();
                singleton.doSomething();
                System.out.println("Instance hash: " + singleton.hashCode());
            }, "Thread-" + i).start();
        }

        // Wait for threads to complete
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}