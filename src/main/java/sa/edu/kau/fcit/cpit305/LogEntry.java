package sa.edu.kau.fcit.cpit305;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Represents a single, validated entry from a server log file.
 */
public class LogEntry {

    /** Provided -- do not modify. Expected timestamp format in raw log lines. */
    public static final DateTimeFormatter TIMESTAMP_FORMAT =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    /** Provided -- do not modify. The only severity levels accepted. */
    public static final String[] VALID_LEVELS = {"INFO", "WARN", "ERROR"};

    private final LocalDateTime timestamp;
    private final String level;
    private final String message;

    public LogEntry(LocalDateTime timestamp, String level, String message) {
        this.timestamp = timestamp;
        this.level = level;
        this.message = message;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public String getLevel() {
        return level;
    }

    public String getMessage() {
        return message;
    }

    /**
     * TODO (Task 1 -- Exception Handling, 2 marks):
     *
     * Parse a single raw log line formatted as:
     *
     *     "yyyy-MM-dd HH:mm:ss,LEVEL,message"
     *
     * Example: "2026-01-09 10:15:00,ERROR,Disk failure on /dev/sda1"
     * (the message portion may itself contain commas).
     *
     * Validation rules -- if ANY rule below is violated, throw a new
     * {@link InvalidLogEntryException} whose message includes the raw,
     * offending {@code line} so the caller can identify which line failed:
     *
     *   1. The line must split into exactly 3 parts on the first two
     *      commas: timestamp, level, message.
     *   2. {@code level} (after trimming and ignoring case) must be one of
     *      {@link #VALID_LEVELS}. Store it in the returned LogEntry in
     *      upper case.
     *   3. The timestamp portion must be parseable using
     *      {@link #TIMESTAMP_FORMAT}. If parsing the timestamp fails,
     *      catch the resulting exception and translate it into an
     *      {@code InvalidLogEntryException} (do not let the original
     *      exception type escape this method).
     *
     * @param line raw CSV line from a log file
     * @return a valid, fully-populated LogEntry
     * @throws InvalidLogEntryException if the line is malformed
     */
    public static LogEntry parse(String line) throws InvalidLogEntryException {
        // TODO: implement me
        return null;
    }

    @Override
    public String toString() {
        return timestamp.format(TIMESTAMP_FORMAT) + "," + level + "," + message;
    }
}
