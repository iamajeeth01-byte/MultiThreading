package concurrentCollections;

import java.util.concurrent.ConcurrentHashMap;

public class ConcurrentHashMapDemo {

    public static ConcurrentHashMap<Integer, String> cache = new ConcurrentHashMap<>();

    public static void main(String[] args) {

        for (int numberOfThread = 0; numberOfThread < 5; numberOfThread++) {


            new Thread(() -> {
                for (int numberOfApiCall = 0; numberOfApiCall < 3; numberOfApiCall++) {
                    getFromCache(numberOfApiCall);
                }
            }).start();

        }

        Thread user1 = new Thread(() -> {
            for (int i = 0; i < 3; i++) {
                String value = getFromCache(i);
                System.out.println("User 1 by threadValue from cache: " + value);
            }
        });

        Thread user2 = new Thread(() -> {
            for (int i = 0; i < 3; i++) {
                String value = addToCache(i);
                System.out.println("User 2 by threadValue from cache: " + value);
            }
        });

        user1.setName("User 1 Thread");
        user2.setName("User 2 Thread");

        user1.start();
        user2.start();

    }

    private static String addToCache(int key) {
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        cache.put(key, "New Value for " + key);
        String cachedValue = cache.get(key);
        System.out.println("key: " + key + ", cachedValue: " + cachedValue + ", Thread: " + Thread.currentThread().getName());
        return cachedValue;
    }

    private static String getFromCache(int key) {
        cache.computeIfAbsent(key, v -> {
            try {
                System.out.println("Computing value for key: " + v + " by Thread: " + Thread.currentThread().getName());
                Thread.sleep(500);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            return "Value for " + v;
        });

        String cachedValue = cache.get(key);
        System.out.println("key: " + key + ", cachedValue: " + cachedValue + ", Thread: " + Thread.currentThread().getName());
        return cachedValue;
    }
}
