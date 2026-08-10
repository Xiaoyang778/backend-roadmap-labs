package labs;

import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;

public class StatsTestDataGenerator {
    private static final int FILE_COUNT = 100;
    private static final int LINES_PER_FILE = 10_000;
    public static void main(String[] args) throws IOException {
        Path root = Path.of("").toAbsolutePath().normalize().resolve("data").resolve("stats-benchmark");
        Files.createDirectories(root);

        for (int i = 0; i < FILE_COUNT; i++) {
            String fileName = "sample-%03d.txt".formatted(i);
            Path file = root.resolve(fileName);
            try (BufferedWriter writer = Files.newBufferedWriter(
                    file,
                    StandardCharsets.UTF_8,
                    StandardOpenOption.CREATE,
                    StandardOpenOption.TRUNCATE_EXISTING,
                    StandardOpenOption.WRITE
            )) {
                for (int j = 0; j <LINES_PER_FILE ; j++) {
                    String content = "sample-content-%05d".formatted(j);
                    writer.write(content);
                    writer.newLine();
                }
            }
        }
    }
}
