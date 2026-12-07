package sa.edu.kau.fcit.cpit305;

import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Task 1 -- Exception Handling (2 marks).
 * Grades {@link LogEntry#parse(String)} directly.
 */
class Task1ExceptionHandlingTest {

    @Test
    void validLineParsesIntoCorrectLogEntry() throws Exception {
        LogEntry entry = LogEntry.parse("2026-01-09 10:15:00,ERROR,Disk failure on /dev/sda1");

        assertEquals(LocalDateTime.of(2026, 1, 9, 10, 15, 0), entry.getTimestamp());
        assertEquals("ERROR", entry.getLevel());
        assertEquals("Disk failure on /dev/sda1", entry.getMessage());
    }

    @Test
    void levelIsNormalizedToUpperCase() throws Exception {
        LogEntry entry = LogEntry.parse("2026-01-09 10:15:00,info,Scheduled backup completed");
        assertEquals("INFO", entry.getLevel());
    }

    @Test
    void messageMayContainAdditionalCommas() throws Exception {
        LogEntry entry = LogEntry.parse("2026-01-09 10:15:00,ERROR,Connection timeout, retrying in 5s");
        assertEquals("Connection timeout, retrying in 5s", entry.getMessage());
    }

    @Test
    void throwsOnTooFewFields() {
        String badLine = "this line is not a valid log entry";
        InvalidLogEntryException ex =
                assertThrows(InvalidLogEntryException.class, () -> LogEntry.parse(badLine));
        assertTrue(ex.getMessage().contains(badLine),
                "Exception message should include the offending raw line");
    }

    @Test
    void throwsOnInvalidSeverityLevel() {
        String badLine = "2026-01-09 10:17:42,CRITICAL,Unsupported severity level";
        InvalidLogEntryException ex =
                assertThrows(InvalidLogEntryException.class, () -> LogEntry.parse(badLine));
        assertTrue(ex.getMessage().contains(badLine));
    }

    @Test
    void throwsTranslatedExceptionOnBadTimestamp() {
        String badLine = "not-a-timestamp,INFO,Bad timestamp field";
        // The method must only ever throw InvalidLogEntryException -- never
        // let a raw DateTimeParseException escape.
        InvalidLogEntryException ex =
                assertThrows(InvalidLogEntryException.class, () -> LogEntry.parse(badLine));
        assertTrue(ex.getMessage().contains(badLine));
    }
}
