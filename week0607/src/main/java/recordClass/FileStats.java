package recordClass;

import java.nio.file.Path;

public record FileStats(Path file, long lines, long bytes) {//文件地址 总行数 总字节数

}