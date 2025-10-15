package executorService;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class SingleThreadExecutorDemo {

    public static void main(String[] args) throws InterruptedException {

        System.out.println("Main Thread Start...");
        ExecutorService singleThreadExecutor = Executors.newSingleThreadExecutor();

        for (int i = 0; i < 10; i++) {
            singleThreadExecutor.execute(new Task(i));
        }

        System.out.println("Main Thread End...");
//        singleThreadExecutor.shutdown();
    }
}

class Task implements Runnable {

    private final int taskId;
    public Task(int taskId) {
        this.taskId = taskId;
    }

    /**
     * When an object implementing interface {@code Runnable} is used
     * to create a thread, starting the thread causes the object's
     * {@code run} method to be called in that separately executing
     * thread.
     * <p>
     * The general contract of the method {@code run} is that it may
     * take any action whatsoever.
     *
     * @see Thread#run()
     */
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
