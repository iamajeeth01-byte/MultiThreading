package concurrentCollections;

import java.util.concurrent.BrokenBarrierException;
import java.util.concurrent.CyclicBarrier;

import static concurrentCollections.CyclicBarrierDemo.codeDevelopmentComplete;
import static concurrentCollections.CyclicBarrierDemo.testExecutionComplete;

public class CyclicBarrierDemo {

    static int numberOfDevelopers = 5;
    static int numberOfTesters = 2;

    static CyclicBarrier codeDevelopmentComplete = new CyclicBarrier(numberOfDevelopers, CyclicBarrierDemo::initiateTestExecution);
    static CyclicBarrier testExecutionComplete = new CyclicBarrier(numberOfTesters, 
            () -> System.out.println("All Test Execution Passed, Deploying to Production..."));

    public static void main(String[] args) throws InterruptedException {
        initiateDevelopment();
        System.out.println("All Developers are working on their tasks...");
    }

    private static void initiateDevelopment() {
        for (int i = 1; i <= numberOfDevelopers; i++) {
            new Thread(new Development(i)).start();
        }
    }

    private static void initiateTestExecution() {
        for (int i = 1; i <= numberOfTesters; i++) {
            new Thread(new TestExecution(i)).start();
        }
    }
}


class Development implements Runnable {
    private final int ticketId;

    public Development(int ticketId) {
        this.ticketId = ticketId;
    }

    @Override
    public void run() {
        try {
            Thread.sleep(500);
            System.out.println("Developer " + ticketId +" completed Bug: " + ticketId);
            codeDevelopmentComplete.await();
        } catch (InterruptedException | BrokenBarrierException e) {
            throw new RuntimeException(e);
        }
    }

}

class TestExecution implements Runnable {
    private final int ticketId;

    public TestExecution(int ticketId) {
        this.ticketId = ticketId;
    }

    @Override
    public void run() {
        try {
            Thread.sleep(500);
            System.out.println("Tester " + ticketId + " completed Testing execution for Bug: " + ticketId);
            testExecutionComplete.await();
        } catch (InterruptedException | BrokenBarrierException e) {
            throw new RuntimeException(e);
        }
    }

}