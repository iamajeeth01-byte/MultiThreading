package otherConcepts;

import java.lang.management.ManagementFactory;
import java.lang.management.ThreadMXBean;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class DeadLockDemo {


    public static void main(String[] args) {

        Lock LOCK_A = new ReentrantLock(true);
        Lock LOCK_B = new ReentrantLock(true);

        System.out.println("Main Thread ...");

        new Thread(() -> new WorkerOne(LOCK_A, LOCK_B).run()).start();
        new Thread(() -> new WorkerTwo(LOCK_A, LOCK_B).run()).start();


        Thread deadLockDetectorProbe = new Thread(() -> {
            ThreadMXBean threadMXBean = ManagementFactory.getThreadMXBean();
           while (true) {

                long[] threadIds = threadMXBean.findDeadlockedThreads();

                if (null != threadIds) {
                    System.out.println("Dead Lock Detected !!");
                    for (long threadId : threadIds) {
                        System.out.println("Thread Id: " + threadId + " info: " + threadMXBean.getThreadInfo(threadId));
                    }
                    System.out.println("Stop Probing..");
                    break;
                }

               sleep();
           }
        });

        deadLockDetectorProbe.start();
    }

    private static void sleep() {
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

}

class WorkerOne implements Runnable {

    private final Lock LOCK_A;
    private final Lock LOCK_B;

    WorkerOne(Lock lockA, Lock lockB) {
        this.LOCK_A = lockA;
        this.LOCK_B = lockB;
    }

    /**
     *
     */
    @Override
    public void run() {
        System.out.println("Worker One ...");

        this.LOCK_A.lock();
        System.out.println("Worker One got Lock A");

        try {
            Thread.sleep(300);
            this.LOCK_B.lock();
            System.out.println("Worker One got Lock B");
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        } finally {
            this.LOCK_A.unlock();
            this.LOCK_B.unlock();
        }

    }
}



class WorkerTwo implements Runnable {

    private final Lock LOCK_A;
    private final Lock LOCK_B;

    WorkerTwo(Lock lockA, Lock lockB) {
        this.LOCK_A = lockA;
        this.LOCK_B = lockB;
    }

    /**
     *
     */
    @Override
    public void run() {
        System.out.println("Worker Two ...");

        this.LOCK_B.lock();
        System.out.println("Worker Two got Lock B");

        try {
            Thread.sleep(300);
            this.LOCK_A.lock();
            System.out.println("Worker Two got Lock A");
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        } finally {
            this.LOCK_A.unlock();
            this.LOCK_B.unlock();
        }

    }
}
