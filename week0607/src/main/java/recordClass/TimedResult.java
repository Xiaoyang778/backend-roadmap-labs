package recordClass;

import java.util.List;

public record TimedResult(List<FileStats> results, long nanos) {
}