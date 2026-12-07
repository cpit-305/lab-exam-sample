package sa.edu.kau.fcit.cpit305;

import java.util.List;
import java.util.Map;

/**
 * Processes several log files at once, aggregating their severity counts.
 */
public class LogProcessor {

    /**
     * TODO (Task 3 -- Multithreading, part of 3 marks):
     *
     * Process every file in {@code filePaths} concurrently.
     *
     * Requirements:
     *   - Start exactly one {@code Thread} per file path (each thread
     *     should read its file with {@link LogFileReader#readEntries}
     *     and tally every entry's level into the shared
     *     {@link SeverityCounter} you create).
     *   - The current (main) thread must wait for ALL worker threads to
     *     finish before computing the final result -- otherwise the
     *     returned totals may be incomplete.
     *   - If a worker thread's call to {@code readEntries} throws an
     *     {@code IOException}, print the error to {@code System.err} and
     *     simply skip that file; the other files must still be processed
     *     normally.
     *
     * @param filePaths paths of the log files to process
     * @return a map of severity level -> total count across all files
     */
    public static Map<String, Integer> processFilesConcurrently(String[] filePaths) {
        SeverityCounter counter = new SeverityCounter();

        // TODO: implement me (create, start, and join one thread per file)

        return counter.getCounts();
    }
}
