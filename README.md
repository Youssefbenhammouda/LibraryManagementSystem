# Library Management System

[![build](https://github.com/Youssefbenhammouda/LibraryManagementSystem/actions/workflows/build.yml/badge.svg)](https://github.com/Youssefbenhammouda/LibraryManagementSystem/actions/workflows/build.yml)

## Overview

A Java Swing app to manage a small library of books, CDs and DVDs: search, sort, create, update, delete, rent and restock items. The data is stored in MySQL.

This is a refactoring of [Andrew T. Praskala's original project](https://github.com/aprask/LibraryManagementSystem). The goal was to improve maintainability and testability without changing what the app does.

## Architecture

Each layer only uses the layer directly below it.

```
Main (composition root, builds everything)
  |
ui       LoginMenu, LibraryMenu, MenuAction + actions, Dialogs
  |
service  LibraryService (one entry point to the three repositories)
  |
dao      ItemRepository, AbstractJdbcItemRepository, Jdbc{Book,Cd,Dvd}Repository
  |
model    Item, Book, CD, DVD, ItemType
```

## Requirements

- JDK 17
- Maven
- MySQL 8

## Setup

1. Create an empty MySQL database named `library`, then run `src/main/resources/schema.sql` on it. The script creates the tables `books`, `cds`, `dvds` and `rent`.
2. Give the app the connection settings, in one of two ways:
    - copy `src/main/resources/db.properties.example` to `src/main/resources/db.properties` and fill in your user and password (this file is git-ignored), or
    - set the environment variables `LIBMANSYS_DB_URL`, `LIBMANSYS_DB_USER` and `LIBMANSYS_DB_PASSWORD`. They take precedence over the file.

If no setting is found, the app stops at startup and tells you which one is missing.

## Build and test

```
mvn verify
```

## Run

```
mvn package
java -jar target/LibraryManagementSystem-1.0-SNAPSHOT.jar
```

The login window asks for a password (`root` for now, it is set in `Main`).

## Project structure

```
src/main/java/org/libmansys
  Main.java
  model/     items and ItemType
  dao/       repository interfaces and JDBC implementations
  service/   LibraryService
  ui/        windows, dialogs and menu actions
src/main/resources   schema.sql, db.properties.example
src/test/java        unit tests (fakes, stubs, mocks) and H2 integration tests
.github/workflows    GitHub Actions build
```

## Team

- Adam Ibourg El Idrissi
- Youssef Benhammouda

## License

MIT, see the [LICENSE.md](LICENSE.md) file. The original code is by Andrew T. Praskala.