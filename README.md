# Selenium Cucumber Bank Transfer

A UI test for an internal account transfer, written in Gherkin and automated with Java, Selenium WebDriver and Cucumber using the Page Object Model.

## Scenario

`features/internal_account_transfer.feature` transfers 100 from Checking to Savings, then checks that the Savings balance increased by 100.

## Project structure

| Path | Purpose |
|---|---|
| `features/internal_account_transfer.feature` | Gherkin scenario |
| `pages/TransferPage.java` | Page object for the transfer page: locators, transfer action and balance reader |
| `stepdefinitions/TransferSteps.java` | Given/When/Then steps with JUnit assertions |
| `runner/TestRunner.java` | Cucumber JUnit runner |
| `utils/DriverFactory.java` | Creates and closes the ChromeDriver instance |

## Using the code

This repository contains the source files only, without a build file. To run the test, add the files to a Java project that has these dependencies:

- Selenium Java
- Cucumber Java and Cucumber JUnit
- JUnit 4

Then:

1. Put the feature file in `src/test/resources/features`, the path set in `TestRunner.java`.
2. Put the Java packages in `src/test/java`.
3. Replace the placeholder URL `https://yourbankapp.com/transfer` in `TransferPage.java` with your application's transfer page.
4. Run `TestRunner`. The HTML report is written to `target/cucumber-report.html`.

## Author

[BABOR-AIQA](https://github.com/BABOR-AIQA)
