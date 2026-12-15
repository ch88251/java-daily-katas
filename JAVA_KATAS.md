# Java 21 Daily Katas — Volume 1

30 five-minute muscle-memory exercises for practical Java development. Focus on commonly used production code rather than complicated algorithmic puzzles. All exercises use standard Java 21 APIs, with no external dependencies or preview features. Solutions are intentionally omitted. Optional unit tests are outside the five-minute target.

## 30-day practice tracker

- [ ] 01 — Frequency Counter
- [ ] 02 — Remove Duplicates
- [ ] 03 — Group Employees
- [ ] 04 — Sort Employees
- [ ] 05 — Map Initialization
- [ ] 06 — Find Duplicate Entries
- [ ] 07 — Stack Operations
- [ ] 08 — Merge Maps
- [ ] 09 — Filter and Transform
- [ ] 10 — Partition Records
- [ ] 11 — Calculate Statistics
- [ ] 12 — Flatten Collections
- [ ] 13 — Find Maximum
- [ ] 14 — Optional Fallback
- [ ] 15 — Validated Record
- [ ] 16 — Switch Expression
- [ ] 17 — Sealed Interface
- [ ] 18 — Record Pattern Matching
- [ ] 19 — Text Blocks
- [ ] 20 — Sequenced Collections
- [ ] 21 — Read a File
- [ ] 22 — Write a File
- [ ] 23 — Directory Search
- [ ] 24 — Process a CSV File
- [ ] 25 — Atomic Counter
- [ ] 26 — Concurrent Map
- [ ] 27 — CompletableFuture
- [ ] 28 — Virtual Threads
- [ ] 29 — Date and Time
- [ ] 30 — Exception Handling

## Part 1 — Collections

### Kata 01 — Frequency Counter

**Practice:** `HashMap`, `Map.merge()`

Implement a method that counts occurrences of each word.

```java
Map<String, Integer> countWords(List<String> words)
```

Input: `List.of("java", "python", "java", "cpp", "java")`

Expected result: `{java=3, python=1, cpp=1}` (map order irrelevant).

Challenge: Use `Map.merge()` instead of checking whether a key exists.

### Kata 02 — Remove Duplicates

**Practice:** `LinkedHashSet`

```java
List<String> removeDuplicates(List<String> values)
```

Remove duplicates while preserving insertion order.

Input: `List.of("A", "B", "A", "C", "B", "D")`

Expected: `[A, B, C, D]`.

### Kata 03 — Group Employees

**Practice:** `HashMap`, `computeIfAbsent()`

```java
record Employee(String name, String department) {}

Map<String, List<Employee>> groupEmployees(List<Employee> employees)
```

Group employees by department. Example groups (showing names only):

```text
Engineering -> [Alice, Bob]
Finance     -> [David]
Marketing   -> [Susan]
```

Do not use streams; practice `computeIfAbsent()`.

### Kata 04 — Sort Employees

**Practice:** `Comparator`, method references

```java
record Employee(String name, double salary) {}

List<Employee> sortEmployees(List<Employee> employees)
```

Sort by salary descending, then name ascending when salaries are equal. Use `Comparator.comparingDouble()`, `reversed()` and `thenComparing()`.

### Kata 05 — Map Initialization

**Practice:** `Map.of()`, `getOrDefault()`

```java
String getStatusDescription(int statusCode)
```

Create a map of HTTP status codes and descriptions.

```text
200 -> OK
201 -> Created
400 -> Bad Request
404 -> Not Found
500 -> Internal Server Error
999 -> Unknown Status
```

### Kata 06 — Find Duplicate Entries

**Practice:** `HashSet`, `Set.add()`

```java
Set<Integer> findDuplicates(List<Integer> numbers)
```

Input: `List.of(1, 2, 3, 2, 4, 5, 3, 3)`

Expected set: `{2, 3}`.

Use the boolean return value of `Set.add()` to detect duplicates.

### Kata 07 — Stack Operations

**Practice:** `Deque`, `ArrayDeque`

Implement simple navigation history:

```java
public class NavigationHistory {
    public void visit(String page) {}
    public Optional<String> back() {}
    public Optional<String> current() {}
}
```

```text
visit("home")
visit("products")
visit("checkout")
current() -> checkout
back()    -> products
back()    -> home
```

When there is no previous page, return `Optional.empty()`.

### Kata 08 — Merge Maps

**Practice:** `Map.merge()`, `Map.forEach()`

```java
Map<String, Integer> mergeInventory(
        Map<String, Integer> first,
        Map<String, Integer> second)
```

Merge inventory maps, adding quantities for matching products.

```text
First:    {Laptop=5, Monitor=3}
Second:   {Laptop=2, Keyboard=4}
Expected: {Laptop=7, Monitor=3, Keyboard=4}
```

Do not modify either input map.

## Part 2 — Streams and Optional

### Kata 09 — Filter and Transform

**Practice:** `filter()`, `map()`, `toList()`

```java
record Employee(String name, double salary) {}

List<String> findHighEarners(List<Employee> employees)
```

Return an alphabetically sorted list of employee names whose salaries exceed $100,000. Use a single stream pipeline.

### Kata 10 — Partition Records

**Practice:** `Collectors.partitioningBy()`

```java
record TestResult(String testName, boolean passed) {}

Map<Boolean, List<TestResult>> partitionResults(List<TestResult> results)
```

Separate passing tests (`true`) from failing tests (`false`).

### Kata 11 — Calculate Statistics

**Practice:** `mapToInt()`, `summaryStatistics()`

```java
IntSummaryStatistics calculateStatistics(List<Integer> numbers)
```

Input: `List.of(10, 20, 30, 40, 50)`

| Statistic | Expected |
|---|---:|
| Count | 5 |
| Minimum | 10 |
| Maximum | 50 |
| Average | 30 |
| Sum | 150 |

### Kata 12 — Flatten Collections

**Practice:** `flatMap()`, `distinct()`

```java
List<String> flatten(List<List<String>> lists)
```

Flatten the lists, remove duplicates and sort alphabetically.

```java
List.of(
    List.of("Java", "Python"),
    List.of("Java", "C++"),
    List.of("JavaScript", "Python")
)
```

Expected: `[C++, Java, JavaScript, Python]`.

### Kata 13 — Find Maximum

**Practice:** `Stream.max()`, `Comparator`, `Optional`

```java
record Product(String name, double price) {}

Optional<Product> findMostExpensive(List<Product> products)
```

Return the most expensive product or an empty `Optional` if the list is empty.

### Kata 14 — Optional Fallback

**Practice:** `Optional.ofNullable()`, `filter()`, `map()`, `orElse()`

```java
String normalizeUsername(String username)
```

```text
"  Charles  " -> "charles"
null          -> "anonymous"
""            -> "anonymous"
"   "         -> "anonymous"
"ADMIN"       -> "admin"
```

Implement without an `if` statement. Use `Locale.ROOT` when converting to lowercase.

## Part 3 — Modern Java

### Kata 15 — Validated Record

**Practice:** Records, compact constructors, `Objects.requireNonNull()`

```java
public record Customer(UUID id, String name, String email) {
}
```

Implement a compact constructor that rejects null fields and blank names or email addresses. Strip leading and trailing whitespace from the name and email.

### Kata 16 — Switch Expression

**Practice:** Enums, switch expressions

```java
enum Priority { LOW, MEDIUM, HIGH, CRITICAL }

Duration getTimeout(Priority priority)
```

| Priority | Timeout |
|---|---:|
| LOW | 60 seconds |
| MEDIUM | 30 seconds |
| HIGH | 10 seconds |
| CRITICAL | 5 seconds |

Use a switch expression instead of a traditional switch statement.

### Kata 17 — Sealed Interface

**Practice:** Sealed interfaces, records, exhaustive switches

Create a sealed interface called `Notification` permitting three implementations:

```java
record EmailNotification(String email, String message) {}
record SmsNotification(String phone, String message) {}
record PushNotification(String deviceId, String message) {}
```

Make each record implement the interface. Implement:

```java
String describe(Notification notification)
```

Use pattern matching with a switch expression, without a `default` branch.

### Kata 18 — Record Pattern Matching

**Practice:** Java 21 record patterns

```java
record Address(String city, String state) {}
record Customer(String name, Address address) {}

String describe(Object object)
```

Use nested record pattern matching with `instanceof` to extract the customer's name, city and state.

Expected example: `Charles lives in Colorado Springs, CO`.

Return `"Unknown object"` for other types.

### Kata 19 — Text Blocks

**Practice:** Text blocks, `String.formatted()`

```java
String createJson(String name, String department)
```

Expected example:

```json
{
    "name": "Alice",
    "department": "Engineering"
}
```

Use a text block and `formatted()`. Assume arguments do not contain characters requiring JSON escaping. In production, use a JSON serialization library.

### Kata 20 — Sequenced Collections

**Practice:** Java 21 `SequencedCollection`

```java
public class RecentMessages {
    private final List<String> messages = new ArrayList<>();

    public void add(String message) {}
    public String newest() {}
    public String oldest() {}
    public List<String> newestFirst() {}
}
```

Practice `addLast()`, `getFirst()`, `getLast()` and `reversed()`. Return an independent list from `newestFirst()`. Assume the collection is nonempty when retrieving the oldest or newest message.

## Part 4 — File and I/O

### Kata 21 — Read a File

**Practice:** `Path`, `Files.readAllLines()`

```java
List<String> readNonEmptyLines(Path path) throws IOException
```

Read a text file, strip whitespace from each line and return only nonblank lines.

### Kata 22 — Write a File

**Practice:** `Files.writeString()`, `StandardOpenOption`

```java
void appendLog(Path path, String message) throws IOException
```

Append a timestamped message to a log file. Create the file if it does not exist. Do not overwrite existing content.

```text
2026-12-14T18:00:00 Application started
2026-12-14T18:01:00 Connection established
```

### Kata 23 — Directory Search

**Practice:** `Files.walk()`, try-with-resources

```java
List<Path> findJavaFiles(Path directory) throws IOException
```

Recursively search a directory and return all regular files ending in `.java`. Ensure the stream returned by `Files.walk()` is properly closed.

### Kata 24 — Process a CSV File

**Practice:** `Files.lines()`, streams, records

Given a simple CSV file without a header:

```csv
Alice,Engineering
Bob,Finance
Susan,Marketing
```

```java
record Employee(String name, String department) {}

List<Employee> readEmployees(Path path) throws IOException
```

Convert each line into an `Employee` record. Close the file stream. Assume the CSV does not contain quoted or embedded commas.

## Part 5 — Concurrency

### Kata 25 — Atomic Counter

**Practice:** `AtomicInteger`

Implement a thread-safe request counter.

```java
public class RequestCounter {
    public int increment() {}
    public int decrement() {}
    public int getCount() {}
    public void reset() {}
}
```

Do not use the `synchronized` keyword.

### Kata 26 — Concurrent Map

**Practice:** `ConcurrentHashMap`, atomic map operations

```java
public class RequestMetrics {
    public void recordRequest(String endpoint) {}
    public int getRequestCount(String endpoint) {}
}
```

Multiple threads must be able to record requests concurrently without losing increments.

```text
recordRequest("/customers")
recordRequest("/vehicles")
recordRequest("/customers")
getRequestCount("/customers") -> 2
getRequestCount("/vehicles")  -> 1
getRequestCount("/unknown")   -> 0
```

### Kata 27 — CompletableFuture

**Practice:** `supplyAsync()`, `thenCombine()`

Given two methods:

```java
String getCustomerName() {
    return "Alice";
}

double getAccountBalance() {
    return 1500.00;
}
```

Execute both asynchronously and combine their results into one string.

Expected: `Alice has a balance of $1500.00`.

Use `CompletableFuture` and retrieve the combined result with `join()`.

### Kata 28 — Virtual Threads

**Practice:** Java 21 virtual threads, `ExecutorService`, `Callable`

Create ten tasks that each simulate an I/O operation by sleeping for one second. Each returns a string such as `Task 1 completed`.

Execute all ten tasks using:

```java
Executors.newVirtualThreadPerTaskExecutor()
```

Retrieve and print each result. Use try-with-resources to manage the executor. Verify that total execution time is approximately one second rather than ten seconds.

## Part 6 — Everyday Java

### Kata 29 — Date and Time

**Practice:** `LocalDate`, `ChronoUnit`, `DateTimeFormatter`

```java
long daysUntil(LocalDate targetDate)
String formatDate(LocalDate date)
```

Calculate the days from today to the target date and format a date in the following style:

```text
2026-12-14 -> December 14, 2026
```

Use `Locale.US` for the formatter.

### Kata 30 — Exception Handling

**Practice:** Custom exceptions, defensive programming

```java
public class InsufficientFundsException extends RuntimeException {
}
```

```java
public class BankAccount {
    private BigDecimal balance;

    public BankAccount(BigDecimal balance) {}
    public void withdraw(BigDecimal amount) {}
    public BigDecimal getBalance() {}
}
```

Reject null, zero or negative withdrawal amounts. Reject null or negative initial balances. Throw `InsufficientFundsException` when the withdrawal exceeds the available balance. Use `BigDecimal.compareTo()` and `subtract()`.

## Recommended daily practice routine

The real benefit of a coding kata comes from repetition, not simply completing it once.

| Round | Objective |
|---|---|
| First | Implement the exercise, consulting Java documentation if necessary. |
| Second | Implement it from memory. |
| Third | Complete it in under five minutes. |
| Fourth | Write it without IDE autocomplete. |
| Fifth | Implement it using an alternative approach where appropriate. |

## Suggested project structure

Create a dedicated Java 21 Gradle project named `java-katas`. Treat each kata as an independent exercise; repeated record names can be nested within kata classes or placed in separate packages.

```text
java-katas/
├── build.gradle
├── settings.gradle
└── src/
    ├── main/java/com/katas/
    │   ├── collections/
    │   ├── streams/
    │   ├── modernjava/
    │   ├── io/
    │   ├── concurrency/
    │   └── fundamentals/
    └── test/java/com/katas/
        ├── collections/
        ├── streams/
        ├── modernjava/
        ├── io/
        ├── concurrency/
        └── fundamentals/
```

After completing these exercises, repeat them for another 30 days before moving on to Volume 2: generics, functional interfaces, socket programming, NIO buffers, caching, resource management and common design patterns.

The ultimate goal is for constructs such as `computeIfAbsent()`, `CompletableFuture`, stream pipelines, record patterns and try-with-resources to become as natural to write as a basic `for` loop.
