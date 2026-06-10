# System Architecture

Overview of the system design and intended growth pattern for the Java learning project.

## Architecture Overview

This is a **standalone CLI application** with a modular, topic-based architecture. No server, database, or external services are involved.

```
┌─────────────────────────────────────────────────┐
│         Java Learning Sandbox (CLI)              │
├─────────────────────────────────────────────────┤
│  Entry Point: org.example.Main                   │
│  (Delegates to topic modules)                    │
├─────────────────────────────────────────────────┤
│  Topic Modules (by phase):                       │
│  ├─ org.example.oop                 (Phase 2)   │
│  ├─ org.example.collections         (Phase 3)   │
│  ├─ org.example.streams             (Phase 4)   │
│  ├─ org.example.lambdas             (Phase 4)   │
│  ├─ org.example.concurrency         (Phase 5)   │
│  └─ org.example.java17              (Phase 6)   │
└─────────────────────────────────────────────────┘
```

## Module Structure

### Phase 1: Java Basics (Current)
```
org.example/
└── Main.java                (Entry point, minimal demo)
```

### Phase 2: OOP Patterns
```
org.example/oop/
├── Inheritance.java        (Superclass, subclass concepts)
├── Polymorphism.java       (Method overriding, runtime dispatch)
├── Encapsulation.java      (Access modifiers, getters/setters)
├── Composition.java        (HAS-A relationships)
├── OopRunner.java          (Runner class with examples)
└── README.md               (Topic guide)
```

### Phase 3: Collections & Generics
```
org.example/collections/
├── ListExamples.java       (ArrayList, LinkedList, usage)
├── SetExamples.java        (HashSet, TreeSet, usage)
├── MapExamples.java        (HashMap, TreeMap, usage)
├── GenericsBasics.java     (Generic classes, methods, bounds)
├── WildcardsAndBounds.java (? extends, ? super, PECS)
├── CollectionsRunner.java  (Example runner)
└── README.md               (Topic guide)
```

### Phase 4: Streams & Lambdas
```
org.example/streams/
├── StreamBasics.java       (Creation, intermediate ops)
├── FilteringAndMapping.java (filter, map, flatMap)
├── Reduction.java          (reduce, collect, terminal ops)
├── StreamRunner.java       (Example runner)
└── README.md               (Topic guide)

org.example/lambdas/
├── LambdaBasics.java       (Functional interfaces, lambda syntax)
├── MethodReferences.java   (::reference notation)
├── LambdaRunner.java       (Example runner)
└── README.md               (Topic guide)
```

### Phase 5: Concurrency
```
org.example/concurrency/
├── ThreadBasics.java       (Thread creation, Runnable)
├── Synchronization.java    (synchronized, locks, visibility)
├── ExecutorService.java    (Thread pools, futures)
├── ConcurrentCollections.java (ConcurrentHashMap, etc.)
├── ConcurrencyRunner.java  (Example runner)
└── README.md               (Topic guide)
```

### Phase 6: Java 17+ Features
```
org.example/java17/
├── Records.java            (Record declarations, immutability)
├── SealedClasses.java      (Sealed class hierarchies)
├── PatternMatching.java    (instanceof patterns, switch)
├── TextBlocks.java         (Multiline strings)
├── Java17Runner.java       (Example runner)
└── README.md               (Topic guide)
```

## Execution Flow

### Phase 1 (Current)
```
$ mvn exec:java -Dexec.mainClass=org.example.Main
    ↓
org.example.Main.main()
    ↓
Outputs: "Hello and welcome..."
         Loop iterations
    ↓
Exit (success)
```

### Phase 2+ (Planned)
```
$ mvn exec:java -Dexec.mainClass=org.example.topic.TopicRunner
    ↓
TopicRunner.main()
    ↓
Creates examples, demonstrates concepts
    ↓
Outputs to console
    ↓
Exit (success)
```

## Build System

**Tool:** Apache Maven 3.6+

```
pom.xml
├── groupId: org.example
├── artifactId: java_learning
├── version: 1.0-SNAPSHOT
├── Java 17 (compiler.source, compiler.target)
├── UTF-8 encoding
└── No external dependencies (core Java only)
```

### Build Phases
```bash
mvn clean       # Remove target/ directory
mvn compile     # Compile src/main/java
mvn exec:java   # Run example classes
```

## Code Organization Principles

### Modularity
- **One topic per package** → independent learning units
- **Small, focused classes** (< 100 lines when possible)
- **Clear entry points** → main() method in runner classes

### Maintainability
- **Self-documenting code** → clear naming, minimal comments
- **No cross-module dependencies** → learn topics independently
- **Consistent style** → follows Code Standards

### Testability
- **Functional examples** → can be run and verified
- **No global state** → easier to understand execution
- **Future: JUnit integration** → if testing scope expands

## Dependencies & External Interfaces

### Dependencies
- **Java Standard Library only** (no external JAR dependencies)
- **Maven** for build automation
- **Java 17+ JDK** for compilation and execution

### No External Interfaces
- No network calls
- No database connections
- No file I/O (except reading source files during compilation)
- No external configuration files

## Performance & Non-Functional Characteristics

### Performance
- **Not optimized for speed** — clarity over performance
- Example code may not demonstrate production-grade efficiency
- Learning focus trumps optimization

### Memory
- Single-threaded in Phase 1-4
- Concurrency examples (Phase 5) may allocate threads
- No memory constraints for learning project

### Scalability
- Not applicable — learning project, not production
- Examples demonstrate concepts at scale, not achieving scale

### Availability & Reliability
- Console application — no uptime requirements
- Crash-safe: developers can restart and continue
- No data persistence layer

## Growth & Extensibility

### Adding a New Topic Module

1. Create package: `org.example.<topic>`
2. Add example classes (1-5 classes per topic)
3. Create runner class with `main()` method
4. Add README.md to package root
5. Update `docs/project-roadmap.md` with progress
6. Update `docs/codebase-summary.md` with structure

### Example: Adding Phase 2 (OOP)

```bash
mkdir -p src/main/java/org/example/oop
# Create .java files in oop/
# Create src/main/java/org/example/oop/README.md
```

### Evolving Main.java
Phase 1 Main.java is minimal and standalone. As project grows:
- **Option A:** Keep Main.java simple, add topic runners
- **Option B:** Enhance Main.java to dispatch to topic menus
- **Recommendation:** Option A (loose coupling, independent topics)

## Documentation Architecture

```
docs/
├── README.md (project root)           User-facing quick start
├── project-overview-pdr.md            Vision, goals, requirements
├── codebase-summary.md                Current state, growth pattern
├── code-standards.md                  Naming, style, Java 17 preferences
├── system-architecture.md             This file
└── project-roadmap.md                 Phase tracking, milestones

org/example/<topic>/
└── README.md                          Topic-specific guide, concepts, examples
```

## Design Patterns Used

### Module Pattern
Each topic is a self-contained module with:
- Related example classes
- Runner class for execution
- README documentation

### Example Pattern
Example classes demonstrate a concept:
- Small, focused scope
- `main()` method for standalone execution
- Clear, commented code

### Runner Pattern
Runner classes aggregate and orchestrate examples:
```java
public class OopRunner {
    public static void main(String[] args) {
        inheritanceExample();
        polymorphismExample();
        encapsulationExample();
    }
}
```

## Phases & Milestones

| Phase | Focus | Classes | Entry Point |
|-------|-------|---------|-------------|
| **1** | Java Basics | 1 | `Main.main()` |
| **2** | OOP Patterns | 4-5 | `OopRunner.main()` |
| **3** | Collections & Generics | 5-6 | `CollectionsRunner.main()` |
| **4** | Streams & Lambdas | 6-7 | Topic runners |
| **5** | Concurrency | 5-6 | `ConcurrencyRunner.main()` |
| **6** | Java 17+ Features | 5-6 | `Java17Runner.main()` |

## Security Considerations

### Scope
- Single-developer learning project
- No user input or untrusted data
- No sensitive information handling
- Console I/O only

### No Security Requirements
- No authentication
- No authorization
- No encryption
- No audit logging

## Summary

The architecture is:
- **Simple:** No frameworks, databases, or external services
- **Modular:** Topic-based packages enable independent learning
- **Extensible:** Easy to add new topics following established pattern
- **Maintainable:** Clear structure, consistent style, focused scope
- **Runnable:** Each module has entry point for immediate execution

This design supports the learning goal: explore Java concepts through hands-on, runnable examples organized by topic.
