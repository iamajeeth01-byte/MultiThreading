package concurrentCollections;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;

public class BlockingQueueDemo {
    static BlockingQueue<Integer> blockingQueue = new ArrayBlockingQueue<>(10);

    public static void main(String[] args) {

        Thread producer = new Thread(() -> {
            try {
                for (int i = 0; i < 20; i++) {
                    blockingQueue.put(i);
                    blockingQueue.stream().iterator().forEachRemaining(item -> System.out.print(item + " "));
                    Thread.sleep(1000); // Simulate time taken to produce an item
                    System.out.println("Produced: " + i);
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        Thread consumerOne = new Thread(() -> {
            try {

                do {
                    int message = blockingQueue.take();
                    Thread.sleep(3000);
                    blockingQueue.stream().peek(value -> System.out.print(value + " ")).forEach(value -> {
                    });
                    System.out.println("Consumer One Processes: " + message);
                } while (!blockingQueue.isEmpty());
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        });


        Thread consumerTwo = new Thread(() -> {
            try {
                do {
                    int message = blockingQueue.take();
                    Thread.sleep(3000);
                    blockingQueue.stream().peek(value -> System.out.print(value + " ")).forEach(value -> {
                    });
                    System.out.println("Consumer Two Processes: " + message);
                } while (!blockingQueue.isEmpty());
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        });

        producer.start();
        consumerOne.start();
        consumerTwo.start();

        try {
            producer.join();
            consumerOne.join(); // Ensure consumerOne finishes processing in other way wait for producer thread to finish
            consumerTwo.join(); // Ensure consumerTwo finishes processing in other way wait for producer & consumerTwo thread to finish
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        System.out.println("Processing complete.");

    }
}
