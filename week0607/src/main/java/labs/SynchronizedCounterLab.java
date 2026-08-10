package labs;

public class SynchronizedCounterLab {

    public static void main(String[] args) throws InterruptedException {
        Counter counter = new Counter();

        Runnable task = ()->{
            for (int i = 0; i < 1_000_000; i++) {
                counter.increment();
            }
        };
        Thread thread1 = new Thread(task,"thread1");
        Thread thread2 = new Thread(task,"thread2");

        thread2.start();
        thread1.start();
        thread1.join();
        thread2.join();
        System.out.println(counter.get());

    }

    private static class Counter{
        private  int counter = 0;
        public  synchronized void increment(){
            counter++;
        }
        public synchronized int get() {
            return counter;
        }
    }
}
