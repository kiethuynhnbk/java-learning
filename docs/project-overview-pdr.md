# Java Learning Sandbox — Project Overview & PDR

## Project Purpose

This project is a personal Java 17 learning sandbox designed to explore, practice, and master core Java language features, design patterns, and modern capabilities through hands-on examples.

## Vision

Build a modular, well-documented collection of Java learning examples that serve as:
- A reference library for Java 17+ features
- A practice ground for OOP principles and design patterns
- A testbed for concurrent and functional programming concepts

## Success Criteria

- Working, documented examples for each major Java topic
- Code that compiles without warnings (Java 17 compiler)
- Clear comments explaining non-obvious logic
- Modular structure that allows independent topic exploration
- README and docs that guide a learner through each phase

## Learning Goals

### Core Goals
1. **Object-Oriented Programming** — Inheritance, polymorphism, encapsulation, composition
2. **Collections & Generics** — Working effectively with Java collections and generic types
3. **Streams API & Functional Programming** — Modern data processing with streams and lambdas
4. **Concurrency** — Threading, synchronization, and modern concurrent utilities
5. **Java 17+ Features** — Records, sealed classes, pattern matching, text blocks

### Secondary Goals
- Build clean, readable, maintainable code
- Practice effective error handling and logging
- Explore design patterns (Factory, Singleton, Strategy, etc.)
- Understand performance implications of language choices

## Non-Goals

- Production deployment or enterprise scalability
- External service integration or networking
- Web framework or REST API development
- Database connectivity (unless learning-focused)
- Third-party library mastery (focus is core Java)

## Scope

### Included
- Core Java language features and APIs
- Standard library (collections, streams, concurrency, etc.)
- Java 17 specific enhancements
- Design patterns in Java context

### Excluded
- Spring Framework or other enterprise frameworks
- Cloud deployment or containerization
- Microservices or distributed systems
- GUI or JavaFX development
- Mobile or Android development

## Non-Functional Requirements

| Requirement | Details |
|-------------|---------|
| **Language** | Java 17 |
| **Build Tool** | Maven 3.6+ |
| **Code Quality** | Zero compiler warnings, readable code |
| **Documentation** | Inline comments for complex logic, topic READMEs |
| **Dependencies** | Minimize external dependencies unless needed for learning |

## Development Phases

| Phase | Focus | Status |
|-------|-------|--------|
| **Phase 1** | Java Basics & Project Setup | In Progress |
| **Phase 2** | OOP Patterns & Principles | Planned |
| **Phase 3** | Collections & Generics | Planned |
| **Phase 4** | Streams API & Lambdas | Planned |
| **Phase 5** | Concurrency & Threading | Planned |
| **Phase 6** | Java 17+ Modern Features | Planned |

## Key Metrics

- **Code Coverage:** All examples runnable via main class or standalone runners
- **Documentation:** Every topic has a README with example usage
- **Module Count:** Grows from 1 (Phase 1) to 6+ (Phase 6)
- **Learning Velocity:** 1-2 topics per development cycle

## Constraints & Assumptions

- Single developer (personal project)
- No external service dependencies
- Maven as sole build tool (no Gradle or other tools)
- Standard library focused (junit for testing if needed)
- Standalone CLI application (no server required)

## Success Indicators

A phase is complete when:
- All planned examples are implemented and compile
- Code follows established standards (no warnings)
- README and inline documentation is clear
- Examples can be run and produce expected output
- Next phase dependencies are identified
