# Lab Task 08: Software Maintenance

UET Peshawar, Abbottabad Campus. Software Construction, 5th Semester Software Engineering, Fall 2026.

## Tasks

| Task | Package | Description |
|---|---|---|
| 1. Refactoring legacy code | `task1` | `ReportManager` with four smells removed |
| 2. Fail-fast, immutable boundaries | `task2` | `BankTransfer` record with guard clauses |
| 3. Structured tracing | `task3` | `PaymentProcessor` simulating SLF4J MDC with `try-finally` |
| 4. Automated quality gate | `task4` | JUnit 5 test for `OrderService` using Arrange-Act-Assert |

The task sheet numbers both of the last two tasks "3". The JUnit task is called Task 4 here.

### Task 1 fixes

1. Concatenation loop replaced with `String.join`.
2. `type` is checked with `Objects.requireNonNull`.
3. PDF/CSV conditionals replaced with the `ReportFormatter` interface and a map lookup.
4. Static `EmailClient` replaced with a `Notifier` injected through the constructor.

Behaviour changes from the legacy code: the output has no trailing comma, and an
unsupported type now throws an exception. The legacy code printed no report for it,
but could still send an email.

### Task 4 note

`OrderService` and its collaborators are a stand-in, because the Lab Manual code was
not part of the task sheet. The example VIP discount is 10%.

## Requirements

JDK 17 or later, and NetBeans with Maven support (Maven needs internet on the first build).

## Run in NetBeans

1. **File > Open Project**, then select the `Lab 08` folder.
2. Right-click the project and choose **Clean and Build**.
3. Open `Task1Main`, `Task2Main` or `Task3Main` and press **Shift+F6** (Run File).
4. For the tests, right-click the project and choose **Test** (Alt+F6).
   Open **Window > IDE Tools > Test Results** to see the results.

`Task2Main` intentionally ends with an uncaught `NullPointerException`, so NetBeans
reports a failed run. This is the expected fail-fast demonstration.

## Run from the command line

```bash
mvn clean test
mvn compile
java -cp target/classes pk.edu.uet.lab08.task1.Task1Main
java -cp target/classes pk.edu.uet.lab08.task2.Task2Main
java -cp target/classes pk.edu.uet.lab08.task3.Task3Main
```
