package concurrentCollections;

import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;

public class CopyOnWriteArrayListDemo {

    public static void main(String[] args) {
        List<String> parkingLots = new CopyOnWriteArrayList<>(
                Arrays.asList(new String[10])
        );
        Set<String> lotStatus = new HashSet<>();

        System.out.println(parkingLots);

        Thread lane1 = new Thread(new Car(parkingLots, lotStatus));
        Thread lane2 = new Thread(new Car(parkingLots, lotStatus));
        Thread lane3 = new Thread(new Car(parkingLots, lotStatus));
        Thread security = new Thread(new SecurityGuard(parkingLots));

        lane1.start();
        lane2.start();
        lane3.start();
        security.start();
    }

}

class SecurityGuard implements Runnable {

    private final List<String> parkingLots;

    public SecurityGuard(List<String> parkingLots) {
        this.parkingLots = parkingLots;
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
        while (parkingLots.contains(null)) {
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            System.out.println("Lot status: " + parkingLots);
        }
    }
}

class Car implements Runnable {

    private final List<String> parkingLots;
    private final Random random;
    private final Set<String> lotStatus;

    public Car(List<String> parkingLots, Set<String> lotStatus) {
        this.parkingLots = parkingLots;
        this.lotStatus = lotStatus;
        this.random = new Random();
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

        while (parkingLots.contains(null)) {
            String carNumber = "car-" + random.nextInt(100);
            if (!lotStatus.contains(carNumber)) {
                try {
                    Thread.sleep(700); // Simulate time taken to park
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
                int lot = random.nextInt(10);
                parkingLots.set(lot, carNumber);
                lotStatus.add(carNumber);
                System.out.println("Car " + carNumber + " parked at lot " + lot);
            }
        }

    }
}