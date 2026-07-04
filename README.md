# 📷 Photo Duplicate Finder Pro

> An enterprise-grade duplicate photo detection application built with **Java 21**, **Spring Boot**, **Thymeleaf**, and **JPA**. It intelligently scans your photo collections, detects exact and similar duplicates, and provides a beautiful web interface to safely review and reclaim disk space.

![Java](https://img.shields.io/badge/Java-21-orange)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.x-brightgreen)
![License](https://img.shields.io/badge/License-MIT-blue)
![Status](https://img.shields.io/badge/Status-Under%20Development-yellow)

---

## 📖 Overview

Managing thousands of photos across laptops, phones, external hard drives, and cloud backups often results in duplicate files consuming valuable storage.

**Photo Duplicate Finder Pro** is designed to solve this problem efficiently by identifying duplicate images using enterprise-grade techniques while ensuring **no accidental data loss**.

Unlike traditional duplicate finders that rely only on filename or file size, this application uses **SHA-256 hashing** to guarantee that detected duplicates are truly identical.

---

# ✨ Features

## Current Features

- Spring Boot Web Application
- Modern Thymeleaf UI
- REST API architecture
- Scan endpoint
- H2 Database Integration
- Clean layered architecture

---

## Planned Features

### File Scanner

- Recursive folder scanning
- Multi-drive support
- Configurable scan locations
- Configurable image extensions
- Progress tracking
- Resume interrupted scans

---

### Duplicate Detection

- Same filename detection
- Same filename + size detection
- SHA-256 exact duplicate detection
- Similar image detection (Perceptual Hash)

---

### Metadata Extraction

- Image dimensions
- File size
- File extension
- Date created
- Date modified
- EXIF metadata
- Camera model
- GPS location (optional)

---

### Smart Recommendation Engine

Automatically recommends which file to keep based on:

- Original folder
- Oldest creation date
- Highest resolution
- Presence of EXIF metadata
- User-defined priority folders

---

### Report Generation

- Interactive HTML report
- CSV export
- Excel export
- JSON export

---

### User Interface

- Live progress bar
- Statistics dashboard
- Thumbnail gallery
- Folder explorer
- Search
- Filters
- Sorting

---

### Safe Cleanup

- Review before deleting
- Generate delete script
- Move duplicates to quarantine
- Recover deleted files

---

# 🏗️ Architecture

```
Browser
    │
    ▼
Spring Boot
    │
    ▼
Controller Layer
    │
    ▼
Service Layer
    │
    ├───────────────┐
    ▼               ▼
Scanner        Metadata Reader
    │               │
    └──────┬────────┘
           ▼
      Hash Generator
           ▼
    Duplicate Engine
           ▼
 Recommendation Engine
           ▼
 Report Generator
```

---

# 🛠️ Technology Stack

| Technology | Purpose |
|------------|----------|
| Java 21 | Core language |
| Spring Boot | Backend Framework |
| Spring MVC | REST & Web |
| Spring Data JPA | Database Access |
| Thymeleaf | Server-side UI |
| H2 Database | Development Database |
| SQLite | Production Cache (Planned) |
| Maven | Build Tool |
| Bootstrap 5 | Responsive UI |
| Lombok | Boilerplate Reduction |

---

# 📂 Project Structure

```
src
├── main
│   ├── java
│   │   └── com.lifka.photoduplicatefinder
│   │       ├── config
│   │       ├── controller
│   │       ├── dto
│   │       ├── entity
│   │       ├── repository
│   │       ├── scheduler
│   │       ├── service
│   │       │   ├── scanner
│   │       │   ├── hash
│   │       │   ├── metadata
│   │       │   ├── thumbnail
│   │       │   └── report
│   │       └── util
│   │
│   └── resources
│       ├── static
│       ├── templates
│       └── application.yml
```

---

# 🚀 Getting Started

## Prerequisites

- Java 21
- Maven 3.9+
- IntelliJ IDEA

---

## Clone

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

Open

```
http://localhost:8080
```

---

# 📈 Development Roadmap

## Version 1.0

- [x] Spring Boot setup
- [x] Basic UI
- [x] Scan endpoint
- [ ] Recursive scanner
- [ ] Metadata extraction
- [ ] Database persistence

---

## Version 1.1

- [ ] SHA-256 hashing
- [ ] Exact duplicate detection
- [ ] Progress tracking
- [ ] Statistics dashboard

---

## Version 1.2

- [ ] Thumbnail generation
- [ ] Interactive HTML report
- [ ] Search & filters

---

## Version 1.3

- [ ] Smart recommendation engine
- [ ] SQLite cache
- [ ] Resume scans

---

## Version 2.0

- [ ] Similar image detection
- [ ] Face grouping
- [ ] AI-assisted duplicate recommendations

---

# 📊 Future Enhancements

- Docker support
- Multi-threaded hashing
- Virtual Threads (Java 21)
- Scheduled scans
- Email reports
- Dark mode
- Drag & Drop support
- Windows executable
- Linux support
- macOS support

---

# 🤝 Contributing

Contributions are welcome.

1. Fork the repository
2. Create a feature branch
3. Commit your changes
4. Open a Pull Request

---

# 📜 License

This project is licensed under the MIT License.

---

# 👨‍💻 Author

**Ashwin Mishra**

Senior Java Developer | Spring Boot | Java 21 | System Design | Enterprise Application Development

---

⭐ If you find this project useful, please consider giving it a Star.
