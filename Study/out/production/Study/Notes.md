## What are features added to Java 8?

Java 8 introduced several major features and enhancements to the Java programming language and platform. Key features include:

1. **Lambda Expressions**
   - Enables functional programming by allowing you to write anonymous functions (functions without names).
   - Example: `(a, b) -> a + b`

2. **Functional Interfaces**
   - An interface with a single abstract method, used primarily with lambda expressions.
   - Example: `Runnable`, `Callable`, `Comparator`.

3. **Stream API**
   - Provides a new abstraction to process sequences of elements (collections) in a functional style (filter, map, reduce, etc.).
   - Example: `list.stream().filter(x -> x > 10).collect(Collectors.toList());`

4. **Default and Static Methods in Interfaces**
   - Allows interfaces to have default implementations and static methods.
   - Example: `default void log(String msg) { ... }`

5. **java.time Package (Date and Time API)**
   - A comprehensive and modern API for date, time, duration, and time zones.
   - Example: `LocalDate`, `LocalTime`, `LocalDateTime`, `ZonedDateTime`.

6. **Optional Class**
   - A container object which may or may not contain a non-null value, used to avoid null pointer exceptions.
   - Example: `Optional<String> name = Optional.of("Java");`

7. **Nashorn JavaScript Engine**
   - A new lightweight, high-performance JavaScript runtime integrated with the JVM.

8. **Parallel Array Operations**
   - Methods like `parallelSort` for arrays to leverage multi-core architectures.

9. **Collectors and Collectors Utility**
   - Utility classes for collecting stream results into collections, strings, maps, etc.

10. **Improvements to Concurrency API**
    - New classes like `CompletableFuture` and enhancements to existing concurrency utilities.

---

These features made Java 8 a significant release, enabling more concise, readable, and efficient code, especially for data processing and functional programming paradigms.

## What is Java Garbage Collection?


***

# ✅ **Java Garbage Collection — Complete but Concise Revision Notes**

Java uses **automatic garbage collection (GC)** inside the **JVM** to free memory by removing objects that are **no longer reachable**.

GC works primarily using **generational collection** + **mark-and-sweep** + **compaction** depending on the collector used.

***

# 1) 🔥 **Memory Structure (Heap layout)**

### **1. Young Generation**

*   Where new objects are allocated.
*   Fast to collect.
*   Divided into:
    *   **Eden**
    *   **Survivor S0**
    *   **Survivor S1**
*   Uses **Minor GC**.

### **2. Old (Tenured) Generation**

*   Long‑lived objects promoted here from Young Gen.
*   Uses **Major GC / Full GC**.

### **3. Metaspace**

*   Stores class metadata (replaced PermGen from Java 8).
*   Not garbage-collected like heap.

***

# 2) ⚙️ **Garbage Collection Phases**

## **a. Mark**

GC identifies **reachable/live** objects via GC roots:

*   Local variables
*   Active threads
*   Static fields
*   JNI references

## **b. Sweep**

*   Unreachable objects are removed.
*   Memory reclaimed.

## **c. Compact**

*   Moves objects together to eliminate fragmentation.
*   Only some collectors do compaction.

***

# 3) 🚀 **Minor GC (Young GC)** — Fast

Process:

1.  New objects go to **Eden**.
2.  When Eden is full → Minor GC.
3.  Live objects move:
    *   Eden → Survivor S0
    *   S0 ↔ S1 swap every cycle
4.  Objects that survive enough cycles → **promoted to Old Gen**.

Minor GC **does NOT** impact Old Gen.

***

# 4) 🧓 **Major GC / Full GC**

*   Occurs in Old Generation.
*   Slower than Minor GC.
*   Can **stop-the-world (STW)** depending on collector.

Triggers:

*   Old Gen fills up
*   System.gc()
*   Major compaction needed

***

# 5) 🧹 **Types of Garbage Collectors (JDK 8 → 21)**

Here are **all mainstream GC algorithms** Java uses.

***

# 5.1 **Serial GC** (Single-threaded)

**Use in:** Small apps, embedded devices  
**Flags:**

```bash
-XX:+UseSerialGC
```

*   Single-threaded Young + Old GC.
*   Causes noticeable pause times.
*   Simple & low memory footprint.

***

# 5.2 **Parallel GC** (Throughput Collector)

**Use in:** High-performance, multi-core servers  
**Flags:**

```bash
-XX:+UseParallelGC
```

*   Multi-threaded Minor and Major GC.
*   **Goal:** Max throughput.
*   Pauses are longer than newer GCs.

***

# 5.3 **CMS (Concurrent Mark Sweep)** ❌ *Deprecated since Java 9*

**Flags:**

```bash
-XX:+UseConcMarkSweepGC
```

*   Mostly concurrent, reduces pause times.
*   No compaction → fragmentation possible.
*   Removed in newer Java versions.

***

# 5.4 **G1 GC (Default since Java 9)**

**Use in:** Large heaps with predictable low pauses  
**Flags:**

```bash
-XX:+UseG1GC
```

### Key Features:

*   Heap divided into many **regions** (not Eden/Survivor/Old fixed).
*   Performs:
    *   Young GC
    *   Concurrent marking
    *   Mixed GC (young + old)
*   **Goal:** Meet pause-time target (`-XX:MaxGCPauseMillis`).

### Does Compaction?

✔ Yes — region-based compaction.

***

# 5.5 **ZGC (Z Garbage Collector)** — Ultra-low pause

**Pause time:** < 1–2 ms (regardless of heap size).  
**Use in:** Large-scale services requiring minimal pause.

**Flags:**

```bash
-XX:+UseZGC
```

Features:

*   Works concurrently with application threads.
*   Region-based, colored pointers, load barriers.
*   Supports multi-terabyte heaps.

***

# 5.6 **Shenandoah GC** (RedHat/Oracle builds)

**Goal:** Pause times < 10 ms.

**Flags:**

```bash
-XX:+UseShenandoahGC
```

Features:

*   Region-based like G1.
*   Uses **concurrent evacuation**.

***

# 6) 💡 **GC Algorithms Summary Table**

| GC Type    | Young Gen        | Old Gen           | Compaction | Pause Time | Best For                |
| ---------- | ---------------- | ----------------- | ---------- | ---------- | ----------------------- |
| Serial     | STW              | STW               | Yes        | High       | Small systems           |
| Parallel   | Parallel STW     | Parallel STW      | Yes        | Medium     | Throughput apps         |
| CMS        | Parallel         | Concurrent        | No         | Low        | Legacy low-pause apps   |
| G1         | Parallel         | Mostly concurrent | Yes        | Low        | Default general-purpose |
| ZGC        | Fully concurrent | Fully concurrent  | Yes        | Ultra-low  | Huge heaps              |
| Shenandoah | Fully concurrent | Fully concurrent  | Yes        | Ultra-low  | Large heaps             |

***

# 7) 🎯 **Promotion & Allocation Rules**

*   New objects → Eden.
*   After each Minor GC → move to Survivor.
*   After enough Survivor cycles → promote to Old Gen.
    *   Controlled by:
            -XX:MaxTenuringThreshold

***

# 8) 🔒 **Stop-the-World (STW)**

STW pauses occur during:

*   Root scanning
*   Certain phases of marking
*   Final SATB barrier (G1)
*   Compaction (except ZGC/Shenandoah)

Modern collectors minimize these pauses.

***

# 9) ⚠️ **Full GC**

Triggered when:

*   Old Gen fills up
*   Promotion failure (survivor cannot fit)
*   System.gc() called (unless disabled)
*   Metaspace full

`Full GC` is the **slowest** and should be avoided.

***

# 10) 🌡️ **Tuning Basics**

### Throughput Focus

```bash
-XX:+UseParallelGC
```

### Low Pause Focus

```bash
-XX:+UseG1GC
```

### Ultra-Low Pause (microservices)

```bash
-XX:+UseZGC
```

### Disable explicit GC calls

```bash
-XX:+DisableExplicitGC
```

***

# How to Configure Garbage Collection (GC) in Java?

You can configure the Java Garbage Collector (GC) using JVM command-line options. These options are set when starting your Java application (e.g., in your run script, build tool, or command line).

### 1. **Choose a GC Algorithm**

- **Serial GC** (single-threaded, for small apps):
  ```bash
  java -XX:+UseSerialGC -jar yourapp.jar
  ```
- **Parallel GC** (default in Java 8, throughput focus):
  ```bash
  java -XX:+UseParallelGC -jar yourapp.jar
  ```
- **G1 GC** (default since Java 9, low-pause):
  ```bash
  java -XX:+UseG1GC -jar yourapp.jar
  ```
- **ZGC** (ultra-low pause, Java 11+):
  ```bash
  java -XX:+UseZGC -jar yourapp.jar
  ```
- **Shenandoah GC** (ultra-low pause, Java 12+/RedHat):
  ```bash
  java -XX:+UseShenandoahGC -jar yourapp.jar
  ```

### 2. **Tune GC Behavior**

- **Set maximum pause time (G1 example):**
  ```bash
  java -XX:+UseG1GC -XX:MaxGCPauseMillis=200 -jar yourapp.jar
  ```
- **Set heap size:**
  ```bash
  java -Xms512m -Xmx2g -jar yourapp.jar
  ```
- **Disable explicit GC calls:**
  ```bash
  java -XX:+DisableExplicitGC -jar yourapp.jar
  ```
- **Print GC logs:**
  ```bash
  java -Xlog:gc* -jar yourapp.jar      # Java 9+
  java -verbose:gc -XX:+PrintGCDetails -jar yourapp.jar   # Java 8
  ```

### 3. **Example: Configure G1 GC with 1GB heap and 100ms pause target**

```bash
java -XX:+UseG1GC -Xms1g -Xmx1g -XX:MaxGCPauseMillis=100 -jar yourapp.jar
```

### 4. **Where to put these options?**
- In your deployment scripts (shell, batch, etc.)
- In your IDE's run configuration (e.g., IntelliJ IDEA: Run/Debug Configurations → VM options)
- In build tools (Maven, Gradle) via plugin configuration
- In container orchestrators (Kubernetes, Docker) as `JAVA_OPTS` or `CMD`/`ENTRYPOINT` args

---

**Summary Table:**

| GC Type      | JVM Option                |
|--------------|--------------------------|
| Serial       | -XX:+UseSerialGC         |
| Parallel     | -XX:+UseParallelGC       |
| G1           | -XX:+UseG1GC             |
| ZGC          | -XX:+UseZGC              |
| Shenandoah   | -XX:+UseShenandoahGC     |

---

**Tip:** Always test GC settings under real workloads to find the best configuration for your application.

## Heap vs Stack memory in Java

Here’s a **clean, crisp, revision‑friendly** explanation of **Heap vs Stack memory in Java** + a compact list of **JVM features**.  
Perfect for interviews and fast recall.

***

# 🧠 **Heap vs Stack Memory in Java**

## 🔷 **1. Stack Memory**

**Used for:**

*   Method calls
*   Local variables
*   Primitive values (`int`, `double`, `boolean`, etc.)
*   Object references (but not the actual objects)

### ✔ Characteristics

*   **Follows LIFO (Last In First Out)**
*   Each thread gets its **own stack** (thread‑safe)
*   Memory is automatically allocated & deallocated when a method ends
*   Fast access
*   Stores:
    *   method frames
    *   return addresses
    *   local variables
    *   references to heap objects

### ⚠ Limitations

*   Limited memory size → **StackOverflowError** if deep recursion
*   Cannot store large data (only references, not objects)

***

## 🔶 **2. Heap Memory**

**Used for:**

*   All **objects** (`new`)
*   All **arrays**
*   Class instances
*   Instance variables

### ✔ Characteristics

*   Shared by **all threads**
*   Managed by **Garbage Collector**
*   Slower to access than stack
*   Divided into:
    *   **Young Generation (Eden, Survivor S0/S1)**
    *   **Old/Tenured Generation**
    *   **Metaspace** (stores class metadata, since Java 8)

### ⚠ Issues

*   Can cause **OutOfMemoryError: Java Heap Space**
*   GC pauses if heap is large (depends on GC type)

***

# 🔥 **Heap vs Stack — Quick Comparison Table**

| Feature       | Stack Memory                  | Heap Memory                      |
| ------------- | ----------------------------- | -------------------------------- |
| Stores        | Primitives + references       | Actual objects + arrays          |
| Managed by    | JVM automatically via LIFO    | GC (mark-sweep-compact etc.)     |
| Speed         | Very fast                     | Slower                           |
| Thread safety | Each thread has its own stack | Shared across threads            |
| Lifetime      | Until method ends             | Until object becomes unreachable |
| Errors        | StackOverflowError            | OutOfMemoryError                 |
| Flexibility   | Fixed size per thread         | Large, dynamic allocation        |

***

# 🧩 **How Stack & Heap Work Together**

Example:

```java
int x = 10;       // stack (primitive)
Person p = new Person();  // p is in stack, object is in heap
```

*   `p` (reference) stored in **stack**
*   actual `Person` object stored in **heap**

***

# 🚀 JVM Features (High‑Quality Revision Notes)

The **Java Virtual Machine (JVM)** provides the runtime environment for executing Java bytecode.

## 1️⃣ **Platform Independence**

*   Write Once, Run Anywhere (WORA)
*   Compiles to **bytecode**, not machine code

## 2️⃣ **Automatic Memory Management**

*   Garbage Collection (minor, major GC)
*   Memory areas:
    *   Heap
    *   Stack
    *   PC Register
    *   Native Method Stack
    *   Metaspace

## 3️⃣ **Class Loader System**

*   Loads `.class` files at runtime
*   Types:
    *   Bootstrap
    *   Extension
    *   Application
    *   Custom loaders

## 4️⃣ **Execution Engine**

*   Interprets or JIT compiles bytecode
*   Components:
    *   Interpreter
    *   JIT Compiler
    *   HotSpot optimizations

## 5️⃣ **Just-In-Time (JIT) Compilation**

*   Converts frequently used bytecode into machine code
*   Improves performance using:
    *   inlining
    *   escape analysis
    *   dead code elimination

## 6️⃣ **Security**

*   Bytecode verifier
*   Classloader sandbox
*   Security Manager

## 7️⃣ **Multithreading Support**

*   Native thread scheduling
*   Thread isolation (separate stack per thread)

## 8️⃣ **Garbage Collection Support**

Includes the following collectors:

### ✔ Serial GC

### ✔ Parallel GC

### ✔ CMS (deprecated)

### ✔ G1 GC (default from Java 9)

### ✔ ZGC (near-zero pause)

### ✔ Shenandoah GC

## 9️⃣ **Exception Handling**

*   Built-in runtime exception system
*   Stack traces for debugging

## 🔟 **Native Method Interface (JNI)**

*   Allows Java to interact with C/C++ libraries

***

# 🎯 In One Sentence

*   **Stack** = fast, thread-local, stores local variables & references.
*   **Heap** = shared, stores objects, cleaned by GC.
*   **JVM** = platform-independent engine with GC, class loading, JIT, thread model, and runtime security.

---

## How to Find the Second Largest Salary in SQL

**Query:**
```sql
SELECT MAX(salary) AS second_highest_salary
FROM employees
WHERE salary < (SELECT MAX(salary) FROM employees);
```
- This finds the maximum salary that is less than the overall maximum (i.e., the second largest).
- Works even if there are duplicate salaries.

**Alternative (using LIMIT/OFFSET, MySQL):**
```sql
SELECT DISTINCT salary
FROM employees
ORDER BY salary DESC
LIMIT 1 OFFSET 1;
```
- Gets the second unique highest salary directly.

---

## Second Largest Element in Array (Java Streams)

**Code:**
```java
import java.util.*;

int[] arr = {5, 2, 8, 7, 8, 3};
OptionalInt secondLargest = Arrays.stream(arr)
    .distinct()
    .boxed()
    .sorted(Comparator.reverseOrder())
    .skip(1)
    .mapToInt(Integer::intValue)
    .findFirst();

if (secondLargest.isPresent()) {
    System.out.println("Second largest: " + secondLargest.getAsInt());
} else {
    System.out.println("No second largest element");
}
```
- `distinct()` removes duplicates.
- `sorted(Comparator.reverseOrder())` sorts descending.
- `skip(1)` skips the largest.
- `findFirst()` gets the second largest if present.

---

## Second Highest Frequency Character in a String (Java)

**Code:**
```java
import java.util.*;

String s = "aabbbccdeee";
Map<Character, Integer> freq = new HashMap<>();
for (char c : s.toCharArray()) freq.put(c, freq.getOrDefault(c, 0) + 1);

List<Map.Entry<Character, Integer>> list = new ArrayList<>(freq.entrySet());
list.sort((a, b) -> b.getValue().compareTo(a.getValue()));

if (list.size() >= 2) {
    int first = list.get(0).getValue();
    for (Map.Entry<Character, Integer> entry : list) {
        if (entry.getValue() < first) {
            System.out.println("Second highest frequency character: " + entry.getKey() + " (" + entry.getValue() + ")");
            break;
        }
    }
} else {
    System.out.println("No second highest frequency character");
}
```
- Counts frequency of each character.
- Sorts by frequency descending.
- Finds the first character with frequency less than the highest (handles ties).

---

These are the most concise and robust ways to solve each problem for interviews and practical coding.

## Java Streams: Detailed .collect(Collectors.*) Examples

See code in `JavaImplementation.java` (method: `collectorsExamples()`) for practical usage.

### 1. **Collectors.toList()**
- Collects stream elements into a `List`.
- Example:
  ```java
  List<String> list = words.stream().collect(Collectors.toList());
  // Output: [apple, banana, cherry, apple, banana]
  ```

### 2. **Collectors.toSet()**
- Collects stream elements into a `Set` (removes duplicates).
- Example:
  ```java
  Set<String> set = words.stream().collect(Collectors.toSet());
  // Output: [banana, cherry, apple]
  ```

### 3. **Collectors.toMap()**
- Collects elements into a `Map`.
- Example:
  ```java
  Map<String, Integer> map = words.stream().collect(
      Collectors.toMap(w -> w, String::length, (v1, v2) -> v1));
  // Output: {banana=6, cherry=6, apple=5}
  ```
- The third argument resolves duplicate keys.

### 4. **Collectors.joining()**
- Concatenates stream elements into a single `String` with a delimiter.
- Example:
  ```java
  String joined = words.stream().collect(Collectors.joining(", "));
  // Output: apple, banana, cherry, apple, banana
  ```

### 5. **Collectors.counting()**
- Counts the number of elements in the stream.
- Example:
  ```java
  long count = words.stream().collect(Collectors.counting());
  // Output: 5
  ```

### 6. **Collectors.groupingBy()**
- Groups elements by a classifier function.
- Example:
  ```java
  Map<Integer, List<String>> grouped = words.stream().collect(
      Collectors.groupingBy(String::length));
  // Output: {5=[apple], 6=[banana, cherry, banana]}
  ```

### 7. **Collectors.groupingBy() with downstream**
- Groups and collects into a different type (e.g., Set).
- Example:
  ```java
  Map<Integer, Set<String>> groupedSet = words.stream().collect(
      Collectors.groupingBy(String::length, Collectors.toSet()));
  // Output: {5=[apple], 6=[banana, cherry]}
  ```

### 8. **Collectors.partitioningBy()**
- Splits elements into two groups based on a predicate.
- Example:
  ```java
  Map<Boolean, List<String>> partitioned = words.stream().collect(
      Collectors.partitioningBy(w -> w.length() > 5));
  // Output: {false=[apple], true=[banana, cherry, banana]}
  ```

### 9. **Collectors.maxBy() / minBy()**
- Finds the max/min element by a comparator.
- Example:
  ```java
  Optional<String> max = words.stream().collect(
      Collectors.maxBy(Comparator.comparingInt(String::length)));
  // Output: cherry (or banana)
  ```

### 10. **Collectors.summingInt() / averagingInt()**
- Sums or averages an int property.
- Example:
  ```java
  int sum = words.stream().collect(Collectors.summingInt(String::length));
  double avg = words.stream().collect(Collectors.averagingInt(String::length));
  // Output: sum=28, avg=5.6
  ```

### 11. **Collectors.summarizingInt()**
- Returns statistics (count, sum, min, avg, max).
- Example:
  ```java
  IntSummaryStatistics stats = words.stream().collect(Collectors.summarizingInt(String::length));
  // Output: IntSummaryStatistics{count=5, sum=28, min=5, average=5.600000, max=6}
  ```

---

**Reference:** See `JavaImplementation.java` → `collectorsExamples()` for runnable code and output.

## More Details: synchronized, volatile, transient, @Transactional, Transaction Propagation, Isolation Levels

### synchronized
- Used to ensure that only one thread can access a block/method at a time.
- Can be applied to methods or code blocks.
- Prevents race conditions and ensures thread safety.
- Locks can be on the object (`this`) or on a class (static methods).
- Drawback: Can cause contention and reduce performance if overused.

**Example:**
```java
public synchronized void increment() { count++; }
public void increment() { synchronized(this) { count++; } }
```

### volatile
- Used for variables that may be accessed by multiple threads.
- Guarantees visibility: changes to a volatile variable are immediately visible to other threads.
- Does NOT guarantee atomicity (use Atomic classes for that).
- Useful for flags, simple state variables.

**Example:**
```java
private volatile boolean running = true;
public void stop() { running = false; }
```

### transient
- Used to mark fields that should NOT be serialized.
- When an object is serialized, transient fields are skipped.
- Useful for sensitive data (passwords), or fields that can be recalculated.

**Example:**
```java
class User implements Serializable {
    private String name;
    private transient String password;
}
```

### @Transactional (Spring)
- Annotation to manage transactions declaratively in Spring.
- Can be applied at class or method level.
- Controls commit/rollback, propagation, isolation, read-only, timeout, etc.
- By default, rolls back on unchecked exceptions.

**Example:**
```java
@Transactional
public void transferMoney() { /* ... */ }
```

---

## Transaction Propagation Types (Spring)

Defines how transactions behave when a method is called within another transaction.

| Propagation Type | Description |
|------------------|-------------|
| REQUIRED         | Joins existing or creates new if none (default) |
| REQUIRES_NEW     | Suspends existing, always creates new |
| SUPPORTS         | Joins if exists, else non-transactional |
| NOT_SUPPORTED    | Runs non-transactionally, suspends existing |
| MANDATORY        | Must run in existing transaction, else error |
| NEVER            | Must run non-transactionally, else error |
| NESTED           | Runs in nested transaction if exists, else new |

**Example:**
```java
@Transactional(propagation = Propagation.REQUIRES_NEW)
public void saveData() { /* ... */ }
```

---

## Transaction Isolation Levels (Spring/JDBC)

Defines how/when changes made by one transaction become visible to others.

| Isolation Level      | Description | Prevents |
|---------------------|-------------|----------|
| DEFAULT             | Uses DB default |
| READ_UNCOMMITTED    | Allows dirty reads, non-repeatable reads, phantom reads | None |
| READ_COMMITTED      | Prevents dirty reads | Dirty reads |
| REPEATABLE_READ     | Prevents dirty and non-repeatable reads | Dirty/non-repeatable reads |
| SERIALIZABLE        | Strictest, full isolation | Dirty/non-repeatable/phantom reads |

**Example:**
```java
@Transactional(isolation = Isolation.REPEATABLE_READ)
public void processOrder() { /* ... */ }
```

---

## Transaction Propagation Example (Spring)

**Example: Using different propagation types**
```java
@Service
public class BankService {
    @Transactional(propagation = Propagation.REQUIRED)
    public void transferMoney() {
        // This method will join an existing transaction or create a new one if none exists
        debitAccount();
        creditAccount();
    }

    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public void debitAccount() {
        // This method always runs in a new transaction, suspending any existing one
    }

    @Transactional(propagation = Propagation.SUPPORTS)
    public void creditAccount() {
        // This method will join an existing transaction if present, else run non-transactionally
    }
}
```
- `REQUIRED`: Joins or creates a transaction.
- `REQUIRES_NEW`: Always creates a new transaction.
- `SUPPORTS`: Joins if exists, else non-transactional.

---

## Transaction Isolation Example (Spring)

**Example: Using different isolation levels**
```java
@Service
public class OrderService {
    @Transactional(isolation = Isolation.READ_COMMITTED)
    public void placeOrder() {
        // Prevents dirty reads
    }

    @Transactional(isolation = Isolation.REPEATABLE_READ)
    public void updateOrder() {
        // Prevents dirty and non-repeatable reads
    }

    @Transactional(isolation = Isolation.SERIALIZABLE)
    public void processBatch() {
        // Highest isolation, prevents dirty, non-repeatable, and phantom reads
    }
}
```
- `READ_COMMITTED`: Prevents dirty reads.
- `REPEATABLE_READ`: Prevents dirty and non-repeatable reads.
- `SERIALIZABLE`: Full isolation.

---

## Details: Dirty Reads, Non-Repeatable Reads, and Phantom Reads

### Dirty Read
- Occurs when a transaction reads data written by another transaction that has not yet been committed.
- If the other transaction rolls back, the first transaction has read invalid ("dirty") data.
- **Prevention:** Use `READ_COMMITTED` or higher isolation.

**Example:**
1. Transaction A updates a row but does not commit.
2. Transaction B reads the updated value (dirty read).
3. Transaction A rolls back. Transaction B has read data that never really existed.

### Non-Repeatable Read
- Occurs when a transaction reads the same row twice and gets different values because another transaction modified and committed the row in between the reads.
- **Prevention:** Use `REPEATABLE_READ` or higher isolation.

**Example:**
1. Transaction A reads a row.
2. Transaction B updates and commits the same row.
3. Transaction A reads the row again and sees a different value.

### Phantom Read
- Occurs when a transaction re-executes a query returning a set of rows that satisfy a condition and finds that the set has changed due to another recently-committed transaction (new rows inserted or deleted).
- **Prevention:** Use `SERIALIZABLE` isolation.

**Example:**
1. Transaction A queries for all rows where `status = 'active'`.
2. Transaction B inserts a new row with `status = 'active'` and commits.
3. Transaction A re-executes the query and sees the new row (phantom row).

---

**Summary Table:**
| Isolation Level      | Dirty Read | Non-Repeatable Read | Phantom Read |
|---------------------|:----------:|:-------------------:|:------------:|
| READ_UNCOMMITTED    |    Yes     |        Yes          |     Yes      |
| READ_COMMITTED      |    No      |        Yes          |     Yes      |
| REPEATABLE_READ     |    No      |        No           |     Yes      |
| SERIALIZABLE        |    No      |        No           |     No       |

## How Are Isolation Levels (Repeatable Read, etc.) Implemented Internally? (Flow, Not Code)

### READ UNCOMMITTED
- No locks are placed on data for read operations.
- Transactions can read uncommitted changes from other transactions (dirty reads).
- Fastest, but least safe.

### READ COMMITTED
- Shared/read locks are acquired when reading data and released immediately after the read.
- Prevents dirty reads: a transaction only sees committed data.
- Non-repeatable reads and phantom reads are still possible.

### REPEATABLE READ
- Shared/read locks are held on all data read by a transaction until it completes (commit/rollback).
- Prevents dirty and non-repeatable reads: once a row is read, it cannot be changed by other transactions until the current transaction ends.
- Phantom reads are still possible (new rows matching a query can appear).
- Some databases (like MySQL InnoDB) use multi-version concurrency control (MVCC) to provide repeatable reads without locking every row.

### SERIALIZABLE
- Highest isolation: transactions are executed as if they were serial (one after another).
- Range locks or predicate locks are used to prevent other transactions from inserting, updating, or deleting rows that would affect the result set.
- Prevents dirty, non-repeatable, and phantom reads.
- Most restrictive and can reduce concurrency.

---

## Types of Locks in Java (Summary)

### 1. Intrinsic Locks (Monitor Locks)
- Every Java object has an intrinsic lock (monitor).
- Used with `synchronized` blocks and methods.
- Only one thread can hold the lock at a time.

### 2. Explicit Locks (java.util.concurrent.locks)
- **ReentrantLock**: Explicit lock/unlock, reentrant, supports fairness and tryLock.
- **ReadWriteLock**: Allows multiple readers or one writer (improves concurrency for read-heavy workloads).
- **StampedLock**: Supports optimistic, read, and write locks (Java 8+).

### 3. Other Locking Mechanisms
- **Semaphore**: Controls access to a set number of permits/resources.
- **CountDownLatch**: Allows threads to wait until a set of operations complete.
- **CyclicBarrier**: Allows a set of threads to wait for each other to reach a common barrier point.
- **LockSupport**: Low-level thread blocking and unblocking.

---

**Summary:**
- Database isolation levels use a combination of locks and/or MVCC to control visibility and prevent anomalies.
- Java provides both intrinsic (synchronized) and explicit (Lock API) locking mechanisms, as well as advanced concurrency utilities for thread coordination.

## Java Multithreading: Traditional, Executor Framework, CompletableFuture (Detailed Notes & Code)

### 1. Traditional Multithreading in Java

#### a) Extending Thread
- Create a class that extends `Thread` and override `run()`.
- Start with `start()` (not `run()` directly).

**Example:**
```java
class MyThread extends Thread {
    public void run() {
        System.out.println("Thread running: " + Thread.currentThread().getName());
    }
}

MyThread t1 = new MyThread();
t1.start();
```

#### b) Implementing Runnable
- Create a class that implements `Runnable` and override `run()`.
- Pass to a `Thread` object.

**Example:**
```java
class MyRunnable implements Runnable {
    public void run() {
        System.out.println("Runnable running: " + Thread.currentThread().getName());
    }
}

Thread t2 = new Thread(new MyRunnable());
t2.start();
```

#### c) Thread Lifecycle
- **New** → **Runnable** → **Running** → **Blocked/Waiting** → **Terminated**
- Control with `start()`, `sleep()`, `wait()`, `notify()`, `join()`, etc.

#### d) Synchronization
- Use `synchronized` blocks/methods to prevent race conditions.
- Use `wait()`, `notify()`, `notifyAll()` for inter-thread communication.

---

### 2. Executor Framework (java.util.concurrent)
- Introduced in Java 5 for better thread management.
- Separates task submission from thread management.
- Provides thread pools, scheduling, and advanced concurrency utilities.

#### a) Key Interfaces & Classes
- `Executor`: Simple interface for executing tasks.
- `ExecutorService`: Extends `Executor`, adds lifecycle management and task submission with results.
- `Executors`: Factory for thread pools (fixed, cached, single, scheduled).
- `Future`: Represents the result of an asynchronous computation.
- `ThreadPoolExecutor`: Core implementation with fine-grained control over pool behavior.

#### b) Types of Thread Pools

**1. Fixed Thread Pool**
```java
// Creates a pool with fixed number of threads
ExecutorService executor = Executors.newFixedThreadPool(3);
for (int i = 0; i < 10; i++) {
    final int taskId = i;
    executor.submit(() -> {
        System.out.println("Task " + taskId + " executed by " + Thread.currentThread().getName());
        try { Thread.sleep(1000); } catch (InterruptedException e) { }
    });
}
executor.shutdown();
```
- Best for: Steady load, predictable number of concurrent tasks
- Reuses threads from a fixed-size pool
- Queues excess tasks until a thread becomes available

**2. Cached Thread Pool**
```java
// Creates new threads as needed, reuses idle threads
ExecutorService executor = Executors.newCachedThreadPool();
for (int i = 0; i < 5; i++) {
    final int taskId = i;
    executor.submit(() -> {
        System.out.println("Task " + taskId + " by " + Thread.currentThread().getName());
    });
}
executor.shutdown();
```
- Best for: Many short-lived async tasks
- Creates new threads as needed, terminates idle threads after 60 seconds
- No task queue limit

**3. Single Thread Executor**
```java
// Guarantees tasks execute sequentially in order
ExecutorService executor = Executors.newSingleThreadExecutor();
executor.submit(() -> System.out.println("Task 1"));
executor.submit(() -> System.out.println("Task 2"));
executor.submit(() -> System.out.println("Task 3"));
executor.shutdown();
```
- Best for: Sequential task execution, order matters
- Single worker thread processes tasks from unbounded queue

**4. Work Stealing Pool (Java 8+)**
```java
// ForkJoinPool-based, steals work from busy threads
ExecutorService executor = Executors.newWorkStealingPool();
// or specify parallelism: newWorkStealingPool(4)
for (int i = 0; i < 100; i++) {
    final int taskId = i;
    executor.submit(() -> System.out.println("Task " + taskId));
}
executor.shutdown();
```
- Best for: CPU-intensive tasks, divide-and-conquer algorithms
- Uses work-stealing algorithm for better load balancing

#### c) Submitting Callable Tasks (with Result)

**Basic Callable Example:**
```java
ExecutorService executor = Executors.newSingleThreadExecutor();

Callable<Integer> task = () -> {
    Thread.sleep(1000);
    return 123;
};

Future<Integer> future = executor.submit(task);
System.out.println("Task submitted, waiting for result...");
Integer result = future.get(); // blocks until ready
System.out.println("Result: " + result);

executor.shutdown();
```

**Multiple Futures with invokeAll:**
```java
ExecutorService executor = Executors.newFixedThreadPool(3);

List<Callable<String>> tasks = Arrays.asList(
    () -> { Thread.sleep(1000); return "Result 1"; },
    () -> { Thread.sleep(2000); return "Result 2"; },
    () -> { Thread.sleep(1500); return "Result 3"; }
);

// Execute all and wait for all to complete
List<Future<String>> futures = executor.invokeAll(tasks);

for (Future<String> future : futures) {
    System.out.println(future.get());
}

executor.shutdown();
```

**invokeAny - Return First Completed:**
```java
ExecutorService executor = Executors.newFixedThreadPool(3);

List<Callable<String>> tasks = Arrays.asList(
    () -> { Thread.sleep(2000); return "Task 1"; },
    () -> { Thread.sleep(500); return "Task 2"; },
    () -> { Thread.sleep(1000); return "Task 3"; }
);

// Returns result of fastest task, cancels others
String result = executor.invokeAny(tasks);
System.out.println("First result: " + result); // Task 2

executor.shutdown();
```

**Future Methods:**
```java
Future<Integer> future = executor.submit(() -> {
    Thread.sleep(2000);
    return 42;
});

// Check if done
if (future.isDone()) {
    System.out.println("Task completed");
}

// Cancel task
if (!future.isDone()) {
    future.cancel(true); // true = interrupt if running
}

// Check if cancelled
if (future.isCancelled()) {
    System.out.println("Task was cancelled");
}

// Get with timeout
try {
    Integer result = future.get(1, TimeUnit.SECONDS);
} catch (TimeoutException e) {
    System.out.println("Task took too long");
}
```

#### d) ScheduledExecutorService - Advanced Examples

**One-time Delayed Task:**
```java
ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(2);

scheduler.schedule(() -> {
    System.out.println("Executed after 3 seconds");
}, 3, TimeUnit.SECONDS);

scheduler.shutdown();
```

**Fixed Rate Periodic Task:**
```java
ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(1);

// Runs every 2 seconds, regardless of execution time
ScheduledFuture<?> future = scheduler.scheduleAtFixedRate(() -> {
    System.out.println("Running at: " + System.currentTimeMillis());
}, 0, 2, TimeUnit.SECONDS);

// Cancel after 10 seconds
scheduler.schedule(() -> future.cancel(false), 10, TimeUnit.SECONDS);
```

**Fixed Delay Periodic Task:**
```java
ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(1);

// Waits 2 seconds AFTER each execution completes
scheduler.scheduleWithFixedDelay(() -> {
    System.out.println("Task started");
    try { Thread.sleep(1000); } catch (InterruptedException e) { }
    System.out.println("Task finished");
}, 0, 2, TimeUnit.SECONDS);
```

#### e) Shutdown and Await Termination

**Graceful Shutdown:**
```java
ExecutorService executor = Executors.newFixedThreadPool(5);

// Submit tasks...
for (int i = 0; i < 10; i++) {
    executor.submit(() -> {
        try { Thread.sleep(2000); } catch (InterruptedException e) { }
        System.out.println("Task completed");
    });
}

// Initiates orderly shutdown (no new tasks accepted)
executor.shutdown();

try {
    // Wait for existing tasks to complete
    if (!executor.awaitTermination(5, TimeUnit.SECONDS)) {
        // Force shutdown if tasks don't finish
        executor.shutdownNow();
        
        // Wait again for tasks to respond to cancellation
        if (!executor.awaitTermination(5, TimeUnit.SECONDS)) {
            System.err.println("Executor did not terminate");
        }
    }
} catch (InterruptedException e) {
    executor.shutdownNow();
    Thread.currentThread().interrupt();
}
```

**Immediate Shutdown:**
```java
ExecutorService executor = Executors.newFixedThreadPool(3);

// Submit long-running tasks...
for (int i = 0; i < 5; i++) {
    executor.submit(() -> {
        while (!Thread.currentThread().isInterrupted()) {
            // work...
        }
    });
}

// Attempts to stop all actively executing tasks
List<Runnable> notStartedTasks = executor.shutdownNow();
System.out.println("Tasks never started: " + notStartedTasks.size());
```

#### f) Custom ThreadPoolExecutor

**Full Control Over Pool:**
```java
ThreadPoolExecutor executor = new ThreadPoolExecutor(
    2,                      // corePoolSize
    4,                      // maximumPoolSize
    60L,                    // keepAliveTime
    TimeUnit.SECONDS,       // time unit
    new LinkedBlockingQueue<>(100), // work queue
    new ThreadFactory() {   // custom thread factory
        private AtomicInteger counter = new AtomicInteger(0);
        public Thread newThread(Runnable r) {
            Thread t = new Thread(r);
            t.setName("CustomThread-" + counter.incrementAndGet());
            return t;
        }
    },
    new ThreadPoolExecutor.CallerRunsPolicy() // rejection policy
);

// Submit tasks
executor.submit(() -> System.out.println("Task by " + Thread.currentThread().getName()));

// Monitor pool
System.out.println("Active threads: " + executor.getActiveCount());
System.out.println("Pool size: " + executor.getPoolSize());
System.out.println("Queue size: " + executor.getQueue().size());
System.out.println("Completed tasks: " + executor.getCompletedTaskCount());

executor.shutdown();
```

**Rejection Policies:**
- `AbortPolicy` (default): Throws `RejectedExecutionException`
- `CallerRunsPolicy`: Runs task in caller's thread
- `DiscardPolicy`: Silently discards task
- `DiscardOldestPolicy`: Discards oldest unhandled task

#### g) Exception Handling in Executors

**Runnable - Exceptions are Silent:**
```java
ExecutorService executor = Executors.newSingleThreadExecutor();

executor.submit(() -> {
    System.out.println("Task starting");
    throw new RuntimeException("Oops!"); // Silently swallowed!
});

executor.shutdown();
```

**Callable - Exceptions are Captured:**
```java
ExecutorService executor = Executors.newSingleThreadExecutor();

Future<String> future = executor.submit(() -> {
    throw new RuntimeException("Error occurred!");
});

try {
    future.get();
} catch (ExecutionException e) {
    System.out.println("Caught: " + e.getCause().getMessage());
}

executor.shutdown();
```

**UncaughtExceptionHandler:**
```java
ThreadFactory factory = r -> {
    Thread t = new Thread(r);
    t.setUncaughtExceptionHandler((thread, throwable) -> {
        System.err.println("Exception in " + thread.getName() + ": " + throwable.getMessage());
    });
    return t;
};

ExecutorService executor = Executors.newFixedThreadPool(2, factory);
executor.submit(() -> { throw new RuntimeException("Caught by handler"); });
executor.shutdown();
```

---

### 3. CompletableFuture (Java 8+)
- For asynchronous, non-blocking programming and complex task pipelines.
- Supports chaining, combining, and exception handling for async tasks.
- Part of `java.util.concurrent`.

#### a) Creating and Running Async Tasks

**runAsync - No Return Value:**
```java
CompletableFuture<Void> future = CompletableFuture.runAsync(() -> {
    System.out.println("Async task running on: " + Thread.currentThread().getName());
    try { Thread.sleep(1000); } catch (InterruptedException e) { }
    System.out.println("Task completed");
});

future.join(); // Wait for completion
System.out.println("Main continues");
```

**supplyAsync - With Return Value:**
```java
CompletableFuture<String> future = CompletableFuture.supplyAsync(() -> {
    try { Thread.sleep(1000); } catch (InterruptedException e) { }
    return "Hello from async task";
});

String result = future.join();
System.out.println("Result: " + result);
```

**Using Custom Executor:**
```java
ExecutorService executor = Executors.newFixedThreadPool(3);

CompletableFuture<Integer> future = CompletableFuture.supplyAsync(() -> {
    System.out.println("Running on custom executor: " + Thread.currentThread().getName());
    return 42;
}, executor);

Integer result = future.join();
executor.shutdown();
```

#### b) Chaining Operations

**thenApply - Transform Result (Sync):**
```java
CompletableFuture<Integer> future = CompletableFuture.supplyAsync(() -> 10)
    .thenApply(x -> x * 2)
    .thenApply(x -> x + 5);

System.out.println("Result: " + future.join()); // 25
```

**thenApplyAsync - Transform on Different Thread:**
```java
CompletableFuture<String> future = CompletableFuture.supplyAsync(() -> "Hello")
    .thenApplyAsync(s -> {
        System.out.println("Processing on: " + Thread.currentThread().getName());
        return s + " World";
    });

System.out.println(future.join()); // Hello World
```

**thenAccept - Consume Result (No Return):**
```java
CompletableFuture.supplyAsync(() -> "Result")
    .thenAccept(result -> System.out.println("Got: " + result))
    .join();
```

**thenRun - Execute After Completion:**
```java
CompletableFuture.supplyAsync(() -> 100)
    .thenRun(() -> System.out.println("Task finished"))
    .join();
```

**thenCompose - Flatten Nested Futures:**
```java
CompletableFuture<Integer> future = CompletableFuture.supplyAsync(() -> 5)
    .thenCompose(x -> CompletableFuture.supplyAsync(() -> x * 2));

System.out.println(future.join()); // 10
```

#### c) Combining Multiple Futures

**thenCombine - Combine Two Independent Futures:**
```java
CompletableFuture<Integer> future1 = CompletableFuture.supplyAsync(() -> {
    try { Thread.sleep(1000); } catch (InterruptedException e) { }
    return 10;
});

CompletableFuture<Integer> future2 = CompletableFuture.supplyAsync(() -> {
    try { Thread.sleep(1000); } catch (InterruptedException e) { }
    return 20;
});

CompletableFuture<Integer> combined = future1.thenCombine(future2, (a, b) -> a + b);
System.out.println("Sum: " + combined.join()); // 30
```

**allOf - Wait for All to Complete:**
```java
CompletableFuture<String> f1 = CompletableFuture.supplyAsync(() -> {
    try { Thread.sleep(1000); } catch (InterruptedException e) { }
    return "Task 1";
});

CompletableFuture<String> f2 = CompletableFuture.supplyAsync(() -> {
    try { Thread.sleep(2000); } catch (InterruptedException e) { }
    return "Task 2";
});

CompletableFuture<String> f3 = CompletableFuture.supplyAsync(() -> {
    try { Thread.sleep(1500); } catch (InterruptedException e) { }
    return "Task 3";
});

// Wait for all to complete
CompletableFuture<Void> allFutures = CompletableFuture.allOf(f1, f2, f3);
allFutures.join();

// Collect results
List<String> results = Stream.of(f1, f2, f3)
    .map(CompletableFuture::join)
    .collect(Collectors.toList());

System.out.println(results); // [Task 1, Task 2, Task 3]
```

**anyOf - Return First Completed:**
```java
CompletableFuture<String> f1 = CompletableFuture.supplyAsync(() -> {
    try { Thread.sleep(2000); } catch (InterruptedException e) { }
    return "Slow task";
});

CompletableFuture<String> f2 = CompletableFuture.supplyAsync(() -> {
    try { Thread.sleep(500); } catch (InterruptedException e) { }
    return "Fast task";
});

CompletableFuture<Object> fastest = CompletableFuture.anyOf(f1, f2);
System.out.println("First result: " + fastest.join()); // Fast task
```

#### d) Exception Handling

**exceptionally - Recover from Exception:**
```java
CompletableFuture<Integer> future = CompletableFuture.supplyAsync(() -> {
    if (true) throw new RuntimeException("Error!");
    return 100;
}).exceptionally(ex -> {
    System.out.println("Exception caught: " + ex.getMessage());
    return -1; // fallback value
});

System.out.println(future.join()); // -1
```

**handle - Handle Both Success and Failure:**
```java
CompletableFuture<String> future = CompletableFuture.supplyAsync(() -> {
    if (Math.random() > 0.5) {
        throw new RuntimeException("Random failure");
    }
    return "Success";
}).handle((result, ex) -> {
    if (ex != null) {
        return "Error: " + ex.getMessage();
    }
    return "Result: " + result;
});

System.out.println(future.join());
```

**whenComplete - Side Effect (Doesn't Transform):**
```java
CompletableFuture<Integer> future = CompletableFuture.supplyAsync(() -> 42)
    .whenComplete((result, ex) -> {
        if (ex != null) {
            System.err.println("Failed with: " + ex.getMessage());
        } else {
            System.out.println("Completed with: " + result);
        }
    });

future.join();
```

**Multiple Exception Handlers:**
```java
CompletableFuture.supplyAsync(() -> {
    throw new IllegalArgumentException("Bad argument");
})
.exceptionally(ex -> {
    if (ex.getCause() instanceof IllegalArgumentException) {
        System.out.println("Handling IllegalArgumentException");
        return -1;
    }
    throw new RuntimeException(ex);
})
.thenApply(x -> x * 2)
.exceptionally(ex -> {
    System.out.println("Final handler: " + ex.getMessage());
    return 0;
})
.join();
```

#### e) Timeouts and Cancellation (Java 9+)

**orTimeout - Fail if Takes Too Long:**
```java
CompletableFuture<String> future = CompletableFuture.supplyAsync(() -> {
    try { Thread.sleep(5000); } catch (InterruptedException e) { }
    return "Done";
}).orTimeout(2, TimeUnit.SECONDS);

try {
    future.join();
} catch (Exception e) {
    System.out.println("Timed out: " + e.getCause()); // TimeoutException
}
```

**completeOnTimeout - Provide Default on Timeout:**
```java
CompletableFuture<String> future = CompletableFuture.supplyAsync(() -> {
    try { Thread.sleep(3000); } catch (InterruptedException e) { }
    return "Completed";
}).completeOnTimeout("Default Value", 1, TimeUnit.SECONDS);

System.out.println(future.join()); // Default Value
```

**Manual Completion:**
```java
CompletableFuture<String> future = new CompletableFuture<>();

// Complete manually
future.complete("Manual result");

// Or complete exceptionally
future.completeExceptionally(new RuntimeException("Failed"));

// Check completion
System.out.println(future.isDone()); // true
```

**Cancellation:**
```java
CompletableFuture<String> future = CompletableFuture.supplyAsync(() -> {
    try { Thread.sleep(5000); } catch (InterruptedException e) { }
    return "Result";
});

// Cancel the future
future.cancel(true);

System.out.println(future.isCancelled()); // true
System.out.println(future.isCompletedExceptionally()); // true
```

#### f) Real-World Patterns

**Pattern 1: Sequential Async Operations:**
```java
CompletableFuture<String> result = CompletableFuture.supplyAsync(() -> fetchUserId())
    .thenCompose(userId -> CompletableFuture.supplyAsync(() -> fetchUserProfile(userId)))
    .thenCompose(profile -> CompletableFuture.supplyAsync(() -> fetchUserOrders(profile)))
    .thenApply(orders -> formatOrderSummary(orders));

System.out.println(result.join());
```

**Pattern 2: Parallel Async Operations:**
```java
CompletableFuture<UserProfile> profileFuture = 
    CompletableFuture.supplyAsync(() -> fetchUserProfile(userId));
    
CompletableFuture<List<Order>> ordersFuture = 
    CompletableFuture.supplyAsync(() -> fetchUserOrders(userId));
    
CompletableFuture<List<Review>> reviewsFuture = 
    CompletableFuture.supplyAsync(() -> fetchUserReviews(userId));

// Combine all results
CompletableFuture<UserDashboard> dashboard = profileFuture
    .thenCombine(ordersFuture, (profile, orders) -> new Pair<>(profile, orders))
    .thenCombine(reviewsFuture, (pair, reviews) -> 
        new UserDashboard(pair.getFirst(), pair.getSecond(), reviews));

UserDashboard result = dashboard.join();
```

**Pattern 3: Retry Logic:**
```java
public CompletableFuture<String> fetchWithRetry(int maxRetries) {
    return CompletableFuture.supplyAsync(() -> {
        // Attempt operation
        return callExternalService();
    }).exceptionally(ex -> {
        if (maxRetries > 0) {
            System.out.println("Retrying... " + maxRetries + " attempts left");
            return fetchWithRetry(maxRetries - 1).join();
        }
        throw new RuntimeException("Max retries exceeded", ex);
    });
}
```

**Pattern 4: Async Processing Pipeline:**
```java
List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);

List<CompletableFuture<String>> futures = numbers.stream()
    .map(n -> CompletableFuture.supplyAsync(() -> processNumber(n)))
    .collect(Collectors.toList());

CompletableFuture<Void> allDone = CompletableFuture.allOf(
    futures.toArray(new CompletableFuture[0])
);

allDone.thenRun(() -> {
    List<String> results = futures.stream()
        .map(CompletableFuture::join)
        .collect(Collectors.toList());
    System.out.println("All processed: " + results);
}).join();
```

**Pattern 5: Fallback Chain:**
```java
CompletableFuture<String> future = CompletableFuture
    .supplyAsync(() -> fetchFromPrimarySource())
    .exceptionally(ex1 -> {
        System.out.println("Primary failed, trying secondary");
        return fetchFromSecondarySource();
    })
    .exceptionally(ex2 -> {
        System.out.println("Secondary failed, using cache");
        return fetchFromCache();
    })
    .exceptionally(ex3 -> {
        System.out.println("All failed, using default");
        return getDefaultValue();
    });

String result = future.join();
```

#### g) Best Practices

**1. Always Handle Exceptions:**
```java
// Bad
CompletableFuture.supplyAsync(() -> riskyOperation());

// Good
CompletableFuture.supplyAsync(() -> riskyOperation())
    .exceptionally(ex -> {
        log.error("Operation failed", ex);
        return fallbackValue();
    });
```

**2. Use join() vs get():**
```java
// join() throws unchecked exception, better for chaining
String result = future.join();

// get() throws checked exceptions
try {
    String result = future.get();
} catch (InterruptedException | ExecutionException e) {
    // handle
}
```

**3. Avoid Blocking in Common Pool:**
```java
// Bad - blocking in ForkJoinPool.commonPool()
CompletableFuture.supplyAsync(() -> {
    Thread.sleep(5000); // blocks common pool thread
    return result;
});

// Good - use custom executor for blocking operations
ExecutorService executor = Executors.newCachedThreadPool();
CompletableFuture.supplyAsync(() -> {
    Thread.sleep(5000);
    return result;
}, executor);
```

**4. Chain Operations for Readability:**
```java
// Good - clear, readable chain
CompletableFuture.supplyAsync(() -> fetchData())
    .thenApply(data -> transform(data))
    .thenApply(transformed -> enrich(transformed))
    .thenAccept(enriched -> save(enriched))
    .exceptionally(ex -> {
        log.error("Pipeline failed", ex);
        return null;
    });
```

---

## 📚 CRUDRepository vs JpaRepository

### Quick Comparison

| Feature | CrudRepository | JpaRepository |
|---------|----------------|---------------|
| **Extends** | Repository | PagingAndSortingRepository → CrudRepository |
| **Methods** | Basic CRUD | CRUD + Batch + Paging + Sorting |
| **Return Type** | Iterable | List |
| **Flush** | No | Yes (flush, saveAndFlush) |
| **Batch Operations** | No | Yes (saveAll, deleteInBatch) |
| **Best For** | Simple CRUD | Complex queries, JPA features |

---

### CrudRepository

**What it provides:**  
Basic CRUD operations only.

**Methods:**
```java
public interface CrudRepository<T, ID> extends Repository<T, ID> {
    <S extends T> S save(S entity);
    <S extends T> Iterable<S> saveAll(Iterable<S> entities);
    Optional<T> findById(ID id);
    boolean existsById(ID id);
    Iterable<T> findAll();
    Iterable<T> findAllById(Iterable<ID> ids);
    long count();
    void deleteById(ID id);
    void delete(T entity);
    void deleteAll(Iterable<? extends T> entities);
    void deleteAll();
}
```

**Example:**
```java
public interface ProductRepository extends CrudRepository<Product, Long> {
    // You get all basic CRUD methods automatically
}

// Usage
Product product = new Product("Laptop", 999.99);
productRepository.save(product);
Optional<Product> found = productRepository.findById(1L);
productRepository.deleteById(1L);
```

---

### JpaRepository

**What it provides:**  
All CRUD + JPA-specific features + Batch operations + Paging + Sorting.

**Additional Methods:**
```java
public interface JpaRepository<T, ID> extends PagingAndSortingRepository<T, ID> {
    List<T> findAll();
    List<T> findAll(Sort sort);
    List<T> findAllById(Iterable<ID> ids);
    <S extends T> List<S> saveAll(Iterable<S> entities);
    void flush();
    <S extends T> S saveAndFlush(S entity);
    void deleteInBatch(Iterable<T> entities);
    void deleteAllInBatch();
    T getOne(ID id); // Lazy loading
    T getReferenceById(ID id); // JPA 2.0
}
```

**Example:**
```java
public interface ProductRepository extends JpaRepository<Product, Long> {
    // Custom query methods
    List<Product> findByName(String name);
    List<Product> findByPriceGreaterThan(Double price);
}

// Usage
List<Product> products = productRepository.findAll(); // Returns List, not Iterable
productRepository.saveAndFlush(product); // Save and flush immediately
productRepository.deleteInBatch(Arrays.asList(p1, p2)); // Batch delete

// Pagination
Page<Product> page = productRepository.findAll(PageRequest.of(0, 10));

// Sorting
List<Product> sorted = productRepository.findAll(Sort.by("price").descending());
```

---

### When to Use What?

**Use CrudRepository when:**
- ✅ Simple CRUD operations only
- ✅ Small projects
- ✅ Don't need pagination or sorting
- ✅ Want minimal overhead

**Use JpaRepository when:**
- ✅ Need pagination and sorting (most cases)
- ✅ Batch operations required
- ✅ Want List instead of Iterable
- ✅ Need flush operations
- ✅ Standard choice for Spring Boot apps

**Recommendation:** Use `JpaRepository` by default - it's the most feature-rich and commonly used.

---

## 🏷️ Spring Annotations (Complete Guide)

### Core Spring Annotations

#### @Component
**Purpose:** Generic stereotype for any Spring-managed component.

```java
@Component
public class EmailService {
    public void sendEmail(String to, String message) {
        // Send email logic
    }
}
```
- Base annotation for all Spring-managed beans
- Auto-detected by component scanning
- Use when class doesn't fit into other stereotypes

---

#### @Service
**Purpose:** Service layer - business logic.

```java
@Service
public class OrderService {
    @Autowired
    private OrderRepository orderRepository;
    
    public Order createOrder(OrderRequest request) {
        // Business logic
        return orderRepository.save(new Order(request));
    }
}
```
- Specialization of @Component
- Indicates service layer
- Can add AOP pointcuts specific to services

---

#### @Repository
**Purpose:** Data access layer - database operations.

```java
@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    List<User> findByEmail(String email);
}
```
- Specialization of @Component
- Enables exception translation (SQL → DataAccessException)
- Used for DAOs and repositories

---

#### @Controller
**Purpose:** MVC controller - handles web requests, returns views.

```java
@Controller
@RequestMapping("/products")
public class ProductController {
    
    @GetMapping
    public String listProducts(Model model) {
        model.addAttribute("products", productService.findAll());
        return "product-list"; // Returns view name
    }
}
```
- Handles HTTP requests
- Returns view names (for JSP, Thymeleaf, etc.)
- Used with traditional MVC

---

#### @RestController
**Purpose:** REST API controller - returns data directly (JSON/XML).

```java
@RestController
@RequestMapping("/api/users")
public class UserController {
    
    @GetMapping("/{id}")
    public User getUser(@PathVariable Long id) {
        return userService.findById(id); // Returns JSON
    }
    
    @PostMapping
    public User createUser(@RequestBody User user) {
        return userService.save(user);
    }
}
```
- Combination of @Controller + @ResponseBody
- All methods return data (not view names)
- Automatic JSON/XML serialization

---

#### @Configuration
**Purpose:** Java-based configuration class.

```java
@Configuration
public class AppConfig {
    
    @Bean
    public DataSource dataSource() {
        return new HikariDataSource();
    }
    
    @Bean
    public RestTemplate restTemplate() {
        return new RestTemplate();
    }
}
```
- Defines @Bean methods
- Replaces XML configuration
- Can import other configs

---

#### @Bean
**Purpose:** Declares a method that produces a Spring bean.

```java
@Configuration
public class SecurityConfig {
    
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}
```
- Method-level annotation
- Used inside @Configuration classes
- Bean name = method name (by default)

---

### Dependency Injection Annotations

#### @Autowired
**Purpose:** Automatic dependency injection.

```java
@Service
public class OrderService {
    
    @Autowired // Constructor injection (recommended)
    public OrderService(OrderRepository repository) {
        this.repository = repository;
    }
    
    @Autowired // Field injection (not recommended)
    private EmailService emailService;
    
    @Autowired // Setter injection
    public void setPaymentService(PaymentService service) {
        this.paymentService = service;
    }
}
```
- Can inject by type
- Constructor injection is best practice
- Optional: `@Autowired(required = false)`

---

#### @Qualifier
**Purpose:** Specifies which bean to inject when multiple candidates exist.

```java
public interface PaymentService { }

@Component("creditCardPayment")
public class CreditCardPayment implements PaymentService { }

@Component("paypalPayment")
public class PayPalPayment implements PaymentService { }

@Service
public class OrderService {
    
    @Autowired
    @Qualifier("creditCardPayment") // Specify which bean
    private PaymentService paymentService;
}
```
- Resolves ambiguity
- Works with @Autowired
- Bean name as parameter

---

#### @Primary
**Purpose:** Marks a bean as primary when multiple candidates exist.

```java
@Component
@Primary // This will be injected by default
public class CreditCardPayment implements PaymentService { }

@Component
public class PayPalPayment implements PaymentService { }

@Service
public class OrderService {
    @Autowired // Injects CreditCardPayment (primary)
    private PaymentService paymentService;
}
```
- Alternative to @Qualifier
- Default choice when multiple beans exist

---

#### @Value
**Purpose:** Injects values from properties files.

```java
@Component
public class AppConfig {
    
    @Value("${app.name}")
    private String appName;
    
    @Value("${server.port:8080}") // Default value
    private int port;
    
    @Value("#{systemProperties['user.home']}") // SpEL
    private String userHome;
}
```
- Injects from application.properties
- Supports default values
- Supports SpEL expressions

---

### Spring Boot Annotations

#### @SpringBootApplication
**Purpose:** Main annotation for Spring Boot applications.

```java
@SpringBootApplication
public class MyApplication {
    public static void main(String[] args) {
        SpringApplication.run(MyApplication.class, args);
    }
}
```
- Combination of 3 annotations:
  - `@Configuration` - Java config
  - `@EnableAutoConfiguration` - Auto-config
  - `@ComponentScan` - Scan for components
- Place on main class
- Scans current package and sub-packages

---

#### @EnableAutoConfiguration
**Purpose:** Enable Spring Boot auto-configuration.

```java
@Configuration
@EnableAutoConfiguration
public class AppConfig {
    // Auto-configures based on classpath
}
```
- Usually included in @SpringBootApplication
- Auto-configures beans based on dependencies
- Can exclude specific configs

---

#### @ComponentScan
**Purpose:** Configure component scanning.

```java
@SpringBootApplication
@ComponentScan(basePackages = {"com.myapp.controllers", "com.myapp.services"})
public class Application { }
```
- Scans for @Component, @Service, etc.
- Default: current package + sub-packages
- Can specify custom packages

---

### Web Annotations

#### @RequestMapping
**Purpose:** Map HTTP requests to handler methods.

```java
@RestController
@RequestMapping("/api/products") // Class level
public class ProductController {
    
    @RequestMapping(value = "/{id}", method = RequestMethod.GET) // Method level
    public Product getProduct(@PathVariable Long id) {
        return productService.findById(id);
    }
}
```
- Works on class and method level
- Specify path, HTTP method, headers, etc.

---

#### @GetMapping, @PostMapping, @PutMapping, @DeleteMapping
**Purpose:** Shorthand for @RequestMapping with specific HTTP methods.

```java
@RestController
@RequestMapping("/api/users")
public class UserController {
    
    @GetMapping // GET /api/users
    public List<User> getAll() { }
    
    @GetMapping("/{id}") // GET /api/users/123
    public User getById(@PathVariable Long id) { }
    
    @PostMapping // POST /api/users
    public User create(@RequestBody User user) { }
    
    @PutMapping("/{id}") // PUT /api/users/123
    public User update(@PathVariable Long id, @RequestBody User user) { }
    
    @DeleteMapping("/{id}") // DELETE /api/users/123
    public void delete(@PathVariable Long id) { }
}
```

---

#### @PathVariable
**Purpose:** Extract values from URI path.

```java
@GetMapping("/users/{id}/orders/{orderId}")
public Order getOrder(@PathVariable Long id, @PathVariable Long orderId) {
    return orderService.find(id, orderId);
}
// URL: /users/5/orders/123 → id=5, orderId=123
```

---

#### @RequestParam
**Purpose:** Extract query parameters.

```java
@GetMapping("/search")
public List<Product> search(
    @RequestParam String name,
    @RequestParam(defaultValue = "0") int page,
    @RequestParam(required = false) String category
) {
    return productService.search(name, page, category);
}
// URL: /search?name=laptop&page=1&category=electronics
```

---

#### @RequestBody
**Purpose:** Bind HTTP request body to method parameter (JSON → Object).

```java
@PostMapping("/users")
public User createUser(@RequestBody User user) {
    return userService.save(user);
}
// Request body: {"name": "John", "email": "john@example.com"}
```

---

#### @ResponseBody
**Purpose:** Return data directly (not a view name).

```java
@Controller
public class UserController {
    
    @GetMapping("/api/user")
    @ResponseBody // Returns JSON, not view
    public User getUser() {
        return new User("John", "john@example.com");
    }
}
// Not needed if using @RestController
```

---

#### @ResponseStatus
**Purpose:** Set HTTP response status code.

```java
@PostMapping("/users")
@ResponseStatus(HttpStatus.CREATED) // 201
public User createUser(@RequestBody User user) {
    return userService.save(user);
}

@DeleteMapping("/{id}")
@ResponseStatus(HttpStatus.NO_CONTENT) // 204
public void deleteUser(@PathVariable Long id) {
    userService.delete(id);
}
```

---

### JPA/Hibernate Annotations

#### @Entity
**Purpose:** Mark class as JPA entity (database table).

```java
@Entity
@Table(name = "users")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false, unique = true)
    private String email;
}
```

---

#### @Id
**Purpose:** Mark field as primary key.

```java
@Entity
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
}
```

---

#### @GeneratedValue
**Purpose:** Auto-generate primary key values.

```java
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY) // Auto-increment
private Long id;

@Id
@GeneratedValue(strategy = GenerationType.UUID)
private UUID id;

@Id
@GeneratedValue(strategy = GenerationType.SEQUENCE)
private Long id;
```

---

#### @Column
**Purpose:** Customize column mapping.

```java
@Column(
    name = "user_email",
    nullable = false,
    unique = true,
    length = 100
)
private String email;
```

---

#### @Transient
**Purpose:** Exclude field from database persistence.

```java
@Entity
public class User {
    private String name;
    
    @Transient // Not saved to database
    private int age; // Calculated field
}
```

---

### Validation Annotations

#### @Valid
**Purpose:** Trigger validation on method parameter.

```java
@PostMapping("/users")
public User createUser(@Valid @RequestBody User user) {
    return userService.save(user);
}
```

---

#### @NotNull, @NotEmpty, @NotBlank
**Purpose:** Validation constraints.

```java
public class User {
    @NotNull
    private String id;
    
    @NotEmpty // Not null and not empty
    private String name;
    
    @NotBlank // Not null, not empty, not whitespace
    private String email;
    
    @Email
    private String email;
    
    @Min(18)
    @Max(100)
    private int age;
    
    @Size(min = 8, max = 20)
    private String password;
}
```

---

### Transaction Annotations

#### @Transactional
**Purpose:** Manage database transactions.

```java
@Service
public class OrderService {
    
    @Transactional
    public void placeOrder(Order order) {
        orderRepository.save(order);
        inventoryService.reduceStock(order);
        paymentService.processPayment(order);
        // All or nothing - rollback on exception
    }
    
    @Transactional(readOnly = true)
    public Order getOrder(Long id) {
        return orderRepository.findById(id);
    }
}
```

---

### Scheduling Annotations

#### @EnableScheduling
**Purpose:** Enable scheduled task execution.

```java
@SpringBootApplication
@EnableScheduling
public class Application { }
```

---

#### @Scheduled
**Purpose:** Schedule method execution.

```java
@Component
public class ScheduledTasks {
    
    @Scheduled(fixedRate = 5000) // Every 5 seconds
    public void reportStatus() {
        System.out.println("Current time: " + new Date());
    }
    
    @Scheduled(cron = "0 0 0 * * ?") // Every midnight
    public void dailyCleanup() {
        // Cleanup logic
    }
    
    @Scheduled(fixedDelay = 10000) // 10s after completion
    public void processData() { }
}
```

---

### Async Annotations

#### @EnableAsync
**Purpose:** Enable async method execution.

```java
@SpringBootApplication
@EnableAsync
public class Application { }
```

---

#### @Async
**Purpose:** Execute method asynchronously.

```java
@Service
public class EmailService {
    
    @Async
    public CompletableFuture<String> sendEmail(String to, String message) {
        // Runs in separate thread
        emailClient.send(to, message);
        return CompletableFuture.completedFuture("Sent");
    }
}
```

---

### Testing Annotations

#### @SpringBootTest
**Purpose:** Load full application context for integration tests.

```java
@SpringBootTest
public class OrderServiceTest {
    @Autowired
    private OrderService orderService;
    
    @Test
    public void testCreateOrder() {
        Order order = orderService.create(new OrderRequest());
        assertNotNull(order.getId());
    }
}
```

---

#### @WebMvcTest
**Purpose:** Test MVC controllers only.

```java
@WebMvcTest(ProductController.class)
public class ProductControllerTest {
    @Autowired
    private MockMvc mockMvc;
    
    @Test
    public void testGetProduct() throws Exception {
        mockMvc.perform(get("/api/products/1"))
               .andExpect(status().isOk());
    }
}
```

---

#### @MockBean
**Purpose:** Add mock objects to Spring context.

```java
@SpringBootTest
public class OrderServiceTest {
    @MockBean
    private PaymentService paymentService;
    
    @Autowired
    private OrderService orderService;
}
```

---

### Profile & Conditional Annotations

#### @Profile
**Purpose:** Activate beans based on active profile.

```java
@Configuration
@Profile("dev")
public class DevConfig {
    @Bean
    public DataSource dataSource() {
        return new H2DataSource(); // In-memory for dev
    }
}

@Configuration
@Profile("prod")
public class ProdConfig {
    @Bean
    public DataSource dataSource() {
        return new MySQLDataSource(); // MySQL for prod
    }
}
```

---

#### @Conditional
**Purpose:** Conditionally enable beans.

```java
@Configuration
public class AppConfig {
    
    @Bean
    @ConditionalOnProperty(name = "feature.enabled", havingValue = "true")
    public FeatureService featureService() {
        return new FeatureService();
    }
    
    @Bean
    @ConditionalOnMissingBean
    public CacheManager cacheManager() {
        return new SimpleCacheManager();
    }
}
```

