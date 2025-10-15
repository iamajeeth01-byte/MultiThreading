package concurrentCollections;

import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class CountDownLatchDemo {

    public static void main(String[] args) {
        List<String> playList = List.of("I am the Danger", "Disco", "Vikram Title Track", "Dark Knight", "Doctor Theme", "The Perseverance");
        CountDownLatch countDownLatch = new CountDownLatch(playList.size());


        ExecutorService executorService = Executors.newFixedThreadPool(5);

        for (String song : playList) {
            executorService.submit(new IsaiTamil(song, countDownLatch));
        }

        try {
            countDownLatch.await();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        executorService.shutdown();

        System.out.println("All Songs from the Playlist Downloaded.. #Let's start the party!");

    }

}


class IsaiTamil implements Runnable {

    private final String songName;
    private final CountDownLatch noOfSongs;

    public IsaiTamil(String songName, CountDownLatch noOfSongs) {
        this.songName = songName;
        this.noOfSongs = noOfSongs;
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
        try {
            System.out.println("Downloading song " + songName + "...");
            Thread.sleep(2000);
            System.out.println("Song " + songName + " downloaded.");
        } catch (InterruptedException ie) {
            throw new RuntimeException(ie);
        } finally {
            noOfSongs.countDown();
        }
    }
}
