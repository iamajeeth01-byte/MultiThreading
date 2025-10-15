package locks;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class ReEntrantLock {

    private static int SHARED_DATA;
    private static final Lock RE_ENTRANT_LOCK = new ReentrantLock();

    public static void main(String[] args) {
        new Thread(() -> {
            for (int i = 0; i < 5; i++) {
                increment();
            }
        }).start();
    }


    public static void increment() {
        RE_ENTRANT_LOCK.lock();
        try {
            SHARED_DATA++;
            System.out.println(Thread.currentThread().getName() + " writes " + SHARED_DATA);
            decrement();
        } finally {
            RE_ENTRANT_LOCK.unlock();
        }
    }

    private static void decrement() {
        RE_ENTRANT_LOCK.lock();
        try {
            SHARED_DATA--;
            System.out.println(Thread.currentThread().getName() + " writes " + SHARED_DATA);
        } finally {
            RE_ENTRANT_LOCK.unlock();
        }
    }


}
