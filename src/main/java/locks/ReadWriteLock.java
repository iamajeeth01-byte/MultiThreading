package locks;

import java.util.concurrent.locks.ReentrantReadWriteLock;

public class ReadWriteLock {

    public static void main(String[] args) {
        ShareResource shareResource = new ShareResource();

        Thread readerThreads = new Thread(() -> {
            for (int i = 1; i <= 10; i++) {
                Thread.currentThread().setName("Read Passenger "+ i);
                try {
                    Thread.sleep(200);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
                shareResource.reader();
            }
        });

        Thread writerThreads = new Thread(() -> {
            for (int i = 1; i <= 5; i++) {
                Thread.currentThread().setName("Write Passenger "+ i);
                try {
                    Thread.sleep(500);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
                shareResource.writer();
            }
        });

        readerThreads.start();
        writerThreads.start();
    }

}


class ShareResource {
    private static int SHARED_DATA;
    private static final ReentrantReadWriteLock READ_WRITE_LOCK = new ReentrantReadWriteLock();

    public void reader() {
        READ_WRITE_LOCK.readLock().lock();
        try {
            System.out.println(Thread.currentThread().getName() + " viewed seat no: " + SHARED_DATA);
        } finally {
            READ_WRITE_LOCK.readLock().unlock();
        }
    }

    public void writer() {
        READ_WRITE_LOCK.writeLock().lock();
        try {
            SHARED_DATA++;
            System.out.println(Thread.currentThread().getName() + " booked " + SHARED_DATA);
        } finally {
            READ_WRITE_LOCK.writeLock().unlock();
        }
    }
}
