package synchornisation;

public class SynchronisationDemo {

    private static int sharedCounter = 0;

    public static void main(String[] args) {


        Thread threadOne = new Thread(() -> {
            for (int i = 0; i < 30000; i++) {
                increment();
            }
            System.out.println("one");
        });

        Thread threadTwo = new Thread(() -> {
            for (int i = 0; i < 20000; i++) {
                increment();
            }
            System.out.println("two");
        });

        threadOne.start();
        threadTwo.start();

        try {
            threadOne.join();
            threadTwo.join();
        } catch (InterruptedException ie) {
            throw new RuntimeException(ie);
        }

        /*
         * sharedCounter
         *
         * load value to memory
         * increment 1
         * assign it to sharedCounter
         *
         * two threads working concurrently
         * has old loaded value that might be incremented by any of these thread but just before assigning to memory
         * another thread access the value
         * */
        System.out.println("Main Thread Completed.. sharedCounter: "+ sharedCounter);
    }

    /*
    * Though we get expected result shredCounter = 50000,
    * method level `synchronized` explicitly block concurrent process
    * the thread which holds the lock will finish the process then another queued thread will process
    * which brings performance trade-off
    *
    * critical to use
    * */
    private synchronized static void increment() {
        sharedCounter++;
    }
}
