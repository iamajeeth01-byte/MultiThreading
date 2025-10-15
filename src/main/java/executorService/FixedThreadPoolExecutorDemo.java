package executorService;

import java.time.Instant;
import java.util.Date;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class FixedThreadPoolExecutorDemo {

    public static void main(String[] args) throws InterruptedException {
        ExecutorService executorService = Executors.newFixedThreadPool(10);

        System.out.println("Main Thread Start...");
        for (int i = 0; i < 20; i++) {
            executorService.execute(new Worker(i));
        }

        System.out.println("All tasks submitted... "+ Date.from(Instant.ofEpochSecond(System.currentTimeMillis())));
        System.out.println("Main Thread End...");
    }

}

class Worker implements Runnable {
    private final int taskId;
    public Worker(int taskId) {
        this.taskId = taskId;
    }

    @Override
    public void run() {
        try {
            System.out.println("TaskId " + taskId + " is being executed: " + Thread.currentThread().getName());
            Thread.sleep(500);
        } catch (InterruptedException ie) {
            throw new RuntimeException(ie);
        }
    }
}
