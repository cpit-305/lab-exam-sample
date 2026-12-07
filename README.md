# Lab Exam — Fall 26: Server Log Analyzer and Archiver

**Course:** CPIT-305 (Advanced Programming)
**Total marks:** 10
**Topics covered:** Exception Handling · File I/O · Multithreading · JDBC

---

## Scenario

You are maintaining a small internal tool that processes server log files for
a monitoring team. Each log file contains one entry per line in the format:

```
yyyy-MM-dd HH:mm:ss,LEVEL,message
```

For example:

```
2026-01-09 10:15:00,ERROR,Disk failure on /dev/sda1
```

Over the course of this exam you will build the tool in four stages, each
corresponding to one topic from the course:

1. **Parse and validate** a single raw log line into a `LogEntry`, rejecting
   malformed lines with a clear, custom checked exception (**Exception
   Handling**).
2. **Read an entire log file**, skipping any malformed lines instead of
   crashing (**File I/O**).
3. **Process several log files at the same time**, one thread per file, and
   combine their results into a single, thread-safe tally (**Multithreading**).
4. **Persist the tally to a database** using JDBC, so it survives after the
   program exits (**JDBC**).

`App.java` (already complete, do not modify) wires all four stages together
into one end-to-end pipeline so you can see your work run as a whole — but
**each stage is graded independently**, so you can earn marks for a stage
even if an earlier stage is incomplete.

> **Why H2 instead of PostgreSQL?** To keep this exam self-contained and
> fast to set up, the database is an in-memory [H2](https://www.h2database.com/)
> instance rather than the Dockerized PostgreSQL from Lab 8. The JDBC code
> you write (`Connection`, `PreparedStatement`, `ResultSet`, ...) is exactly
> the same API you already used — nothing database-specific changes.

---

## What you need to do

Implement the `TODO` sections in the following four files. **Do not rename
any existing class, method, or field** — the autograder calls them by exact
name and signature. Do not modify any other file.

| # | File | What to implement |
|---|------|--------------------|
| 1 | `src/main/java/sa/edu/kau/fcit/cpit305/LogEntry.java` | `parse(String line)` |
| 2 | `src/main/java/sa/edu/kau/fcit/cpit305/LogFileReader.java` | `readEntries(String filePath)` |
| 3 | `src/main/java/sa/edu/kau/fcit/cpit305/SeverityCounter.java` and `src/main/java/sa/edu/kau/fcit/cpit305/LogProcessor.java` | `increment`, `getCounts`, `processFilesConcurrently` |
| 4 | `src/main/java/sa/edu/kau/fcit/cpit305/ReportRepository.java` | `createTable`, `saveReport`, `getCount` |

Full requirements for each file are written as Javadoc comments directly
above each `TODO` — read them carefully before you start coding.

Provided and **already complete** (read them to understand the system, but
do not change them): `InvalidLogEntryException.java`, `DatabaseConfig.java`,
`App.java`.

---

## Project structure

```
lab-exam-fall-26/
├── pom.xml
├── README.md                              <- this file
├── .github/workflows/classroom.yml        <- autograding workflow (do not modify)
├── src/
│   ├── main/
│   │   ├── java/sa/edu/kau/fcit/cpit305/
│   │   │   ├── App.java                   <- provided, complete
│   │   │   ├── DatabaseConfig.java        <- provided, complete
│   │   │   ├── InvalidLogEntryException.java  <- provided, complete
│   │   │   ├── LogEntry.java               <- Task 1 (implement parse)
│   │   │   ├── LogFileReader.java          <- Task 2 (implement readEntries)
│   │   │   ├── SeverityCounter.java        <- Task 3 (implement increment/getCounts)
│   │   │   ├── LogProcessor.java           <- Task 3 (implement processFilesConcurrently)
│   │   │   └── ReportRepository.java       <- Task 4 (implement createTable/saveReport/getCount)
│   │   └── resources/logs/                <- sample files for the App.java demo
│   └── test/
│       ├── java/sa/edu/kau/fcit/cpit305/  <- autograded tests (do not modify)
│       └── resources/logs/                 <- fixture files used by the tests
```

---

## Mark distribution (10 marks total)

| Task | Topic | File(s) | Marks |
|------|-------|---------|------:|
| 1 | Exception Handling | `LogEntry.java` | **2** |
| 2 | File I/O | `LogFileReader.java` | **2** |
| 3a | Multithreading — thread safety | `SeverityCounter.java` | **1** |
| 3b | Multithreading — concurrent processing | `LogProcessor.java` | **2** |
| 4 | JDBC | `ReportRepository.java` | **3** |
| | | **Total** | **10** |

Each row above is graded by its own independent test class and its own
autograding step — a mistake in one task does not prevent you from earning
marks in another. For example, if `LogEntry.parse` is not implemented,
`LogFileReaderTest` will still run (it will simply report 0 valid entries),
and `Task4JDBCTest` and the threading tests are completely unaffected since
they do not depend on log parsing being correct.

---

## Running the tests yourself

```bash
mvn test                                     # run everything
mvn -Dtest=Task1ExceptionHandlingTest test    # run just one task's tests
mvn -Dtest=Task2FileIOTest test
mvn -Dtest=Task3aSeverityCounterTest test
mvn -Dtest=Task3bLogProcessorTest test
mvn -Dtest=Task4JDBCTest test
```

Run the full pipeline (once all four tasks are implemented):

```bash
mvn -q exec:java -Dexec.mainClass=sa.edu.kau.fcit.cpit305.App
```

---

## Automated grading

Every push to your GitHub Classroom repository triggers
`.github/workflows/classroom.yml`, which runs each task's test class
independently and reports a score out of 10 as a GitHub check on your
commit. You can see your current score at any time under the **Actions**
tab of your repository, or in the **Checks** section of your latest commit.

The autograder is the same `mvn test` command you can run locally — there is
no hidden test suite. If the tests pass locally, they will pass in CI.

---

## Submission

1. Accept the assignment via the GitHub Classroom link provided by your
   instructor on `classroom50.org`. This creates your own private copy of
   this repository.
2. Clone your repository and implement the four tasks above.
3. Commit and push your work before the exam deadline. Pushing re-runs the
   autograder automatically.
4. Your grade is the autograder's reported score out of 10 on your final
   commit before the deadline.

Accept the assignment on `classroom50.org` using the link your instructor
shared on the course page for this exam.
