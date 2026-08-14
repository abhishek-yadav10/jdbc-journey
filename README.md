# JDBC Journey 🚀

This repository contains my **daily learning and practice with JDBC (Java Database Connectivity)**.

I am building this repository step-by-step while learning how Java applications communicate with databases using JDBC.

## 🛠️ Technologies Used

* Java
* JDBC
* MySQL
* Eclipse IDE
* SQL
* Git & GitHub

## 📚 What I'm Learning

* JDBC fundamentals
* JDBC architecture
* Database connectivity
* `Connection`
* `Statement`
* SQL queries with Java
* `executeUpdate()`
* Inserting records into database
* Executing SQL statements from Java
* Exception handling in JDBC
* CRUD operations
* `PreparedStatement`
* `ResultSet`
* Fetching data from database

## 📂 Project Structure

```text
JDBC/
│
├── src/
│   └── ...
│
├── JRE System Library
├── Referenced Libraries
└── README.md
```

## 💻 Example

One of the operations I practiced is inserting data into a MySQL database using Java:

```java
Statement statement = connection.createStatement();

String sql = "insert into course(courseID, courseTitle, credits) values\r\n"
        + "('C7','History','20');";

int result = statement.executeUpdate(sql);

if (result == 1) {
    System.out.println("Record inserted successfully");
}
```

## 📈 Learning Progress

| Day   | Topic                      | Status |
| ----- | -------------------------- | ------ |
| Day 1 | JDBC Introduction & Setup  | ✅      |
| Day 2 | Database Connection        | ✅      |
| Day 3 | Statement & SQL Queries    | ✅      |
| Day 4 | `executeUpdate()` & INSERT | ✅      |
| Day 5 | PreparedStatement          | 🔄     |
| Day 6 | ResultSet & SELECT         | 🔄     |
| Day 7 | UPDATE & DELETE            | 🔄     |
| Day 8 | CRUD Operations            | 🔄     |

> I will continue updating this repository as I learn and practice new JDBC concepts.

## 🎯 Goal

My goal is to build a strong understanding of **Java database connectivity** and eventually use JDBC concepts in backend applications and larger Java projects.

## 👨‍💻 About This Repository

This is a **learning repository**, so the code will evolve as I learn new concepts and improve my implementation.

**Learning → Practicing → Building → Improving 🚀**
