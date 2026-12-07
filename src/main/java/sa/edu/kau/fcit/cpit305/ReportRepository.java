package sa.edu.kau.fcit.cpit305;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.Map;

/**
 * Persists and retrieves the severity report using JDBC.
 */
public class ReportRepository {

    private final Connection connection;

    public ReportRepository(Connection connection) {
        this.connection = connection;
    }

    /**
     * TODO (Task 4 -- JDBC, part of 3 marks):
     *
     * Create the table used to store the report, if it does not already
     * exist:
     *
     *     severity_report(level VARCHAR(10) PRIMARY KEY, count INT NOT NULL)
     */
    public void createTable() throws SQLException {
        // TODO: implement me
    }

    /**
     * TODO (Task 4 -- JDBC, part of 3 marks):
     *
     * Persist the given counts into {@code severity_report}. For every
     * entry (level -> count) in {@code counts}:
     *   - If that level has no row yet, insert one.
     *   - If it already has a row, update its stored count to the new
     *     value (do not insert a duplicate row for the same level).
     *
     * Use {@code PreparedStatement} with bound parameters for every
     * value that comes from {@code counts} -- never build SQL by
     * concatenating values into a string.
     *
     * @param counts map of severity level -> count to persist
     */
    public void saveReport(Map<String, Integer> counts) throws SQLException {
        // TODO: implement me
    }

    /**
     * TODO (Task 4 -- JDBC, part of 3 marks):
     *
     * @param level the severity level to look up
     * @return the stored count for {@code level}, or 0 if that level has
     *         no row in the table
     */
    public int getCount(String level) throws SQLException {
        // TODO: implement me
        return 0;
    }
}
