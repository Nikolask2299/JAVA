
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;

public class LiveLock {


    public static void main(String[] args) {
        ReentrantLock lock1 = new ReentrantLock();
        ReentrantLock lock2 = new ReentrantLock();

        Runnable locker = () -> {
            boolean frlock = false;
            boolean sclock = false;
            try {
                while (!frlock || !sclock) {
                    frlock = lock1.tryLock(1000, TimeUnit.MILLISECONDS);
                    Thread.currentThread().sleep(1000);
                    System.err.println("First lock is blocked tread" + Thread.currentThread().getName());
                    sclock = lock2.tryLock(1000, TimeUnit.MILLISECONDS);
                    Thread.currentThread().sleep(1000);
                    System.err.println("Second lock is blocked tread" + Thread.currentThread().getName());
                }
                lock1.unlock();
                lock2.unlock();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        };

        new Thread(locker).start();
        new Thread(locker).start();
        new Thread(locker).start();
        new Thread(locker).start();
    }
}
