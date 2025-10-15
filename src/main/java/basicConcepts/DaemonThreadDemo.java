package basicConcepts;

public class DaemonThreadDemo {
    public static void main(String[] args) {
        Thread daemonThread = new Thread(new DaemonThread());
        Thread userThread = new Thread(new UserThread());

        daemonThread.setDaemon(true);
        daemonThread.setName("Cpu-Usage-Teller-Thread");
        daemonThread.start();
        userThread.start();
        userThread.setName("File-Downloader-Thread");
    }
}



class DaemonThread extends Thread {
    @Override
    public void run() {
        for (int i = 0; i < 100; i++) {
            System.out.println("Daemon Thread running: " + i);
            try {
                Thread.sleep(3000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }
}

class UserThread extends Thread {
    @Override
    public void run() {
        for (int i = 0; i < 5; i++) {
            System.out.println("User Thread running: " + i);
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }

        System.out.println("User Thread Completed...");
    }
}