package sa.edu.kau.fcit.cpit305;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.Map;

public class App {

    public static void main(String[] args) throws SQLException {
        String[] logFiles = {
                "src/main/resources/logs/server1.log",
                "src/main/resources/logs/server2.log",
                "src/main/resources/logs/server3.log"
        };

        System.out.println("Processing " + logFiles.length + " log files concurrently...");
        Map<String, Integer> counts = LogProcessor.processFilesConcurrently(logFiles);
        System.out.println("Aggregated severity counts: " + counts);

        try (Connection connection = DatabaseConfig.createInMemoryConnection("exam_demo")) {
            ReportRepository repository = new ReportRepository(connection);
            repository.createTable();
            repository.saveReport(counts);

            System.out.println("\nSaved report. Verifying from database:");
            for (String level : LogEntry.VALID_LEVELS) {
                System.out.println(level + " -> " + repository.getCount(level));
            }
        }
    }
}
