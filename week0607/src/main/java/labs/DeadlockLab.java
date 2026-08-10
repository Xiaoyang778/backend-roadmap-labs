package labs;

public class DeadlockLab {
    private static final Object LOCK_A = new Object();
    private static final Object LOCK_B = new Object();
    public static void main(String[] args) throws InterruptedException {
        Runnable taskA = ()->{
            synchronized (LOCK_A){
                System.out.println("A获取到了A");
                try {
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    return;
                }
                synchronized (LOCK_B){
                    System.out.println("两个都获取到了");
                }
            }
        };

        Runnable taskB = ()->{
            synchronized (LOCK_B){
                System.out.println("B获取到了B");
                try {
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    return;
                }
                synchronized (LOCK_A){
                    System.out.println("两个都获取到了");
                }
            }
        };

        Thread workerA = new Thread(taskA,"worker-A");
        Thread workerB = new Thread(taskB,"worker-B");
        workerA.setDaemon(true);
        workerB.setDaemon(true);
        workerA.start();
        workerB.start();

        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        //打印两个线程的状态
        System.out.println(workerA.getName() + ": " + workerA.getState());
        System.out.println(workerB.getName() + ": " + workerB.getState());


        System.out.println("🆗");
    }
}
