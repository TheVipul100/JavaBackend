# Java Exception Handling: Days 46 to 48

Hands-on practice with Java exception handling: checked vs unchecked exceptions, `finally`, custom exceptions, multi-catch rules, and try-with-resources.

> **Requirements:** JDK 25. Some `Driver` classes use a non-public `static void main`, which is allowed from Java 25 (JEP 512). On older JDKs, add `public` to `main`.

## Project Structure

```
day46/
├── typesOfException/
│   └── Driver.java
├── invoiceGeneration/
│   ├── Driver.java
│   └── InvoiceService.java
└── calcDiscount/
    └── Driver.java

day47/
├── CustomException/
│   ├── Exceptions/
│   │   ├── FundTransferException.java
│   │   └── InsufficientBalance.java
│   ├── Driver.java
│   └── PaymentMgmt.java
└── AccountMgmt/
    ├── AccountMgmt.java
    └── Driver.java

day48/
└── examQuest/
    └── PracticeSets/
        ├── Demo.java
        ├── Q3/
        │   ├── Exceptions/
        │   │   ├── AccountLimitExceeded.java
        │   │   └── AccountNotFoundException.java
        │   ├── Account.java
        │   ├── Bank.java
        │   └── Driver.java
        ├── Q4/
        │   ├── Exceptions/
        │   │   ├── AppException.java
        │   │   └── DbException.java
        │   └── Practice.java
        └── Q5/
            └── Driver2.java
```

---

## Day 46: Types of Exceptions and `finally`

### `typesOfException/Driver.java`
Exceptions happen at **runtime**, but the compiler treats them in two groups:

| Type | Compiler behavior | Examples |
|---|---|---|
| **Checked** | Forces you to handle or declare them | `ClassNotFoundException`, `IOException`, `FileNotFoundException` |
| **Unchecked** (runtime) | Never forces handling | `ArithmeticException`, `NullPointerException` |

The demo opens an `ObjectInputStream` and calls `Class.forName(...)`, with catch blocks ordered **specific to general**: `ClassNotFoundException`, then `FileNotFoundException`, then `IOException`. `FileNotFoundException` is a subclass of `IOException`, so it must come first. Because the file path is empty, `FileNotFoundException` is thrown before `Class.forName` is reached.

### `invoiceGeneration/`: `InvoiceService.java` and `Driver.java`
Shows the `finally` block, which is meant for mandatory cleanup (closing a DB connection) whether or not an exception occurs.

Key point: `finally` does **not** run if the JVM stops first. `System.exit(0)` is called inside the `try`, so the output is:

```
Connected to Database/......
generating an invoice
```

`connection closed.....` is never printed. `System.exit()` and a JVM crash are the situations where `finally` is skipped.

### `calcDiscount/Driver.java`
Shows how `finally` interacts with a `return` value.

```
finalAmount = 100 - (100 * 10 / 100) = 90   // in try
finalAmount = 110                           // in finally
return finalAmount                          // 110
```

Output: `110`

- A `return` inside `try` copies the primitive value **before** `finally` runs, so a later reassignment would not change it.
- A `return` inside `finally` **overrides** everything. It is considered bad practice.

---

## Day 47: Custom Exceptions

### `CustomException/`: payment flow
```mermaid
classDiagram
    RuntimeException <|-- InsufficientBalance
    RuntimeException <|-- FundTransferException
```

| Class | Role |
|---|---|
| `InsufficientBalance` | Business exception thrown by `checkBalance` when `amount > balance` |
| `FundTransferException` | User-friendly exception the caller of `doPayment` actually sees |
| `PaymentMgmt` | Catches the low-level exception and **translates** it into a meaningful one |
| `Driver` | Handles the exception inside `main` so the program doesn't terminate abruptly |

Flow for `doPayment("324356", 1200)` with a hardcoded balance of 1000:

```
checkBalance -> throws InsufficientBalance
doPayment    -> catches it, throws FundTransferException (clear message)
main         -> catches Exception, prints stack trace to stdout, continues to "ENDS"
```

Takeaways:
- A custom exception gives a **business meaning** that `NullPointerException` or a plain `false` cannot.
- Extending `RuntimeException` makes it unchecked. Extending `Exception` makes it checked, and the compiler forces handling.
- `printStackTrace()` writes to stderr (red in the IDE), while `printStackTrace(System.out)` writes to stdout.

### `AccountMgmt/`: propagation through method calls
Call chain: `openAccount` -> `activateAccount` -> `checkAccountStatus(null)`.

- `checkAccountStatus` calls `accNo.startsWith("SBI")` on `null`, which throws a `NullPointerException`. It is caught inside the method, so the program prints `NullPointerException` and continues.
- Demonstrates the `throws` clause in a method signature, the `throw` keyword, and how an unhandled exception travels up to the caller, then `main`, then the JVM's default handler.
- Checked exceptions must be handled or declared at compile time. Unchecked ones never are.

---

## Day 48: Exam Practice Sets

### `Demo.java`: try-with-resources and suppressed exceptions
`Res.close()` throws `"close failed"`, and the try body throws `"work failed"`.

```
main report: work failed
stapled count: 1
stapled one: close failed
```

- The **original** exception (`work failed`) survives. The close failure is attached to it with `addSuppressed()` and read back with `getSuppressed()`.
- With a manual `finally`, an exception thrown in `finally` **replaces** the original and it is lost. This is why try-with-resources is preferred for cleanup.

### `Q3/`: Bank (business vs technical problems)
A `Bank` holds up to a fixed number of `Account` objects, with a maximum of **2 accounts per owner**.

| Situation | Exception | Type |
|---|---|---|
| Bank is full | `IllegalStateException` | Unchecked, a technical/state problem |
| Owner already has 2 accounts | `AccountLimitExceeded` | Checked, a business rule |
| Transfer from or to an unknown account | `AccountNotFoundException` | Checked, a business rule |
| `find(null)` | `IllegalArgumentException` | Unchecked, a bad argument |

Rule of thumb from the notes: **predictable problem -> `if` check, unpredictable problem -> `try-catch`.** Catching `ArrayIndexOutOfBoundsException` tells the user nothing, while a meaningful business exception does.

### `Q4/`: catch ordering and multi-catch
```mermaid
classDiagram
    Exception <|-- AppException
    AppException <|-- DbException
```

`Practice.java` throws `DbException` and catches `AppException`. The parent catch already covers the child.

| Code | Result |
|---|---|
| `catch (AppException \| DbException e)` | Compile error: multi-catch types must be **disjoint** |
| `catch (AppException e)` then `catch (DbException e)` | Compile error: the child catch is unreachable |
| `catch (DbException e)` then `catch (AppException e)` | Valid: child first, then parent |

Use a single parent catch when handling is identical. Use separate child-then-parent catches when the child needs its own handling.

### `Q5/Driver2.java`: menu-driven exception demo
A `while` loop with a menu (0 to 3) where each choice triggers a different exception:

| Choice | Behavior | Caught as |
|---|---|---|
| 1 | `Integer.parseInt("abc")` | `NumberFormatException` |
| 2 | Reads a divider, computes `50 / divider`, then writes `arr[5]` | `ArithmeticException` (divider 0) or `ArrayIndexOutOfBoundsException` |
| 3 | Calls `.length()` on `null` | `NullPointerException` (falls into `Exception`) |
| 0 | Sets `run = false` | exits the loop |
| other | `IllegalArgumentException` | wrong-choice message |

Key points:
- `sc.nextInt()` does **not** consume a bad token. Without `sx.next()` in the `InputMismatchException` catch, the loop repeats forever on the same bad input.
- `NumberFormatException` is a subclass of `IllegalArgumentException`, so it must be caught **before** it.
- The `Scanner` is opened with try-with-resources, so it is closed automatically.

---

## Concepts Covered

- Checked vs unchecked exceptions
- `try` / `catch` / `finally` and when `finally` does not run
- `return` behavior with `finally`
- Ordering of multiple catch blocks and the multi-catch (`|`) rules
- Custom exceptions (checked and unchecked) and exception translation
- `throw` vs `throws`
- Business vs technical exceptions
- try-with-resources, `addSuppressed()` and `getSuppressed()`
- Input validation inside a loop with `Scanner`

## How to Run

```bash
javac -d out $(find . -name "*.java")
java -cp out day47.CustomException.Driver
java -cp out day48.examQuest.PracticeSets.Q3.Driver
java -cp out day48.examQuest.PracticeSets.Q5.Driver2
```
