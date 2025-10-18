



public class DeadLock {
    static class Resorse {
        private int resor;

        public Resorse(int res) {
            this.resor = res;
        }

        public synchronized int getRes() {
            return resor;
        }

        public synchronized void setRes(Resorse res) {
            this.resor += res.getRes();
        }
    }

    public static void main(String[] args) {
        Resorse res1 = new Resorse(3);
        Resorse res2 = new Resorse(5);

        Thread trd1 = new Thread(){
            @Override
            public void run() {
               synchronized(res1) {
                    try {
                        Thread.sleep(10);
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                    res1.setRes(res2);
               }
            }
        };

        Thread trd2 = new Thread(){
            @Override
            public void run() {
               synchronized (res2) {
                try {
                    Thread.sleep(10);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                   res2.setRes(res1);
               }
            }
        };

        trd1.start(); trd2.start();
    }
}
