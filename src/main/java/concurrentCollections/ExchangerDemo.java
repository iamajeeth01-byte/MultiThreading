package concurrentCollections;

import java.util.concurrent.Exchanger;
import java.util.concurrent.TimeoutException;


/*
* Based on the Java documentation for Exchanger:
* https://docs.oracle.com/en/java/javase/11/docs/api/java.base/java/util/concurrent/Exchanger.html
* */
public class ExchangerDemo {
    public static void main(String[] args) {
        System.out.println("ExchangerDemo main method executed");

        Exchanger<Integer> exchanger = new Exchanger<>();

        Thread thread1 = new Thread(new DataLoader(exchanger));
        Thread thread2 = new Thread(new DataTransporter(exchanger));

        thread1.start();
        thread2.start();

    }
}

class DataLoader extends Thread {
    private final Exchanger<Integer> exchanger;

    public DataLoader(Exchanger<Integer> exchanger) {
        this.exchanger = exchanger;
    }

    @Override
    public void run() {
        try {
            Integer data = 1;
            System.out.println("DataLoader: Sending data: " + data);
            Integer receivedData = exchanger.exchange(data, 6000, java.util.concurrent.TimeUnit.MILLISECONDS);
            System.out.println("DataLoader: Received data: " + receivedData);
        } catch (InterruptedException | TimeoutException e) {
            throw new RuntimeException(e);
        }
    }
}

class DataTransporter extends Thread {
    private final Exchanger<Integer> exchanger;

    public DataTransporter(Exchanger<Integer> exchanger) {
        this.exchanger = exchanger;
    }

    @Override
    public void run() {
        try {
            Thread.sleep(5000);
            Integer data = null;
            System.out.println("DataTransporter: Sending data: " + data);
            Integer receivedData = exchanger.exchange(data);
            Thread.sleep(1000);
            System.out.println("DataTransporter: Received data: " + receivedData);
            Thread.sleep(5000);
            System.out.println("DataTransporter: Transported data: " + receivedData);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
