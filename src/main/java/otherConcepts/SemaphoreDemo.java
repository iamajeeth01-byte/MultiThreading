package otherConcepts;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;

public class SemaphoreDemo {
    public static void main(String[] args) {
        final int DOCUMENT_PARTITION = 15;

        ExecutorService executorService = Executors.newFixedThreadPool(DOCUMENT_PARTITION);
        //api simulation
        for (int i = 0; i < DOCUMENT_PARTITION; i++) {
            executorService.execute(ExternalService.INSTANCE::extract);
        }

        ScheduledExecutorService probeSchedulerService = Executors.newScheduledThreadPool(1, r -> {
            Thread probe = new Thread(r);
            probe.setName("executor-service-monitor");
            probe.setPriority(10);
            probe.setDaemon(true);

            return probe;
        });

        probeSchedulerService.scheduleWithFixedDelay(() -> {
            try {
                executorService.shutdown();
                if (!executorService.awaitTermination(2, TimeUnit.SECONDS)) {
                    System.out.println("Tasks are still processing, kindly check after sometime ...");
                } else {
                    System.out.println("All Tasks are executed Successfully !!");
                }

            } catch (InterruptedException e) {
                executorService.shutdown();
                throw new RuntimeException(e);
            }
        }, 1, 2, TimeUnit.SECONDS);

    }

}

enum ExternalService {
    INSTANCE,
    CONTAINER;

    private final Semaphore semaphore = new Semaphore(3);

    public void extract() {
        try {
            semaphore.acquire();
            //simulate extraction time
            Thread.sleep(2000);
            System.out.println("Document Data Extracted ... ");

        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        } finally {
            semaphore.release();
        }
    }
}
