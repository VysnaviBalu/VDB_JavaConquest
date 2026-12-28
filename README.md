# VDB_JavaConquest

A hands-on Java repo, built one concept at a time. Core OOP topics are written
twice, first as tutorial code and then rebuilt with production practices, to
show the gap between "it works" and "I'd ship it".

> **Status:** core Java complete. Generics, streams and lambdas are next.
> Enterprise-level work (Spring, testing, microservices) lives in the companion repos below.

## How to read this repo

1. Open a `production/` folder to see the improved version.
2. Compare it with the matching `local/` folder to see what changed and why.
3. Topics without a `local/production` split are single-level exercises (listed below).

## Learning approach

Tutorials teach syntax. They rarely show why a senior engineer's code looks
different from a beginner's for the same problem. For core OOP topics, each
concept is implemented at two levels:

### 🟢 `local/`: tutorial level
The first pass, as taught. Simple and working, focused on understanding the concept.
Little validation and no error handling.

### 🟡 `production/`: production level
The same concept rebuilt with real-world practices, applied where they fit:

- Input validation and meaningful exceptions (with the cause preserved)
- Encapsulation: private final fields, controlled access
- Immutability and defensive copying
- SLF4J logging instead of `System.out.println`
- Correct, consistent `equals` and `hashCode`
- `BigDecimal` for money and `java.time` for dates
- Time and space complexity noted on non-trivial methods
- Plain Java: no framework dependencies (Lombok appears only in the Classes & Objects comparison)

## Topics

### Built at two levels (local → production)

| Topic | Local | Production |
|---|---|---|
| Arithmetic operations | ✅ | ✅ |
| Encapsulation | ✅ | ✅ |
| Abstraction | | ✅ |
| Single inheritance | ✅ | ✅ |
| Multi-level inheritance | | ✅ |
| Hierarchical inheritance | ✅ | ✅ |
| Polymorphism (overloading) | ✅ | ✅ |
| Exception handling | ✅ | ✅ |

### Single-level exercises

| Package | Topic | Highlights |
|---|---|---|
| `interfaceimplementation` | Interfaces, Builder | Report exporters (CSV, JSON, text) behind one interface |
| `keywords` | `static`, `this`, `final`, `super` | Library book catalog, static factory, utility class |
| `scanner` | Input parsing | Console expense tracker, `BigDecimal` |
| `strings`, `predefinedclasses` | `String`, wrappers, regex | `TextUtils` |
| `readwritefiles` | File I/O | `java.nio.file` vs. `java.io.File` |
| `collections` | Collections | List, Set, Map, Queue |
| `threads` | Concurrency basics | `Thread`, `Runnable`, `synchronized`, `join` |
| `socket` | Networking | TCP, UDP, chat app (sockets + threads + AWT) |
| `eventdriven` | Events | AWT/Swing listeners, calculator |
| `inheritance.composition` | Composition vs. inheritance | `Car` and `Engine` |
| `realworld` | Design in practice | Immutable classes, Builder, records, Lombok, `equals`/`hashCode`, Strategy pattern |

### Featured example: Library service
`exceptionhandling/production` shows how the ideas combine: custom checked and
unchecked exceptions, validation before state changes, an injectable `Clock`
for testable dates, `Optional` lookups, `BigDecimal` fines and a receipt.

## Design principles practiced

- **Composition over inheritance** and constructor injection
- **Program to interfaces** so new implementations need no changes to callers
- **Immutability** with records, `final` fields and builders
- **Fail fast** with validation, and keep the original exception as the cause
- **Strategy pattern** replacing nested `if-else` chains

## Learning roadmap

**Status:** ✅ Completed · 🟨 In progress · ⬜ Planned.
A step is marked ✅ only when its code is pushed.

### 🏛️ Module 1: Structural foundations and clean code

| Step | Topic | Focus | Status |
|---|---|---|---|
| 1 | Classes and objects | Immutability, Builder vs. records vs. beans, defensive copying, `equals`/`hashCode` | ✅ |
| 2 | Conditionals and Strategy | Removing nested `if-else`, Open/Closed principle, polymorphic execution | ✅ |
| 3 | Inheritance vs. composition | Fragile base class, tight vs. loose coupling, interface-driven design, DI concepts | 🟨 |

### ⚙️ Module 2: Data, memory and streams

| Step | Topic | Focus | Status |
|---|---|---|---|
| 4 | Collections and thread safety | List/Map/Set internals, fail-fast iterators, `ConcurrentHashMap` | 🟨 |
| 5 | Functional programming and streams | Lambdas, lazy evaluation, primitive streams | ⬜ |
| 6 | Exceptions and resource management | Checked vs. unchecked, custom exceptions, try-with-resources | 🟨 |

### 🚀 Module 3: Advanced architecture and concurrency

| Step | Topic | Focus | Status |
|---|---|---|---|
| 7 | Generics | Type erasure, wildcards, reflection, annotations | ⬜ |
| 8 | Concurrency and virtual threads | Java Memory Model, locks, `CompletableFuture`, virtual threads (Java 21) | 🟨 |
| 9 | Memory management and GC | G1/ZGC, heap dumps, leak detection | ⬜ |

### 🌐 Module 4: Enterprise scale

| Step | Topic | Focus | Status |
|---|---|---|---|
| 10 | I/O, JDBC and scaling | NIO, pagination, streaming from the database | 🟨 |

## Known improvements

- More unit tests. One test exists so far (`ArithmeticOperationsTest`); JUnit and Mockito continue in the Spring repo.
- Replace remaining `System.out` calls with SLF4J logging in single-level exercises.
- Tutorial-level code (threads, sockets chat, AWT calculator) is intentionally left unpolished.

## Run it

**Requirements:** Java 21, Maven.

```bash
git clone https://github.com/<your-username>/VDB_JavaConquest.git
cd VDB_JavaConquest
mvn compile
```

Open the project in IntelliJ and run any class that has a `main` method.
Tests: `mvn test`.

Some file exercises read `Example.txt` at the project root.

## Tech stack

- Java 21
- Maven
- SLF4J + Logback
- JUnit 5

## Companion repos

| Repo | Purpose | Level |
|---|---|---|
| [VDB_DSAConquest](https://github.com/<your-username>/VDB_DSAConquest) | DSA and LeetCode practice, grouped by pattern | n/a |
| [VDB_SpringConquest](https://github.com/<your-username>/VDB_SpringConquest) | Spring Boot, JUnit, Mockito | 🔴 Enterprise |
| [VDB_MicroservicesConquest](https://github.com/<your-username>/VDB_MicroservicesConquest) | Microservices, observability, Docker | ⚫ Platform |

Enterprise and platform concerns (frameworks, testing infrastructure, distributed
systems) are built in the companion repos, where they are first-class concerns
rather than add-ons to a plain Java concept.

## About

Built by <your Vysnavi Devi Balu> as a structured path from Java fundamentals toward
production backend engineering.
