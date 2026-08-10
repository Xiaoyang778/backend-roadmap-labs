package labs;

public class VolatileStopLab {
    private static volatile boolean running = true;
    public static void main(String[] args) throws InterruptedException {

        Runnable task = ()->{
            long i = 0;
            while (running){
                i++;
                Thread.onSpinWait();

            }

            System.out.println(i);
        };


        Thread thread = new Thread(task,"worker");
        thread.setDaemon(true);//设定为守护线程
        thread.start();
        Thread.sleep(200);


        running = false;

        thread.join(1000);//至多等待1s

        System.out.println(thread.getState());
        System.out.println(thread.isAlive());
    }
}
