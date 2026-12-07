package sa.edu.kau.fcit.cpit305;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Provided -- do not modify.
 *
 * Creates connections to an isolated, in-memory H2 database. H2 is used
 * configure -- {@link java.sql.Connection}, {@link java.sql.Statement},
 * and {@link java.sql.PreparedStatement} behave the same way you used them
 * with PostgreSQL in Lab 8.
 */
public final class DatabaseConfig {

    private DatabaseConfig() {
    }

    /**
     * @param dbName a unique name identifying this in-memory database
     * @return a new connection to a fresh in-memory database named {@code dbName}
     */
    public static Connection createInMemoryConnection(String dbName) throws SQLException {
        String url = "jdbc:h2:mem:" + dbName + ";DB_CLOSE_DELAY=-1";
        return DriverManager.getConnection(url, "sa", "");
    }
}
