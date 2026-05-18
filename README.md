# Campus Lost & Found Manager

Campus Lost & Found Manager is a Java and MySQL-based console application developed to manage lost and found items within a campus environment.

## Features

- Add lost/found items
- View all items
- Search items
- Mark items as returned
- Delete resolved items

## Technologies Used

- Java
- MySQL
- JDBC

## Skills Demonstrated

- Object-Oriented Programming
- CRUD Operations
- JDBC Connectivity
- SQL Query Handling
- Exception Handling

## Database Setup

```sql
CREATE DATABASE lost_found_db;

USE lost_found_db;

CREATE TABLE items (
    id INT PRIMARY KEY AUTO_INCREMENT,
    item_name VARCHAR(100),
    category VARCHAR(50),
    description VARCHAR(255),
    status VARCHAR(20),
    contact VARCHAR(50)
);
```

## Configure Database Credentials

Update the credentials in:

```text
DBConnection.java
```

before running the project.

## Run Project

Compile:

```bash
javac -cp ".;mysql-connector-j-9.7.0.jar" *.java
```

Run:

```bash
java -cp ".;mysql-connector-j-9.7.0.jar" Main
```