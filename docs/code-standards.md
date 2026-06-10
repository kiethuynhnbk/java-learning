# Code Standards

Standards for writing clean, maintainable, and consistent Java code throughout the learning project.

## Naming Conventions

### Packages
- Lowercase, dot-separated hierarchy
- Follow reverse domain naming: `org.example.<topic>`
- Examples:
  - `org.example.oop` — OOP patterns
  - `org.example.streams` — Streams API
  - `org.example.concurrency` — Concurrency examples

### Classes & Interfaces
- **PascalCase** (UpperCamelCase)
- Descriptive, noun-based names
- Examples:
  - `StreamBasics`, `ThreadPool`, `LinkedListExample`
  - `PaymentProcessor`, `DataValidator`

### Methods
- **camelCase** (lowerCamelCase)
- Start with verb (action-oriented)
- Examples:
  - `calculateTotal()`, `filterNumbers()`, `startThread()`
  - `getMaxValue()`, `isValid()`, `hasElements()`

### Constants
- **UPPER_SNAKE_CASE**
- Private or package-private unless documented public API
- Examples:
  - `MAX_THREADS`, `DEFAULT_TIMEOUT`, `BATCH_SIZE`

### Variables
- **camelCase**
- Descriptive, avoid single letters except in short loops
- Examples:
  - `totalCount`, `userList`, `isValid`
  - Loop counters: `i`, `j` acceptable for simple for-loops
  - Otherwise use `index`, `iterator`

## File Organization

### File Naming
- Class file: `ClassName.java` (matches class name exactly)
- One public class per file
- Keep private/package-private classes in same file if tightly coupled

### File Structure
```java
package org.example.topic;

// Imports (group: java.*, javax.*, then org.*, then local)
import java.util.*;
import java.util.stream.*;

// Class-level Javadoc (if explaining complex concept)
/**
 * Demonstrates X concept in Java.
 * Key points: [list key learning points]
 */
public class ConceptDemo {
    // Constants first
    private static final int MAX_SIZE = 100;
    
    // Instance variables
    private String name;
    private int value;
    
    // Constructor
    public ConceptDemo(String name, int value) {
        this.name = name;
        this.value = value;
    }
    
    // Public methods
    public void publicMethod() {
        // implementation
    }
    
    // Private helper methods
    private void helperMethod() {
        // implementation
    }
    
    // main() if standalone runner
    public static void main(String[] args) {
        // demo code
    }
}
```

## Formatting & Style

### Indentation
- **4 spaces** (no tabs)
- Consistent indentation in all files

### Line Length
- **Soft limit:** 100 characters
- **Hard limit:** 120 characters
- Break long lines logically (method chains, parameters)

### Braces
- Java style (opening brace on same line)
```java
public void method() {
    if (condition) {
        doSomething();
    }
}
```

### Spacing
- One blank line between methods
- One blank line between logical sections within a method
- No trailing whitespace

## Commenting Style

### Class & Method Documentation
Use Javadoc for public methods and classes (when explaining concepts):
```java
/**
 * Processes a list of numbers using the Stream API.
 * 
 * This example demonstrates:
 * - Stream creation
 * - Intermediate operations (filter, map)
 * - Terminal operations (collect)
 * 
 * @param numbers list of integers to process
 * @return filtered and doubled values
 */
public List<Integer> processNumbers(List<Integer> numbers) {
    // implementation
}
```

### Inline Comments
Use for non-obvious logic:
```java
// Filter out even numbers, then double the odd ones
List<Integer> result = numbers.stream()
    .filter(n -> n % 2 != 0)  // Keep odd numbers
    .map(n -> n * 2)           // Double each
    .collect(toList());
```

Avoid over-commenting obvious code:
```java
// BAD: Don't do this
int count = 0; // Initialize counter to 0

// GOOD: Self-documenting code
int totalProcessed = 0;
```

### Learning Notes
Add "KEY LEARNING" comments to highlight important concepts:
```java
// KEY LEARNING: Lambdas are syntactic sugar for functional interfaces
// This lambda: (x) -> x * 2
// Is equivalent to: new Function<Integer, Integer>() { ... }
Function<Integer, Integer> doubler = x -> x * 2;
```

## Java 17 Style Preferences

### Use Records (When Applicable)
For immutable data carriers (instead of POJO classes):
```java
// Preferred in Java 17+
public record Person(String name, int age) {}

// Instead of verbose class with getters
```

### Use Sealed Classes (When Applicable)
For controlled inheritance hierarchies:
```java
public sealed class Shape permits Circle, Rectangle, Triangle {}
```

### Pattern Matching (When Applicable)
Use instanceof patterns:
```java
// Java 17+ style
if (obj instanceof String str) {
    System.out.println("String length: " + str.length());
}

// Instead of: String str = (String) obj;
```

### Text Blocks (When Applicable)
For multiline strings:
```java
// Java 17+ style
String json = """
    {
        "name": "example",
        "type": "demo"
    }
    """;
```

## Error Handling

### Exceptions
- Use checked exceptions sparingly in learning examples
- Prefer runtime exceptions for common error cases
- Always document exception behavior in Javadoc

```java
/**
 * @throws IllegalArgumentException if value is negative
 */
public void setValue(int value) {
    if (value < 0) {
        throw new IllegalArgumentException("Value must be non-negative");
    }
    this.value = value;
}
```

### Try-Catch
Only catch exceptions you can handle meaningfully:
```java
try {
    // operation
} catch (IOException e) {
    System.err.println("Failed to read file: " + e.getMessage());
    // recovery or rethrow
}
```

## Import Organization

Order imports as:
1. Java standard library (`java.*`, `javax.*`)
2. Third-party libraries (`org.*`, `com.*`)
3. Local project imports
4. Static imports (end of list)

```java
import java.util.*;
import java.util.stream.*;

import org.example.util.Helper;

import static java.util.stream.Collectors.*;
```

## Performance Notes

- Prefer clarity over micro-optimizations in learning code
- Comment non-obvious performance decisions
- Use Java 17 features that provide performance benefits

```java
// Use var for local variables where type is clear (Java 10+)
var list = new ArrayList<String>();  // Type inferred

// Avoid StringBuilder in simple loops when clarity is priority
// (Compiler optimizes simple + in loops anyway)
```

## Testing Expectations

### Unit Testable Code
Write methods that are easy to unit test:
- Small, single-responsibility methods
- Avoid global state
- Prefer dependency injection over static dependencies

### Example Classes
When creating demo/example classes:
- Provide `main()` method showing usage
- Keep examples small and focused
- Document expected output

```java
public class StreamExample {
    public static void main(String[] args) {
        // Example usage
        List<Integer> numbers = List.of(1, 2, 3, 4, 5);
        List<Integer> doubled = doubleNumbers(numbers);
        System.out.println(doubled);  // Output: [2, 4, 6, 8, 10]
    }
    
    public static List<Integer> doubleNumbers(List<Integer> numbers) {
        // implementation
    }
}
```

## Documentation Files

### Topic READMEs
Each learning module includes `README.md`:
- What the topic covers
- Which Java features/patterns are demonstrated
- How to run examples
- Key learning points and references

### Example:
```markdown
# Streams API

## Concepts Covered
- Stream creation from collections
- Intermediate operations (filter, map, flatMap)
- Terminal operations (collect, reduce, forEach)

## Running Examples
```bash
mvn exec:java -Dexec.mainClass=org.example.streams.StreamBasics
```

## Key Learning Points
- Streams are lazy...
- ...
```

## Compliance Checklist

Before committing code:
- [ ] Code compiles without warnings (`mvn compile`)
- [ ] Naming conventions followed
- [ ] Comments explain non-obvious logic
- [ ] No unnecessary imports
- [ ] Line length ≤ 120 characters
- [ ] Proper indentation (4 spaces)
- [ ] Files include package declaration
- [ ] Example classes have `main()` method
- [ ] Topic README updated (if new module)

## Tooling

### Maven Compilation
```bash
mvn clean compile
```

### Running Examples
```bash
mvn exec:java -Dexec.mainClass=org.example.topic.ClassName
```

### Checking Code Quality
- Use IDE inspections (IntelliJ IDEA built-in)
- Keep warnings at zero
- Format code with IDE (⌘+Option+L on macOS)
