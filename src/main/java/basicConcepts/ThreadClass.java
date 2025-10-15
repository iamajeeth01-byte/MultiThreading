package basicConcepts;


/*
*
* */
public class ThreadClass {
    public static void main(String[] args) throws InterruptedException {
        System.out.println("Main Thread Start...");

        Thread threadOne = new ThreadOne();
        Thread threadTwo = new ThreadTwo();

        System.out.println("Sub Thread Start...");
        threadOne.start();
        threadTwo.start();
        System.out.println("Sub Thread End...");

        threadOne.join();
        for (int i = 0; i < 2; i++) {
            System.out.println("Main thread running: " + i);
        }
        System.out.println("Main Thread Completed...");
    }

}


class ThreadOne extends Thread {
    @Override
    public void run() {
        for (int i = 0; i < 15; i++) {
            System.out.println("Thread-One running: " + i);
        }
    }
}

class ThreadTwo extends Thread {
    @Override
    public void run() {
        for (int i = 0; i < 10; i++) {
            System.out.println("Thread-Two running: " + i);
        }
    }
}
