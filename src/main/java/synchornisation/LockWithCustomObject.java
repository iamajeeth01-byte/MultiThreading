package synchornisation;

/*
* By providing dedicated locks for thread to access their counter
* we achieve mutual exclusion of counter
* */
public class LockWithCustomObject {

    private static int counter1 = 0;
    private static int counter2 = 0;


    /*
    * every object in java holds the own intrinsic lock,
    *
    * for a class there will be one
    * */
    private static final Object resource1 = new Object();
    private static final Object resource2 = new Object();

    public static void main(String[] args) {

        Thread threadOne = new Thread(() -> {
            for (int i = 0; i < 20000; i++) {
                increment1();
            }
            System.out.println("one");
        });

        Thread threadTwo = new Thread(() -> {
            for (int i = 0; i < 20000; i++) {
                increment2();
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
        System.out.println("Main Thread Completed.. counter1: "+ counter1 + ".. counter2: "+ counter2);
    }

    /*
     * Though we get expected result shredCounter = 50000,
     * method level `synchronized` explicitly block concurrent process
     * the thread which holds the lock will finish the process then another queued thread will process
     * which brings performance trade-off
     *
     * critical to use
     * */
    private static void increment1() {
        synchronized (resource1){
            counter1++;
        }
    }

    private static void increment2() {
        synchronized (resource2){
            counter2++;
        }
    }
}
