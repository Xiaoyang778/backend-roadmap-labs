package labs;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

public class ExecutorServiceLab {
    public static void main(String[] args) throws InterruptedException {
        ExecutorService pool = Executors.newFixedThreadPool(2);
        AtomicInteger counter = new AtomicInteger(0);
        for (int i = 0; i < 6; i++) {
            Runnable task = ()-> {
                System.out.println(counter.incrementAndGet());//任务编号 为什么不能直接用i 因为i是会被修改的 而这个lambda表达式是读取一下然后输出可能会导致实际情况已被修改
                System.out.println(Thread.currentThread().getName());//当前线程名
                try {
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    return;
                }
            };
            pool.execute(task);
        }

        pool.shutdown();
        if (!pool.awaitTermination(5, TimeUnit.SECONDS)) { //awaitTermination()：等待线程池结束一段时间。
            System.out.println("线程池在规定时间内没有结束");
        }

        System.out.println("terminated: " + pool.isTerminated());
    }
}
