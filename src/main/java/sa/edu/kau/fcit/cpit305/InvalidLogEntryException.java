package sa.edu.kau.fcit.cpit305;

/**
 * Provided -- do not modify.
 *
 * Checked exception raised when a raw log line cannot be parsed into a
 * valid {@link LogEntry} (see Task 1).
 */
public class InvalidLogEntryException extends Exception {

    public InvalidLogEntryException(String message) {
        super(message);
    }

    public InvalidLogEntryException(String message, Throwable cause) {
        super(message, cause);
    }
}
