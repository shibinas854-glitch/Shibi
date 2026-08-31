# Vehicle Service Management System

A Java 21 + Swing + MySQL + JDBC desktop application using OOP, DAO, MVC-like separation and DSA.

## Project structure

- `src/model` - entity/model classes
- `src/dao` - JDBC/DAO classes
- `src/gui` - Swing UI
- `src/dsa` - Queue, searching and merge-sort examples
- `src/Main.java` - application entry point
- `database.sql` - complete database schema + sample data
- `pom.xml` - Maven dependency for MySQL Connector/J

## Before running

1. Install JDK 21.
2. Install MySQL Server and MySQL Workbench (or another MySQL client).
3. Open `database.sql` and run the whole script in MySQL.
4. Open `src/dao/DBConnection.java`.
5. Change:
   `USER = "root";`
   `PASSWORD = "root";`
   to your actual MySQL credentials.
6. In IntelliJ IDEA, choose **File > Open** and select this project folder.
7. IntelliJ should detect `pom.xml` and download MySQL Connector/J automatically.
8. Make sure the project SDK is Java 21.
9. Run `Main.java`.

## Sample logins

Admin:
- Username: `admin`
- Password: `admin123`

Customer:
- Email: `arun@gmail.com`
- Password: `1234`

Other customer:
- Email: `meena@gmail.com`
- Password: `1234`

## Maven command line

From the project root:
`mvn clean compile`
then:
`mvn exec:java`

## MySQL Connector/J without Maven

If you do not want Maven, download MySQL Connector/J from the official MySQL website and add the JAR through:
File > Project Structure > Libraries > + > Java.
Then mark `src` as Sources Root.

## Notes

- Passwords are stored as plain text only for this academic/demo project. A production system should use salted password hashing.
- The connection settings are intentionally kept in one class (`DBConnection.java`) so they are easy to change.
- `ServiceQueue` demonstrates FIFO service-request handling.
- `CustomerSearch` demonstrates linear searching.
- `BillSorter` demonstrates merge sort and date sorting.
