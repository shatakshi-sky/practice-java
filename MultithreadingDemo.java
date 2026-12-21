class Amit extends Thread {
    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println("Amit: " + i);
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                System.out.println(e);
            }
        }
    }
}

class Sumit extends Thread {
    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println("Sumit: " + i);
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                System.out.println(e);
            }
        }
    }
}

public class MultithreadingDemo {
    public static void main(String[] args) {
        Amit t1 = new Amit();
        Sumit t2 = new Sumit();

        t1.start();
        t2.start();
    }
}
