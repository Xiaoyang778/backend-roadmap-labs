package labs;

import recordClass.FileStats;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.stream.Stream;

public class SingleThreadFileStatsLab {
    public static void main(String[] args) throws IOException {
        Path path = Path.of("").toAbsolutePath().normalize().resolve("data").resolve("stats-input");
        long totalLines = 0,files = 0,totalBytes=0;
        List<Path> list = findTextFiles(path);

        long start = System.nanoTime();

        for (Path p:list){
           FileStats fileStats = countFile(p);
           totalLines+=fileStats.lines();
           totalBytes+=fileStats.bytes();
        }
        files=list.size();


        long elapsedNanos = System.nanoTime() - start;
        double elapsedMillis = elapsedNanos / 1_000_000.0;
        for (Path p:list){
            FileStats fileStats = countFile(p);
            System.out.printf(
                    "%s lines=%d bytes=%d%n",
                    path.relativize(fileStats.file()),
                    fileStats.lines(),
                    fileStats.bytes()
            );

        }
        System.out.println("files="+files);
        System.out.println("totalLines="+totalLines);
        System.out.println("totalBytes="+totalBytes);
        System.out.printf("elapsedMs=%.3f%n", elapsedMillis);
    }
    static List<Path> findTextFiles(Path root) throws IOException{//寻找txt文件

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

}
