package concurrentCollections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class SynchronisedCollection {
    public static void main(String[] args) {
        List<Integer> list = Collections.synchronizedList(new ArrayList<>(10));

        Thread threadOne = new Thread(() -> {
            for (int i = 0; i < 1000; i++) {
                list.add(i);
            }
        });

        Thread threadTwo = new Thread(() -> {
            for (int i = 0; i < 1000; i++) {
                list.add(i);
            }
        });

        threadOne.start();
        threadTwo.start();

        try {
            threadOne.join();
            threadTwo.join();
            System.out.println("List size: " + list.size());
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
