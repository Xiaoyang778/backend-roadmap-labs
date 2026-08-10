package labs;

import recordClass.FileStats;
import recordClass.TimedResult;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.stream.Stream;

public class FileStatsComparisonLab {
    public static void main(String[] args) throws IOException, ExecutionException, InterruptedException {
        Path path = Path.of("").toAbsolutePath().normalize().resolve("data").resolve("stats-benchmark");
        List<Path> files = findTextFiles(path);//获取到要处理的文件

        List<FileStats> warmupMulti  = countWithThreadPool(files,2);
        List<FileStats> warmupSingle  = countSingleThread(files);

        if (!warmupSingle.equals(warmupMulti)) {
            throw new IllegalStateException("预热阶段统计结果不一致");
        }

        int rounds = 6;
        long[] singleSamples = new long[rounds];
        long[] multiSamples = new long[rounds];



        for (int round = 0; round < rounds; round++) {

            TimedResult single;
            TimedResult multi;
            System.out.print("round="+(round+1));
            if (round % 2 == 0) {//偶数单线程先测试
                single = measureSingle(files);
                multi = measureMulti(files, 2);
            } else {//奇数多线程先测试
                multi = measureMulti(files, 2);
                single = measureSingle(files);
            }

            if (!single.results().equals(multi.results())) {//测试文件和数据都是一样的 所以结果应该也是一样的
                throw new IllegalStateException("第" + (round + 1) + "轮结果不一致");
            }

            singleSamples[round] = single.nanos();
            multiSamples[round] = multi.nanos();

            System.out.printf(" singleMs=%.3f multiMs=%.3f",single.nanos()/ 1_000_000.0,multi.nanos()/ 1_000_000.0);
            System.out.println(" sameResults="+single.results().equals(multi.results()));
        }
        double singleMedianMs = medianMillis(singleSamples);
        double multiMedianMs = medianMillis(multiSamples);
        double speedup = singleMedianMs / multiMedianMs;

        System.out.printf("speedup=%.3fx%n",speedup);

    }

    static List<Path> findTextFiles(Path root) throws IOException {//寻找txt文件

        try(Stream<Path> pathStream = Files.walk(root)){
            return pathStream.
                    filter(Files::isRegularFile).
                    filter(path->path.getFileName().toString().endsWith(".txt")).
                    sorted().
                    toList();
        }
    }
    static FileStats countFile(Path file) throws IOException{//统计单个文件的行数 字节数
        long lines;

        try (Stream<String> stream = Files.lines(file, StandardCharsets.UTF_8)) {
            lines = stream.count();
        }

        long bytes = Files.size(file);

        return new FileStats(file,lines,bytes);
    }

    static List<FileStats> countWithThreadPool(List<Path> files, int threadCount) throws InterruptedException, ExecutionException{
        if (threadCount <= 0) {
            throw new IllegalArgumentException("threadCount必须大于0");
        }

        ExecutorService pool = Executors.newFixedThreadPool(threadCount);//创建线程池

        try {
            List<Future<FileStats>> futures = new ArrayList<>();
            List<FileStats> results = new ArrayList<>();

            for (Path file : files) {
                Future<FileStats> future =
                        pool.submit(() -> countFile(file));//submit将任务提交 也就是每一个文件单独记录 并记录结果为future

                futures.add(future);
            }

            for (Future<FileStats> future : futures) {//将结果收集 关键get方法就是等待结果 如果每一个任务提交后立即get那么将会退化为串行化
                results.add(future.get());
            }

            return results;

        } finally {
            pool.shutdown();
        }

    }

    static List<FileStats> countSingleThread(List<Path> files) throws IOException{
        List<FileStats> res = new ArrayList<>();

        for (Path p:files){
            FileStats fileStats = countFile(p);
            res.add(fileStats);
        }

        return res;
    }


    static TimedResult measureSingle(List<Path> files) throws IOException {//单线程时间测量
        long start = System.nanoTime();
        List<FileStats> results = countSingleThread(files);
        long nanos = System.nanoTime() - start;

        return new TimedResult(results, nanos);
    }

    static TimedResult measureMulti(List<Path> files, int threadCount) throws InterruptedException, ExecutionException {//多线程时间测量
        long start = System.nanoTime();
        List<FileStats> results = countWithThreadPool(files, threadCount);
        long nanos = System.nanoTime() - start;

        return new TimedResult(results, nanos);
    }


    static double medianMillis(long[] samples) {
        long[] copy = samples.clone();
        Arrays.sort(copy);

        int middle = copy.length / 2;
        double medianNanos;

        if (copy.length % 2 == 0) {
            medianNanos = (copy[middle - 1] + copy[middle]) / 2.0;
        } else {
            medianNanos = copy[middle];
        }

        return medianNanos / 1_000_000.0;
    }
}
