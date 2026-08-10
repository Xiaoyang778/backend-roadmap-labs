package labs;

public class RaceConditionLab {
    private static int counter = 0; //这个变量将被多个线程争抢
    public static void main(String[] args) throws InterruptedException {
        Runnable taskAdd = ()->{
            for (int i = 0; i < 1_000_000; i++) {
                counter++;
            }
        };
        Thread workerA = new Thread(taskAdd,"worker-A");
        Thread workerB= new Thread(taskAdd,"worker-B");
        workerA.start();
        workerB.start();
        workerA.join();
        workerB.join();
        System.out.println(counter);
    }
}
