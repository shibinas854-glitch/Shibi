# 🚗 Vehicle Maintenance Management System

A **Java 21 desktop application** developed using **Java Swing, MySQL, and JDBC** to streamline vehicle service center operations, including customer management, vehicle management, mechanic assignment, service tracking, and billing.

The project applies **Object-Oriented Programming (OOP), DAO architecture, MVC-like separation, JDBC connectivity, and Data Structures & Algorithms (DSA)**.

## ✨ Key Features

* 🔐 Admin and Customer login
* 👥 Customer management
* 🚘 Vehicle management
* 🔧 Mechanic management
* 🛠️ Vehicle service booking
* 📋 Service request tracking
* 👨‍🔧 Mechanic assignment
* 🧾 Billing management
* 🔎 Customer search using Linear Search
* 📊 Bill sorting using Merge Sort
* 🔄 Service request processing using Queue
* 🗄️ MySQL database integration using JDBC

## 🛠️ Technologies Used

* **Java 21**
* **Java Swing**
* **MySQL**
* **JDBC**
* **Maven**
* **OOP**
* **DAO Architecture**
* **Data Structures & Algorithms**

## 🏗️ Project Architecture

The application follows an **MVC-like structure** with a DAO layer for database operations.

```text
GUI
 │
 ▼
DAO Layer
 │
 ▼
JDBC
 │
 ▼
MySQL Database

DSA
 ├── Queue
 ├── Linear Search
 └── Merge Sort
```

## 📂 Project Structure

```text
VehicleMaintenanceManagementSystem/
│
├── src/
│   ├── model/
│   │   └── Model / Entity Classes
│   │
│   ├── dao/
│   │   └── JDBC / DAO Classes
│   │
│   ├── gui/
│   │   └── Swing User Interface
│   │
│   ├── dsa/
│   │   ├── ServiceQueue.java
│   │   ├── CustomerSearch.java
│   │   └── BillSorter.java
│   │
│   └── Main.java
│
├── database.sql
├── pom.xml
└── README.md
```

## 🧠 DSA Implementation

### Queue

The `ServiceQueue` component demonstrates **FIFO (First In, First Out)** processing of service requests.

### Linear Search

The `CustomerSearch` component demonstrates sequential searching of customer records.

### Merge Sort

The `BillSorter` component demonstrates sorting billing records using the Merge Sort algorithm.

## 🗄️ Database

The application uses **MySQL** for storing and managing:

* Customer information
* Vehicle information
* Mechanic information
* Service requests
* Billing information

**JDBC** is used for communication between the Java application and MySQL database.

## ⚙️ Requirements

* JDK 21
* MySQL Server
* MySQL Workbench
* IntelliJ IDEA
* Maven

## 🚀 Setup & Execution

### 1. Clone the Repository

```bash
git clone https://github.com/shibinas854-glitch/Shibi.git
```

### 2. Configure the Database

Run the provided:

```text
database.sql
```

script in MySQL Workbench.

### 3. Configure Database Connection

Update the MySQL credentials in:

```text
src/dao/DBConnection.java
```

### 4. Build the Project

```bash
mvn clean compile
```

### 5. Run the Application

Run:

```text
src/Main.java
```

## 🎯 Project Outcomes

The project provided practical experience in:

* Java desktop application development
* Object-Oriented Programming
* GUI development using Java Swing
* MySQL database management
* JDBC connectivity
* DAO-based architecture
* CRUD operations
* Data Structures and Algorithms
* Team-based software development

## 🔮 Future Enhancements

* Secure password hashing
* Service appointment scheduling
* Vehicle service history
* PDF bill generation
* Email/SMS notifications
* Advanced service analytics
* Improved dashboard and reporting
only for this academic/demo project. A production system should use salted password hashing.
- The connection settings are intentionally kept in one class (`DBConnection.java`) so they are easy to change.
- `ServiceQueue` demonstrates FIFO service-request handling.
- `CustomerSearch` demonstrates linear searching.
- `BillSorter` demonstrates merge sort and date sorting.
