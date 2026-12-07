package sa.edu.kau.fcit.cpit305;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;

import java.util.Map;
import java.util.concurrent.TimeUnit;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Task 3 (part B) -- Multithreading: {@link LogProcessor} must start one
 * thread per file, wait for all of them, and combine results correctly.
 */
class Task3bLogProcessorTest {

    private static final String FILE_1 = "src/test/resources/logs/thread_file1.txt";
    private static final String FILE_2 = "src/test/resources/logs/thread_file2.txt";
    private static final String FILE_3 = "src/test/resources/logs/thread_file3.txt";

    @Test
    @Timeout(value = 10, unit = TimeUnit.SECONDS)
    void singleFileIsProcessedCorrectly() {
        Map<String, Integer> counts =
                LogProcessor.processFilesConcurrently(new String[] { FILE_1 });

        assertEquals(2, counts.get("INFO"));
        assertEquals(1, counts.get("WARN"));
        assertEquals(1, counts.get("ERROR"));
    }

    @Test
    @Timeout(value = 10, unit = TimeUnit.SECONDS)
    void countsAreCorrectlyCombinedAcrossMultipleFiles() {
        // file1: INFO=2 WARN=1 ERROR=1
        // file2: INFO=1 WARN=2 ERROR=2
        // file3: INFO=3 WARN=1 ERROR=0 (one malformed line is skipped)
        Map<String, Integer> counts =
                LogProcessor.processFilesConcurrently(new String[] { FILE_1, FILE_2, FILE_3 });

        assertEquals(6, counts.get("INFO"), "INFO total across all files is wrong");
        assertEquals(4, counts.get("WARN"), "WARN total across all files is wrong");
        assertEquals(3, counts.get("ERROR"), "ERROR total across all files is wrong");
    }

    @Test
    @Timeout(value = 10, unit = TimeUnit.SECONDS)
    void returnsEmptyMapForNoFiles() {
        Map<String, Integer> counts = LogProcessor.processFilesConcurrently(new String[0]);
        assertTrue(counts.isEmpty());
    }

    @Test
    @Timeout(value = 10, unit = TimeUnit.SECONDS)
    void otherFilesStillProcessedWhenOneFileIsMissing() {
        String[] files = { FILE_1, "src/test/resources/logs/does_not_exist.txt", FILE_2 };
        Map<String, Integer> counts = LogProcessor.processFilesConcurrently(files);

        // file1 + file2 only: INFO=3 WARN=3 ERROR=3
        assertEquals(3, counts.get("INFO"));
        assertEquals(3, counts.get("WARN"));
        assertEquals(3, counts.get("ERROR"));
    }
}
