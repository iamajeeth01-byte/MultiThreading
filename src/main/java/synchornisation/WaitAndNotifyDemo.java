package synchornisation;

public class WaitAndNotifyDemo {
    private static final Object resourceLock = new Object();

    public static void main(String[] args) {
        Thread one = new Thread(() -> {
            try {
                workerOne();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        });

        Thread two = new Thread(WaitAndNotifyDemo::workerTwo);

        one.start();
        two.start();

//        one.join();
//        two.join();

        System.out.println("done..");
    }

    private static void workerOne() throws InterruptedException {
        synchronized (resourceLock) {
            System.out.println("w1: Hi");
            resourceLock.wait();

            resourceLock.wait(3000);

            System.out.println("w1: let's go");
        }
    }

    private static void workerTwo() {
        synchronized (resourceLock) {
            System.out.println("w2: Hey Bro");
            resourceLock.notify();
           /* try {
                resourceLock.wait();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }*/
            System.out.println("w2: I'm going for tea");
        }
    }
}
