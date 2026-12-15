# Java Selenium weather navigation demo

Legacy Selenium WebDriver example using Maven. The current Reporting class is a standalone main method, not an assertion-based automated test suite.

## Build

Install Java 11 and Maven. Run `mvn -B -DskipTests test-compile` to compile without executing browser scenarios. The example navigates a third-party site; only run with authorization. The example now closes the browser even when navigation fails.

The build aligns Selenium dependencies and removes the conflicting legacy Log4j logging bindings. A full dependency and compatibility audit and migration to Selenium 4/JUnit or TestNG remain necessary; no security certification is implied. Do not commit generated target files or IDE metadata.
