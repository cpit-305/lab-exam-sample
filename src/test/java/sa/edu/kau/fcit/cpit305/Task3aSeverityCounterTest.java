package sa.edu.kau.fcit.cpit305;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;

import java.util.Map;
import java.util.concurrent.TimeUnit;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Task 3 (part A) -- Multithreading: thread-safety of {@link SeverityCounter}
 * in isolation, independent of file reading.
 */
class Task3aSeverityCounterTest {

    @Test
    void getCountsStartsEmpty() {
        SeverityCounter counter = new SeverityCounter();
        assertTrue(counter.getCounts().isEmpty());
    }

    @Test
    void singleThreadedIncrementsAreCounted() {
        SeverityCounter counter = new SeverityCounter();
        counter.increment("INFO");
        counter.increment("INFO");
        counter.increment("ERROR");

        Map<String, Integer> counts = counter.getCounts();
        assertEquals(2, counts.get("INFO"));
        assertEquals(1, counts.get("ERROR"));
    }

    @Test
    @Timeout(value = 15, unit = TimeUnit.SECONDS)
    void concurrentIncrementsLoseNoUpdates() throws InterruptedException {
        final int threadCount = 20;
        final int incrementsPerThread = 2000;
        SeverityCounter counter = new SeverityCounter();

        Thread[] threads = new Thread[threadCount];
        for (int t = 0; t < threadCount; t++) {
            threads[t] = new Thread(() -> {
                for (int i = 0; i < incrementsPerThread; i++) {
                    counter.increment("WARN");
                }
            });
        }
        for (Thread thread : threads) {
            thread.start();
        }
        for (Thread thread : threads) {
            thread.join();
        }

        int expected = threadCount * incrementsPerThread;
        assertEquals(expected, counter.getCounts().get("WARN"),
                "Some increments were lost -- the counter is not thread-safe");
    }
}
