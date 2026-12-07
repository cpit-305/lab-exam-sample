package sa.edu.kau.fcit.cpit305;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * Reads log files from disk and converts their lines into {@link LogEntry}
 * objects.
 */
public class LogFileReader {

    /**
     * TODO (Task 2 -- File I/O, 2 marks):
     *
     * Read the text file at {@code filePath} line by line using a buffered
     * character stream.
     *
     * For each non-blank line:
     *   - Parse it with {@link LogEntry#parse(String)}.
     *   - If parsing succeeds, add the resulting LogEntry to the list that
     *     will be returned.
     *   - If {@code LogEntry.parse} throws {@link InvalidLogEntryException},
     *     the method must NOT fail: print the exception's message to
     *     {@code System.err} and continue reading the remaining lines.
     *
     * This method itself should only ever throw {@code IOException}, and
     * only for genuine I/O failures (e.g. the file does not exist) --
     * never because of a malformed log line. Make sure every stream you
     * open is closed, even if an error occurs (try-with-resources).
     *
     * @param filePath path to the log file to read
     * @return list of successfully parsed LogEntry objects, in file order
     * @throws IOException if the file cannot be opened or read
     */
    public static List<LogEntry> readEntries(String filePath) throws IOException {
        // TODO: implement me
        return new ArrayList<>();
    }
}
