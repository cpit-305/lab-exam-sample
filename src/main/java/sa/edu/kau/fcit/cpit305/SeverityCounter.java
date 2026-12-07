package sa.edu.kau.fcit.cpit305;

import java.util.HashMap;
import java.util.Map;

/**
 * A thread-safe tally of log entries per severity level.
 *
 * Multiple threads may call {@link #increment(String)} concurrently; no
 * update may ever be lost (recall the race condition from Lab 6).
 */
public class SeverityCounter {

    private final Map<String, Integer> counts = new HashMap<>();

    /**
     * TODO (Task 3 -- Multithreading, part of 3 marks):
     *
     * Increment the count for {@code level} by 1. This method must be safe
     * to call from many threads at the same time without losing any
     * increments.
     *
     * @param level the severity level to increment (e.g. "INFO")
     */
    public void increment(String level) {
        // TODO: implement me
    }

    /**
     * TODO (Task 3 -- Multithreading, part of 3 marks):
     *
     * Return a snapshot copy of the current counts. Must be safe to call
     * while other threads may still be calling {@code increment}.
     *
     * @return a map of severity level -> count
     */
    public Map<String, Integer> getCounts() {
        // TODO: implement me
        return new HashMap<>();
    }
}
