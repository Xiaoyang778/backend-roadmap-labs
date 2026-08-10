package labs;

public class ProcessThreadLab {
    public static void main(String[] args) throws InterruptedException {

        Thread mainThread = Thread.currentThread();

        System.out.printf(
                "pid=%d, thread=%s, id=%d%n",
                ProcessHandle.current().pid(),
                mainThread.getName(),
                mainThread.threadId()
        );


        Runnable task = ()-> { //runable接口中的run方法 lambda表达式写法
                Thread current = Thread.currentThread();//取得正在执行这行代码的线程。
                for (int i = 0; i < 5; i++) {
                    System.out.printf(
                            "pid=%d, thread=%s, id=%d, round=%d%n",
                            ProcessHandle.current().pid(),
                            current.getName(),
                            current.threadId(),
                            i + 1
                    );
                    try {
                        Thread.sleep(50);
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                        return;
                    }
                }
        };

        Thread workerA = new Thread(task, "worker-A");
        Thread workerB = new Thread(task, "worker-B");

        workerA.start();
        workerB.start();
        workerA.join();
        workerB.join();
        System.out.println("all workers finished");
    }
}
