# Library Management System

A simple CRUD project I designed to learn JDBC and Swing in Java 21

## Table of Contents

- [Introduction](#introduction)
- [Database setup](#database-setup)
- [Skills](#skills)
- [License](#license)

## Introduction

The primary purpose of this project is to, as mentioned in the aforementioned description, learn JDBC and Swing. This is by no means a completed project. Much work still needs to be done. However, due to recent developments I have decided to postpone development and focus on another project.

## Database setup

1. Create an empty MySQL database (for example `library`).
2. Run [src/main/resources/schema.sql](src/main/resources/schema.sql) against it. It creates the `books`, `cds`, `dvds` and `rent` tables.
3. Copy `src/main/resources/db.properties.example` to `db.properties` in the same folder and fill in the URL, user and password. The environment variables `LIBMANSYS_DB_URL`, `LIBMANSYS_DB_USER` and `LIBMANSYS_DB_PASSWORD` can be used instead and take precedence.

The tests do not need MySQL: they run the same `schema.sql` against an in-memory H2 database, so `mvn verify` works on a fresh checkout.

## Skills

These are the relevant skills I acquired vis-à-vis the work I contributed.

1. JDBC
2. Swing
3. SQL
4. MySQL
5. CRUD

## License

This project is licensed under the [MIT License] - see the [LICENSE.md](LICENSE.md) file for details
