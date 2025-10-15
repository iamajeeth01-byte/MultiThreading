package synchornisation;

import java.util.ArrayList;
import java.util.List;

/*
 * Simple Producer and Consumer
 * FIFO - QUEUE
* */
public class ProducerAndConsumer {

    public static void main(String[] args) {
        Worker worker = new Worker(0, 5);

        Thread producerThread = new Thread(() -> {
            try {
                worker.produce();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        });

        Thread consumerThread = new Thread(() -> {
            try {
                worker.consume();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        });

        producerThread.start();
        consumerThread.start();
    }

}


class Worker {
    private int sequence = 0;
    private final Integer MIN;
    private final Integer MAX;
    private final List<Integer> sharedBuffer;
    private final Object lock = new Object();

    public Worker(Integer MIN, Integer MAX) {
        this.MIN = MIN;
        this.MAX = MAX;
        this.sharedBuffer = new ArrayList<>();
    }

    public void produce() throws InterruptedException {
        synchronized (lock) {
            while (true) {
                if (sharedBuffer.size() == MAX) {
                    System.out.println("Buffer is full, producer is waiting for the consumer to consume");
                    lock.wait();
                } else {
                    System.out.println("Produced: " + sequence);
                    sharedBuffer.add(sequence++);
                    lock.notify();
                }
                Thread.sleep(500);
            }
        }
    }


    public void consume() throws InterruptedException {
        synchronized (lock) {
            while (true) {
                if (sharedBuffer.size() == MIN) {
                    System.out.println("Buffer is empty, consumer is waiting for the producer to produce");
                    lock.wait();
                } else {
                    System.out.println("Consumed: " + sharedBuffer.get(0) + " | Remaining Buffer: " + (sharedBuffer.size() - 1));
                    sharedBuffer.remove(0);
                    lock.notify();
                }
                Thread.sleep(500);
            }
        }
    }

}