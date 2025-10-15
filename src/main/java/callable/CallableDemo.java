package callable;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class CallableDemo {
    public static void main(String[] args) throws ExecutionException, InterruptedException {

        ExecutorService executorService = Executors.newFixedThreadPool(2);

        Future<Integer> result = executorService.submit(new TaskOne());

        if (result.isDone()) {
            System.out.println("result: "+ result.get());
        } else {
            System.out.println("Task is still in progress...");
        }

        System.out.println("Main Thread Completed...");

    }
}

class TaskOne implements Callable<Integer> {
    /**
     * Computes a result, or throws an exception if unable to do so.
     *
     * @return computed result
     * @throws Exception if unable to compute a result
     */
    @Override
    public Integer call() throws Exception {
        Thread.sleep(5000, 0);
        System.out.println("Task One completed...");
        return 123;
    }
}
