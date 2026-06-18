# Student Management System (Core Java + JDBC + MySQL)

A console-based CRUD application built with MVC architecture and the DAO
design pattern, backed by a MySQL database.

## Project Structure

```
StudentManagementSystem/
├── sql/
│   └── schema.sql              -- database + table creation script
└── src/
    ├── model/
    │   └── Student.java        -- POJO: id, name, email, course, marks
    ├── dao/
    │   ├── StudentDAO.java     -- DAO interface
    │   └── StudentDAOImpl.java -- JDBC implementation (PreparedStatement/ResultSet)
    ├── controller/
    │   └── StudentController.java -- validation + orchestration
    ├── view/
    │   └── StudentView.java    -- console menu, input/output
    ├── util/
    │   ├── DBConnection.java   -- creates JDBC connections
    │   └── ValidationException.java
    └── Main.java                -- entry point
```

## Features

1. Add Student
2. View All Students
3. Search Student by ID
4. Update Student (name, email, course, marks)
5. Delete Student by ID
6. **Bonus:** Sort Students by Marks (descending)
7. **Bonus:** Display Topper Student
8. Exit

Validation rules enforced in the Controller layer:
- Email must contain `@`
- Marks must be between 0 and 100
- Student ID must be unique (checked before insert/update)

All SQL exceptions and "student not found" cases are caught and shown
as friendly messages instead of crashing the app.

## Prerequisites

- JDK 11 or later (`javac -version` to check)
- A running MySQL server (5.7+ / 8.x)
- MySQL Connector/J (JDBC driver) — download the jar from
  https://dev.mysql.com/downloads/connector/j/ (or via Maven Central:
  `mysql:mysql-connector-j`). Place the jar somewhere on disk, e.g. `lib/mysql-connector-j-8.4.0.jar`.

## 1. Set up the database

```bash
mysql -u root -p < sql/schema.sql
```

This drops/creates the `studentdb` database and the `students` table.

## 2. Configure the connection

Open `src/util/DBConnection.java` and update these three constants if needed:

```java
private static final String DB_URL = "jdbc:mysql://localhost:3306/studentdb?useSSL=false&serverTimezone=UTC";
private static final String DB_USER = "root";
private static final String DB_PASSWORD = "root";
```

## 3. Compile

From the project root:

```bash
mkdir out
javac -d out $(find src -name "*.java")
```

(On Windows PowerShell: `javac -d out (Get-ChildItem -Recurse src\*.java)`)

## 4. Run

Include the MySQL connector jar on the classpath when running:

```bash
java -cp "out:lib/mysql-connector-j-8.4.0.jar" Main      # Linux/macOS
java -cp "out;lib/mysql-connector-j-8.4.0.jar" Main       # Windows
```

You should see:

```
===== STUDENT MANAGEMENT SYSTEM =====
1. Add Student
2. View Students
3. Search Student
4. Update Student
5. Delete Student
6. Sort Students by Marks
7. Display Topper
8. Exit
Enter Choice:
```

## Notes

- The code was compiled successfully against OpenJDK 21 during development;
  it only requires `java.sql.*` from the standard library plus the MySQL
  driver jar at runtime (loaded via `Class.forName("com.mysql.cj.jdbc.Driver")`).
- If you're using an IDE (Eclipse/IntelliJ), just import the `src` folder as
  a source root and add the connector jar to the project's build path/libraries.
