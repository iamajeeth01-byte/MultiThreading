package executorService;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/*
* ScheduledExecutorService uses DelayedWorkQueue to hold the tasks
* which is a priority queue based on time.
* */
public class ScheduledThreadPoolDemo {
    public static void main(String[] args) throws InterruptedException {
        ScheduledExecutorService executorService = Executors.newScheduledThreadPool(1);

        executorService.scheduleAtFixedRate(new ScheduledWorker(), 1000, 500, TimeUnit.MILLISECONDS);
//        executorService.scheduleWithFixedDelay(new ScheduledWorker(), 1000, 500, TimeUnit.MILLISECONDS);

        System.out.println("All tasks submitted...");
        System.out.println("Main Thread End...");

        try {
            if (!executorService.awaitTermination(4000, TimeUnit.MILLISECONDS)) {
                executorService.shutdownNow();
            }
        } catch (InterruptedException ie) {
            executorService.shutdown();
            Thread.currentThread().interrupt();
        }
    }
}

/*
* ScheduledExecutorService
* 1. schedule(Runnable command, long delay, TimeUnit unit)
* 2. scheduleAtFixedRate(Runnable command, long initialDelay, long period, TimeUnit unit) ?
* 3. scheduleWithFixedDelay(Runnable command, long initialDelay, long delay, TimeUnit unit) ?
* */
class ScheduledWorker implements Runnable {

    public ScheduledWorker() {
    }

    @Override
    public void run() {
        try {
            System.out.println("Task is being executed: " + Thread.currentThread().getName());
            Thread.sleep(1000);
        } catch (InterruptedException ie) {
            throw new RuntimeException(ie);
        }
    }
}
