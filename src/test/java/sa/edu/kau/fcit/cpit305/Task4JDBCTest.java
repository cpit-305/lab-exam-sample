package sa.edu.kau.fcit.cpit305;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Task 4 -- JDBC (3 marks).
 * Grades {@link ReportRepository} against a fresh in-memory H2 database.
 */
class Task4JDBCTest {

    private static final AtomicInteger DB_COUNTER = new AtomicInteger();

    private Connection connection;
    private ReportRepository repository;

    @BeforeEach
    void setUp() throws SQLException {
        connection = DatabaseConfig.createInMemoryConnection("task4_" + DB_COUNTER.incrementAndGet());
        repository = new ReportRepository(connection);
    }

    @AfterEach
    void tearDown() throws SQLException {
        connection.close();
    }

    @Test
    void createTableSucceedsAndIsIdempotent() throws SQLException {
        repository.createTable();
        repository.createTable(); // calling it twice must not fail

        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT COUNT(*) FROM severity_report")) {
            assertTrue(rs.next());
            assertEquals(0, rs.getInt(1));
        }
    }

    @Test
    void saveReportInsertsAllLevels() throws SQLException {
        repository.createTable();

        Map<String, Integer> counts = new HashMap<>();
        counts.put("INFO", 5);
        counts.put("WARN", 2);
        counts.put("ERROR", 1);
        repository.saveReport(counts);

        assertEquals(5, repository.getCount("INFO"));
        assertEquals(2, repository.getCount("WARN"));
        assertEquals(1, repository.getCount("ERROR"));
    }

    @Test
    void saveReportUpdatesExistingLevelInsteadOfDuplicating() throws SQLException {
        repository.createTable();

        Map<String, Integer> first = new HashMap<>();
        first.put("ERROR", 3);
        repository.saveReport(first);

        Map<String, Integer> second = new HashMap<>();
        second.put("ERROR", 9);
        repository.saveReport(second);

        assertEquals(9, repository.getCount("ERROR"));

        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(
                     "SELECT COUNT(*) FROM severity_report WHERE level = 'ERROR'")) {
            assertTrue(rs.next());
            assertEquals(1, rs.getInt(1), "ERROR should have exactly one row, not a duplicate");
        }
    }

    @Test
    void getCountReturnsZeroForLevelWithNoRow() throws SQLException {
        repository.createTable();
        assertEquals(0, repository.getCount("INFO"));
    }

    @Test
    void usesParameterizedQueriesNotStringConcatenation() throws SQLException {
        repository.createTable();

        // A level value containing a single quote must not break saveReport
        // if, and only if, PreparedStatement parameters are used (the
        // column is VARCHAR(10), so keep this value short).
        Map<String, Integer> counts = new HashMap<>();
        counts.put("X'OR'1'='1", 1);

        assertDoesNotThrow(() -> repository.saveReport(counts));

        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT COUNT(*) FROM severity_report")) {
            assertTrue(rs.next());
            assertEquals(1, rs.getInt(1), "Table should still exist with exactly one row");
        }
    }
}
