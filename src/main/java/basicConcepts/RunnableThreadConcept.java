package basicConcepts;

public class RunnableThreadConcept {
    public static void main(String[] args) {
        System.out.println("Start race...");

        Thread athlete1 = new Thread(new AthleteOne());
        Thread athlete2 = new Thread(new AthleteTwo());

        athlete1.start();
        athlete2.start();

        for (int i = 0; i < 20; i++) {
            System.out.println("Main thread running: " + i);
        }

        System.out.println("Race Completed...");
    }
}

class AthleteOne implements Runnable {

    @Override
    public void run() {
        for (int i = 0; i < 10; i++) {
            System.out.println("Athlete-One running: " + i);
        }
    }
}

class AthleteTwo implements Runnable {

    @Override
    public void run() {
        for (int i = 0; i < 10; i++) {
            System.out.println("Athlete-Two running: " + i);
        }
    }
}