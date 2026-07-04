# 📸 Photo Duplicate Finder Pro

> **An enterprise-grade duplicate photo detection application built with Java 21, Spring Boot, Thymeleaf, and JPA.**
>
> Safely identify and review duplicate photos using SHA-256 hashing, metadata analysis, and an intuitive web interface before reclaiming valuable disk space.

![Java](https://img.shields.io/badge/Java-21-orange?logo=openjdk)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.x-brightgreen?logo=springboot)
![Maven](https://img.shields.io/badge/Maven-3.9+-blue?logo=apachemaven)
![License](https://img.shields.io/badge/License-MIT-blue)
![Status](https://img.shields.io/badge/Status-Under%20Development-yellow)

---

# 📖 Overview

Managing photos across multiple devices often creates duplicate copies that consume significant storage space.

**Photo Duplicate Finder Pro** helps users identify duplicate images using multiple detection strategies, beginning with **cryptographic SHA-256 hashing** for exact duplicate detection.

The application is designed with enterprise software engineering principles and is intended to serve as both a practical utility and a portfolio-quality Java project.

---

# ✨ Features

## ✅ Current

- Spring Boot 3 Application
- Modern Thymeleaf UI
- Bootstrap 5 Interface
- REST API Architecture
- H2 Database
- Clean Layered Architecture
- Maven Build
- Java 21

---

## 🚧 In Development

- Recursive File Scanner
- Image Metadata Extraction
- SHA-256 Hash Generator
- Duplicate Detection Engine
- Scan Progress Tracking
- Statistics Dashboard

---

## 🎯 Planned Features

### File Scanning

- Recursive folder scanning
- Multi-drive support
- Resume interrupted scans
- Configurable image extensions
- Ignore system folders
- Batch processing

### Duplicate Detection

- Same filename
- Same filename + size
- Exact duplicate detection (SHA-256)
- Similar image detection (Perceptual Hash)

### Metadata

- Image dimensions
- File size
- Created date
- Modified date
- EXIF information
- Camera details
- GPS metadata (optional)

### Reports

- HTML Report
- CSV Export
- Excel Export
- JSON Export

### User Interface

- Live Progress Bar
- Dashboard
- Thumbnail Gallery
- Search
- Filters
- Sorting
- Dark Mode (Planned)

### Safe Cleanup

- Duplicate Review
- Quarantine Folder
- Delete Script Generation
- Restore Support

---

# 🏗️ Architecture

```
                  Browser
                     │
                     ▼
             Spring Boot MVC
                     │
          ┌──────────┴──────────┐
          ▼                     ▼
     Web Controller      REST Controller
          │
          ▼
     Application Service
          │
 ┌────────┼─────────┬───────────┐
 ▼        ▼         ▼           ▼
Scanner Metadata  Hash      Report
Service Service  Service    Service
          │
          ▼
Duplicate Detection Engine
          │
          ▼
Repository Layer
          │
          ▼
Database
```

The project follows:

- Layered Architecture
- SOLID Principles
- Single Responsibility Principle
- Constructor Injection
- Clean Code Practices

---

# 🛠 Technology Stack

| Technology | Purpose |
|------------|----------|
| Java 21 | Programming Language |
| Spring Boot | Backend Framework |
| Spring MVC | Web Layer |
| Spring Data JPA | Persistence |
| Thymeleaf | Server-side UI |
| Bootstrap 5 | Responsive Design |
| H2 Database | Development Database |
| SQLite *(Planned)* | Production Cache |
| Maven | Dependency Management |
| Lombok | Boilerplate Reduction |

---

# 📂 Project Structure

```
photo-duplicate-finder
│
├── docs
│   ├── API.md
│   ├── ARCHITECTURE.md
│   ├── CHANGELOG.md
│   ├── CONTRIBUTING.md
│   ├── DATABASE.md
│   ├── FAQ.md
│   ├── ROADMAP.md
│   └── SCREENSHOTS.md
│
├── src
│   ├── main
│   │   ├── java
│   │   └── resources
│   └── test
│
├── README.md
├── LICENSE
├── pom.xml
└── .gitignore
```

---

# 🚀 Getting Started

## Prerequisites

- Java 21
- Maven 3.9+
- IntelliJ IDEA

---

## Clone Repository

```bash
git clone https://github.com/YOUR_USERNAME/photo-duplicate-finder.git
```

---

## Build

```bash
mvn clean install
```

---

## Run

```bash
mvn spring-boot:run
```

---

Open your browser:

```
http://localhost:8080
```

---

# 📊 Development Roadmap

| Version | Status |
|----------|--------|
| Spring Boot Setup | ✅ |
| Scanner Engine | 🚧 |
| Metadata Extraction | ⏳ |
| SHA-256 Hashing | ⏳ |
| Duplicate Detection | ⏳ |
| HTML Report | ⏳ |
| Thumbnail Gallery | ⏳ |
| Smart Recommendation Engine | ⏳ |
| Similar Image Detection | ⏳ |

See the complete roadmap in **docs/ROADMAP.md**.

---

# 📈 Future Enhancements

- Virtual Threads (Java 21)
- Multi-threaded Hashing
- SQLite Cache
- Docker Support
- Windows Executable
- Linux Support
- macOS Support
- Scheduled Scans
- Email Reports
- AI-assisted Similar Image Detection

---

# 🤝 Contributing

Contributions are welcome!

Please read:

- docs/CONTRIBUTING.md

before submitting a Pull Request.

---

# 📄 License

This project is licensed under the MIT License.

---

# 👨‍💻 Author

**Ashwin Mishra**

Senior Java Developer

- Java
- Spring Boot
- REST APIs
- System Design
- Enterprise Application Development

---

# ⭐ Support

If you find this project useful, please consider giving it a ⭐ on GitHub.

It helps others discover the project and motivates further development.

---

# 📌 Project Status

🚧 **This project is actively under development.**

The initial release focuses on building a high-performance scanning engine capable of processing hundreds of thousands of images efficiently while maintaining a clean and extensible architecture.