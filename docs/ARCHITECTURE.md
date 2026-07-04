# Architecture

## Overview

Photo Duplicate Finder Pro follows a layered architecture based on the Single Responsibility Principle (SRP) and Clean Architecture concepts.

The application is designed to efficiently scan large file systems, extract metadata, detect duplicate images, and provide a safe review interface before any deletion.

---

## High Level Architecture

```
Browser (Thymeleaf UI)
        │
        ▼
Controller Layer
        │
        ▼
Application Service Layer
        │
 ┌──────┼────────────┐
 ▼      ▼            ▼
Scanner Metadata   Report
Service Service    Service
        │
        ▼
Hash Service
        │
        ▼
Duplicate Detection Service
        │
        ▼
Persistence Layer
        │
        ▼
Database
```

---

## Package Structure

```
config/
controller/
dto/
entity/
repository/
service/
    scanner/
    metadata/
    hash/
    duplicate/
    report/
util/
exception/
scheduler/
```

---

## Design Principles

- Single Responsibility Principle
- Constructor Injection
- Layered Architecture
- Configuration Driven
- Batch Processing
- Immutable DTOs where appropriate
- Centralized Exception Handling

---

## Future Enhancements

- Multi-threaded scanning
- Virtual Threads (Java 21)
- SQLite Cache
- Resume Interrupted Scan
- AI Based Similar Image Detection
- Docker Support
