
import java.util.concurrent.Semaphore;

public class MainThread {
    
    public static void main(String[] args) {
        Semaphore smp = new Semaphore(1, true);

        Runnable trd1 = () -> {
            try {
                while (true) { 
                    smp.acquire();
                    Thread.sleep(1000);
                    System.err.println("ThreadFirst print 1");
                    smp.release(); 
                } 
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        };

        Runnable trd2 = () -> {
            try {
                while (true) {
                    smp.acquire();
                    Thread.sleep(1000);
                    System.err.println("ThreadSecond print 2");
                    smp.release();
                }
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        };
    
        new Thread(trd1).start();
        new Thread(trd2).start();

    }
}




