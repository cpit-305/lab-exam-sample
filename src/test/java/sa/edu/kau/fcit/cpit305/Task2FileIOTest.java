package sa.edu.kau.fcit.cpit305;

import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Task 2 -- File I/O (2 marks).
 * Grades {@link LogFileReader#readEntries(String)}.
 */
class Task2FileIOTest {

    private static final String VALID_FILE = "src/test/resources/logs/valid_log.txt";
    private static final String MIXED_FILE = "src/test/resources/logs/mixed_log.txt";
    private static final String ONLY_INVALID_FILE = "src/test/resources/logs/only_invalid.txt";

    @Test
    void readsEveryEntryFromAnAllValidFile() throws IOException {
        List<LogEntry> entries = LogFileReader.readEntries(VALID_FILE);
        assertEquals(5, entries.size());
        assertEquals("INFO", entries.get(0).getLevel());
        assertEquals("ERROR", entries.get(2).getLevel());
    }

    @Test
    void preservesFileOrder() throws IOException {
        List<LogEntry> entries = LogFileReader.readEntries(VALID_FILE);
        assertEquals("Server started successfully", entries.get(0).getMessage());
        assertEquals("Connection timeout, retrying in 5s", entries.get(4).getMessage());
    }

    @Test
    void skipsMalformedLinesWithoutThrowing() throws IOException {
        // mixed_log.txt has 3 malformed lines mixed in with 4 valid ones.
        List<LogEntry> entries = LogFileReader.readEntries(MIXED_FILE);
        assertEquals(4, entries.size());
        for (LogEntry entry : entries) {
            assertNotNull(entry.getLevel());
        }
    }

    @Test
    void returnsEmptyListWhenEveryLineIsInvalid() throws IOException {
        List<LogEntry> entries = LogFileReader.readEntries(ONLY_INVALID_FILE);
        assertNotNull(entries);
        assertTrue(entries.isEmpty());
    }

    @Test
    void throwsIOExceptionForMissingFile() {
        assertThrows(IOException.class,
                () -> LogFileReader.readEntries("src/test/resources/logs/does_not_exist.txt"));
    }
}
