
# How to Run the Project

This document provides instructions on how to run the `item-api` project, including how to run the application, execute unit tests, and generate a JaCoCo report.

## Prerequisites

- Java 23
- Gradle
- JAVA_HOME environment variable set correctly 

---
## Running the Application

To run the application, use the following Gradle command from the root of the project:

```bash
./gradlew bootRun
```

The application will start with the `in-memory` profile by default.

## Running Unit Tests

To run the unit tests, use the following Gradle command:

```bash
./gradlew test
```

This command will execute all the unit tests in the project. The tests will run with the `test` profile, which uses an embedded MongoDB.

## Generating JaCoCo Report

To generate a merged JaCoCo report for all subprojects, use the following Gradle command:

```bash
./gradlew jacocoMergedReport
```

The report will be generated in the `build/reports/jacoco` directory. You can find the HTML report at `build/reports/jacoco/jacocoMergedReport/html/index.html`.
