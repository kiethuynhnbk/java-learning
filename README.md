# Java Learning Sandbox

A personal Java 17 learning project dedicated to exploring core language features, design patterns, and modern Java capabilities.

## Quick Start

### Build
```bash
mvn clean compile
```

### Run
```bash
mvn exec:java -Dexec.mainClass=org.example.Main
```

Expected output:
```
Hello and welcome to java 17 , this is dev!
i = 1
i = 2
i = 3
i = 4
i = 5
```

## Project Goals

This project serves as a hands-on lab for learning and practicing:
- Object-Oriented Programming (OOP) principles and patterns
- Collections Framework and Generics
- Streams API and functional programming
- Lambda expressions and method references
- Concurrency and threading
- Java 17+ modern features (records, sealed classes, pattern matching)

## Project Structure

```
java_learning/
├── pom.xml                          Maven build configuration
├── src/
│   └── main/
│       └── java/
│           └── org/example/         Root package for learning modules
│               ├── Main.java        Entry point
│               ├── oop/             OOP patterns and principles
│               ├── collections/     Collections and generics
│               ├── streams/         Streams API examples
│               ├── lambdas/         Lambda expressions
│               ├── concurrency/     Threading and concurrency
│               └── java17/          Java 17+ features
├── docs/                            Documentation
└── plans/                           Development plans and templates
```

## Development Roadmap

| Phase | Topic | Status |
|-------|-------|--------|
| Phase 1 | Java Basics | In Progress |
| Phase 2 | OOP Patterns | Planned |
| Phase 3 | Collections & Generics | Planned |
| Phase 4 | Streams & Lambdas | Planned |
| Phase 5 | Concurrency | Planned |
| Phase 6 | Java 17+ Features | Planned |

See [Project Roadmap](./docs/project-roadmap.md) for detailed planning.

## Code Standards

All code follows these conventions:
- **Packages:** `org.example.<topic>` (e.g., `org.example.streams`)
- **Classes:** PascalCase naming
- **Methods:** camelCase naming
- **Java 17 style:** Prefer records, sealed classes, and pattern matching where appropriate
- **Comments:** Document complex logic and design decisions

For complete guidelines, see [Code Standards](./docs/code-standards.md).

## Building Examples

Add new learning modules under `src/main/java/org/example/<topic>/`. Each topic directory should contain:
- Example classes demonstrating core concepts
- Main or runner class for testing
- Clear, documented code with examples

## Architecture

This is a standalone CLI application with:
- No external dependencies (unless needed for specific learning)
- Modular structure by topic
- Simple entry point in `Main.java`

See [System Architecture](./docs/system-architecture.md) for growth patterns.

## Requirements

- Java 17 or higher
- Maven 3.6+

## License

Personal learning project.
