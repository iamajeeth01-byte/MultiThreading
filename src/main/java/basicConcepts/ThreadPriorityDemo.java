package basicConcepts;

public class ThreadPriorityDemo {
    public static void main(String[] args) {
        System.out.println("Main Thread Start...");


        Thread threadOne = new Thread(() -> {
            for (int i = 0; i < 5; i++) {
                System.out.println("Thread-One running: " + i);
            }
        });

        Thread threadTwo = new Thread(() -> {
            for (int i = 0; i < 5; i++) {
                System.out.println("Thread-Two running: " + i);
            }
        });


        Thread threadThree = new Thread(() -> {
            for (int i = 0; i < 5; i++) {
                System.out.println("Thread-Three running: " + i);
            }
        });


        threadTwo.setPriority(Thread.MAX_PRIORITY);


        threadTwo.start();
        threadThree.start();
        threadOne.start();

        System.out.println("Main Thread End...");
    }
}
