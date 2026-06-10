# Project Roadmap

Learning roadmap for the Java 17 sandbox, organized by phase with goals, milestones, and progress tracking.

## Roadmap Overview

```
Phase 1          Phase 2          Phase 3           Phase 4           Phase 5           Phase 6
Java Basics   →  OOP Patterns  →  Collections   →  Streams/         →  Concurrency  →  Java 17+
(Current)        (Planned)        Generics         Lambdas            (Planned)        (Planned)
                                  (Planned)        (Planned)
```

## Phase 1: Java Basics (Current)

**Status:** In Progress  
**Duration:** 1 week  
**Goal:** Set up project foundation and verify build process

### What's Covered
- Java 17 project setup with Maven
- Basic syntax and control flow
- HelloWorld and simple iteration
- Project documentation and standards

### Deliverables
- [x] Maven POM configuration
- [x] Main.java entry point
- [x] README.md (quick start guide)
- [x] project-overview-pdr.md (vision & requirements)
- [x] codebase-summary.md (structure overview)
- [x] code-standards.md (style guide)
- [x] system-architecture.md (design)
- [x] project-roadmap.md (this file)

### Success Criteria
- [x] Project compiles without warnings
- [x] Main.java runs and produces expected output
- [x] All documentation complete and accurate
- [x] Development standards established
- [ ] Phase 2 planning complete

### Key Learning Points
- Java project structure (src/main/java convention)
- Maven basics (compile, exec goals)
- Control flow (for loops, System.out)

### Next Steps
- Plan Phase 2 in detail
- Identify key OOP patterns to demonstrate
- Design example classes for OOP module

---

## Phase 2: OOP Patterns & Principles

**Status:** Planned  
**Duration:** 1-2 weeks  
**Goal:** Understand core OOP concepts through hands-on examples

### What Will Be Covered
- **Inheritance** — Superclass, subclass, extending behavior
- **Polymorphism** — Method overriding, runtime dispatch
- **Encapsulation** — Access modifiers, getters/setters, information hiding
- **Composition** — HAS-A relationships, delegation
- **Abstraction** — Abstract classes and methods

### Planned Files
```
org.example/oop/
├── Inheritance.java       (4-5 classes demonstrating hierarchy)
├── Polymorphism.java      (Method overriding examples)
├── Encapsulation.java     (Private fields, access control)
├── Composition.java       (Object composition patterns)
├── OopRunner.java         (Entry point with all examples)
└── README.md              (Topic guide)
```

### Success Criteria
- [ ] 4-5 example classes created and working
- [ ] OopRunner executes all examples without error
- [ ] README documents each concept clearly
- [ ] Code follows established standards (zero warnings)
- [ ] At least one design pattern applied (e.g., Strategy)

### Key Learning Points
- Difference between inheritance and composition
- Method overriding and polymorphic behavior
- Access modifiers and encapsulation benefits
- When to use abstract classes vs. interfaces

### Dependencies
- Depends on Phase 1 completion (project structure stable)

---

## Phase 3: Collections & Generics

**Status:** Planned  
**Duration:** 2 weeks  
**Goal:** Master Java's collection framework and generic type parameters

### What Will Be Covered
- **Lists** — ArrayList, LinkedList, usage patterns
- **Sets** — HashSet, TreeSet, uniqueness, ordering
- **Maps** — HashMap, TreeMap, key-value relationships
- **Generic Types** — Type parameters, bounded wildcards, PECS principle
- **Iterators** — Traversal patterns, enhanced for-loop

### Planned Files
```
org.example/collections/
├── ListExamples.java           (List operations, iteration)
├── SetExamples.java            (Unique elements, ordering)
├── MapExamples.java            (Key-value mappings)
├── GenericsBasics.java         (Generic classes and methods)
├── WildcardsAndBounds.java     (? extends, ? super, type safety)
├── CollectionsRunner.java      (Entry point)
└── README.md                   (Topic guide)
```

### Success Criteria
- [ ] Examples for List, Set, Map, and generics
- [ ] Runner executes all examples
- [ ] README explains collection use cases and performance
- [ ] Demonstrate wildcard and bounded type parameters
- [ ] Code compiles without warnings

### Key Learning Points
- When to use List vs. Set vs. Map
- Performance trade-offs (ArrayList vs. LinkedList)
- Generic type erasure and implications
- Upper bounded wildcards (? extends) and lower bounded (? super)

### Dependencies
- Depends on Phase 2 (understanding OOP base)

---

## Phase 4: Streams API & Lambdas

**Status:** Planned  
**Duration:** 2 weeks  
**Goal:** Learn functional programming with Streams and Lambda expressions

### What Will Be Covered

#### Streams Module
- Stream creation (from collections, arrays, ranges)
- Intermediate operations (filter, map, flatMap, distinct, sorted)
- Terminal operations (collect, reduce, forEach, findFirst, count)
- Lazy evaluation and performance

#### Lambdas Module
- Functional interfaces (Function, Predicate, Consumer, Supplier)
- Lambda syntax and scoping
- Method references (::reference notation)
- Variable capture (effectively final)

### Planned Files
```
org.example/streams/
├── StreamBasics.java            (Creation, fundamental ops)
├── FilteringAndMapping.java     (filter, map, flatMap)
├── Reduction.java               (reduce, collect)
├── StreamRunner.java            (Entry point)
└── README.md                    (Topic guide)

org.example/lambdas/
├── LambdaBasics.java            (Functional interfaces, syntax)
├── MethodReferences.java        (:: notation and equivalents)
├── LambdaRunner.java            (Entry point)
└── README.md                    (Topic guide)
```

### Success Criteria
- [ ] Stream examples showing all major operations
- [ ] Lambda examples with functional interfaces
- [ ] Method reference examples
- [ ] README explains lazy evaluation benefits
- [ ] Performance characteristics documented

### Key Learning Points
- Declarative vs. imperative data processing
- Intermediate vs. terminal operations
- Lazy evaluation and early termination
- Lambda variable capture rules
- Method reference shorthand

### Dependencies
- Depends on Phase 3 (collections provide stream sources)

---

## Phase 5: Concurrency & Threading

**Status:** Planned  
**Duration:** 2-3 weeks  
**Goal:** Understand concurrent programming and thread safety

### What Will Be Covered
- **Threading Basics** — Thread creation, lifecycle, Runnable
- **Synchronization** — Synchronized blocks/methods, visibility, happens-before
- **Locks** — ReentrantLock, ReadWriteLock, StampedLock
- **Atomic Operations** — AtomicInteger, ConcurrentHashMap
- **Executor Framework** — Thread pools, Future, ExecutorService
- **Higher-level Constructs** — CountDownLatch, CyclicBarrier, Semaphore

### Planned Files
```
org.example/concurrency/
├── ThreadBasics.java            (Thread creation, lifecycle)
├── Synchronization.java         (synchronized, visibility)
├── Locks.java                   (Lock API, reentrant locks)
├── AtomicAndConcurrent.java    (Atomic classes, thread-safe collections)
├── ExecutorService.java         (Thread pools, futures)
├── HigherLevelConstructs.java  (Latches, barriers, semaphores)
├── ConcurrencyRunner.java       (Entry point)
└── README.md                    (Topic guide)
```

### Success Criteria
- [ ] Examples of race conditions and solutions
- [ ] Thread pool and ExecutorService examples
- [ ] Examples of concurrent collections
- [ ] README explains happens-before relationships
- [ ] Zero data races in demonstrated code

### Key Learning Points
- Race conditions and data races
- Synchronization mechanisms and performance
- Thread pools vs. unbounded threading
- Visibility and ordering guarantees
- When to use locks vs. atomic vs. concurrent collections

### Dependencies
- Depends on Phase 1 (foundation)
- Optional: Phase 2 for design patterns in concurrent contexts

---

## Phase 6: Java 17+ Modern Features

**Status:** Planned  
**Duration:** 1-2 weeks  
**Goal:** Explore Java 17 and later language enhancements

### What Will Be Covered
- **Records** — Immutable data carriers, compact constructors
- **Sealed Classes** — Controlled inheritance hierarchies, pattern matching
- **Pattern Matching** — instanceof patterns, switch expressions
- **Text Blocks** — Multiline strings with formatting
- **Enhanced Switch** — Switch expressions with arrows

### Planned Files
```
org.example/java17/
├── Records.java                 (Record declarations, benefits)
├── SealedClasses.java          (Sealed hierarchies, exhaustiveness)
├── PatternMatching.java        (instanceof patterns, switch)
├── TextBlocks.java             (Multiline strings)
├── SwitchExpressions.java      (Switch as expression)
├── Java17Runner.java           (Entry point)
└── README.md                   (Topic guide)
```

### Success Criteria
- [ ] Record examples showing immutability
- [ ] Sealed class hierarchy with exhaustiveness checking
- [ ] Pattern matching examples in code
- [ ] Text blocks demonstrating formatting
- [ ] README explains Java 17 benefits

### Key Learning Points
- Records eliminate boilerplate for data carriers
- Sealed classes enable precise domain modeling
- Pattern matching reduces verbosity and improves type safety
- Text blocks improve readability for multiline strings

### Dependencies
- Depends on Phase 2 (understands classes and hierarchies)
- Independent learning (doesn't require other phases)

---

## Overall Timeline

| Phase | Name | Duration | Start | End | Status |
|-------|------|----------|-------|-----|--------|
| 1 | Java Basics | 1 week | Jun 2026 | Jun 2026 | In Progress |
| 2 | OOP Patterns | 1-2 weeks | Jun 2026 | Jul 2026 | Planned |
| 3 | Collections & Generics | 2 weeks | Jul 2026 | Jul 2026 | Planned |
| 4 | Streams & Lambdas | 2 weeks | Jul 2026 | Aug 2026 | Planned |
| 5 | Concurrency | 2-3 weeks | Aug 2026 | Aug 2026 | Planned |
| 6 | Java 17+ Features | 1-2 weeks | Sep 2026 | Sep 2026 | Planned |

**Total Project Duration:** 9-12 weeks

---

## Milestones & Checkpoints

### Checkpoint 1: Phase 1 Complete ✓
- Documentation established
- Build system verified
- Development standards in place

### Checkpoint 2: Phase 2 Complete
- OOP module with 4-5 working examples
- Comprehensive README for OOP concepts
- Code quality verified (zero warnings)

### Checkpoint 3: Phase 3 Complete
- Collections examples for List, Set, Map
- Generics and wildcards demonstrated
- Performance comparison notes

### Checkpoint 4: Phase 4 Complete
- Streams examples showing all major operations
- Lambdas and method references practiced
- Lazy evaluation demonstrated

### Checkpoint 5: Phase 5 Complete
- Thread safety concepts demonstrated
- Executor framework examples
- Concurrent collections usage

### Checkpoint 6: Phase 6 Complete ✓
- Records, sealed classes, patterns examples
- Modern Java 17 features showcased
- Project learning objectives achieved

---

## Learning Progression

```
Phase 1: Foundational (syntax, structure)
    ↓
Phase 2: Design (OOP principles)
    ↓
Phase 3: Composition (combining objects via collections)
    ↓
Phase 4: Functional (lambdas, streams)
    ↓
Phase 5: Scalability (concurrency, thread safety)
    ↓
Phase 6: Modernization (Java 17+ features)
```

## Success Metrics

By project completion, you should:
- [ ] Understand core Java OOP principles
- [ ] Effectively use collections and generics
- [ ] Write functional code with streams and lambdas
- [ ] Build thread-safe concurrent programs
- [ ] Leverage modern Java 17+ language features
- [ ] Write clean, documented, standards-compliant Java code

## Future Enhancements (Beyond Phase 6)

Possible expansions if learning continues:
- **Testing:** JUnit 5 examples and unit testing practices
- **I/O:** File operations, streams, NIO
- **Networking:** Socket programming basics
- **Reflection & Annotation:** Advanced metaprogramming
- **Module System:** Java 9+ module declarations
- **Web Basics:** REST with simple framework

These are **out of scope** for the current 6-phase roadmap but could extend the project.

---

## Documentation Updates

This roadmap is a living document. Update it when:
- Completing a phase (mark status as "Complete")
- Adjusting timeline or scope
- Discovering new learning goals
- Consolidating lessons learned

Last updated: Phase 1 (Jun 2026)
