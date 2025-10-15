package locks;

import java.util.LinkedList;
import java.util.Queue;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class ConditionalLock {

    private static final int MAX_QUEUE_CAPACITY = 5;
    private static final Queue<Integer> MESSAGE_QUEUE = new LinkedList<>();
    private static final Lock LOCK = new ReentrantLock();
    private static final Condition CONSUMER_S_CONDITION = LOCK.newCondition();
    private static final Condition PRODUCERS_S_CONDITION = LOCK.newCondition();


    private static void produce(int code) {
        try {
            LOCK.lock();

            while (MESSAGE_QUEUE.size() == MAX_QUEUE_CAPACITY) {
                PRODUCERS_S_CONDITION.await();
                System.out.println("Producer in Waiting state");
            }

            MESSAGE_QUEUE.offer(code);
            System.out.println("Message Produced >> "+ code);
            CONSUMER_S_CONDITION.signal();
        } catch (InterruptedException ie) {
            throw new RuntimeException(ie);
        } finally {
            LOCK.unlock();
        }
    }


    private static void consume() {
        try {
            LOCK.lock();

            if (MESSAGE_QUEUE.isEmpty()) {
                CONSUMER_S_CONDITION.await();
                System.out.println("Consumer in Waiting state");
            }

            System.out.println("Message Consumed << "+ MESSAGE_QUEUE.poll());
            PRODUCERS_S_CONDITION.signal();

        } catch (InterruptedException ie) {
            throw new RuntimeException(ie);
        } finally {
            LOCK.unlock();
        }
    }

    public static void main(String[] args) {
        Thread producerThread = new Thread(() -> {
            for (int i = 0; i < 10; i++) {
                ConditionalLock.produce(i);
                try {
                    Thread.sleep(500);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        });

        Thread consumerThread = new Thread(() -> {
            for (int i = 0; i < 10; i++) {
                ConditionalLock.consume();
                try {
                    Thread.sleep(2000);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        });

        producerThread.start();
        consumerThread.start();
    }

}
