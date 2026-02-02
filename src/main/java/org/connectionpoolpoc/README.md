# JDBC Connection PoC (Without Connection Pool)

This project is a **proof-of-concept** for connecting to a MySQL database in Java using JDBC, and demonstrates executing queries **without a connection pool**. It also highlights the overhead of creating many connections in a multi-threaded environment.

---

## Table of Contents

- [Prerequisites](#prerequisites)
- [MySQL Setup](#mysql-setup)
- [Maven Project Setup](#maven-project-setup)
- [Project Structure](#project-structure)
- [Running the PoC](#running-the-poc)

---

## Prerequisites

- **Java 8+** (JDK installed)
- **Maven** (for dependency management)
- **MySQL server** installed locally

> Note: IntelliJ Community Edition does **not** include a database GUI. Use MySQL CLI or MySQL Workbench for database setup.

---

## MySQL Setup

### 1. Install MySQL

- **macOS (Homebrew)**:
```bash
brew install mysql
brew services start mysql
```
### 2. Log in to MySQL CLI
```
mysql -u root -p
```
Enter the password you set during installation.

### 3. Create the database
```CREATE DATABASE test;```

### 4. Create an application user
```
CREATE USER 'test'@'localhost' IDENTIFIED BY '<password>';
```
### 5. Grant privileges
```
GRANT ALL PRIVILEGES ON test.* TO 'test'@'localhost';
FLUSH PRIVILEGES;
```
### 6. Verify setup
```
SHOW DATABASES;
SHOW GRANTS FOR 'test'@'localhost';
```

## Maven Project Setup

1. Create a new Maven project in IntelliJ or your preferred IDE.
2. Add the MySQL dependency to pom.xml:

```xml
<dependencies>
    <dependency>
        <groupId>mysql</groupId>
        <artifactId>mysql-connector-java</artifactId>
        <version>8.0.33</version>
    </dependency>
</dependencies>

```
3. Verify Maven can download dependencies:
```
mvn clean compile
```

## Project Structure
src/main/java/org/example/
├── ConnectionProvider.java
├── WithoutConnectionPool.java
└── Main.java

## Running the PoC

```
mvn clean compile exec:java
```