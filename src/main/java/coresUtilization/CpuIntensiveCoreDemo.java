package coresUtilization;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class CpuIntensiveCoreDemo {

    public static void main(String[] args) {
        int cores = Runtime.getRuntime().availableProcessors();
        System.out.println("Number of available cores: " + cores);
        ExecutorService executorService = Executors.newFixedThreadPool(cores);

        for (int i = 0; i < 50; i++) {
            executorService.execute(new CpuIntensiveTask());
        }
    }

}

class CpuIntensiveTask implements Runnable {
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

        System.out.println("Cpu Intensive task is being executed: " + Thread.currentThread().getName());

    }
}
