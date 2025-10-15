package executorService;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class CachedThreadPoolDemo {

    public static void main(String[] args) {
        ExecutorService executorService = Executors.newCachedThreadPool();

        System.out.println("Main Thread Start...");
        for (int i = 0; i < 200; i++) {
            executorService.execute(new Worker(i));
        }

        System.out.println("All tasks submitted...");
        System.out.println("Main Thread End...");
    }

}


class LoggerRunnable implements Runnable {
    private final int taskId;
    public LoggerRunnable(int taskId) {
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
