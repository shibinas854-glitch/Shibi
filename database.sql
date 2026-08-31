CREATE DATABASE IF NOT EXISTS vehicle_service_db;
USE vehicle_service_db;

DROP TABLE IF EXISTS bills;
DROP TABLE IF EXISTS services;
DROP TABLE IF EXISTS mechanics;
DROP TABLE IF EXISTS vehicles;
DROP TABLE IF EXISTS customers;
DROP TABLE IF EXISTS admin;

CREATE TABLE admin (
    admin_id INT PRIMARY KEY AUTO_INCREMENT,
    username VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(100) NOT NULL
);

CREATE TABLE customers (
    customer_id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL,
    phone VARCHAR(20) NOT NULL,
    email VARCHAR(100) NOT NULL UNIQUE,
    password VARCHAR(100) NOT NULL
);

CREATE TABLE vehicles (
    vehicle_id INT PRIMARY KEY AUTO_INCREMENT,
    customer_id INT NOT NULL,
    vehicle_number VARCHAR(30) NOT NULL UNIQUE,
    brand VARCHAR(50) NOT NULL,
    model VARCHAR(50) NOT NULL,
    year INT NOT NULL,
    FOREIGN KEY (customer_id) REFERENCES customers(customer_id) ON DELETE CASCADE
);

CREATE TABLE mechanics (
    mechanic_id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL,
    phone VARCHAR(20) NOT NULL,
    specialization VARCHAR(100),
    availability VARCHAR(30) DEFAULT 'Available'
);

CREATE TABLE services (
    service_id INT PRIMARY KEY AUTO_INCREMENT,
    customer_id INT NOT NULL,
    vehicle_id INT NOT NULL,
    mechanic_id INT NULL,
    service_type VARCHAR(100) NOT NULL,
    status VARCHAR(30) DEFAULT 'Pending',
    service_date DATE NOT NULL,
    FOREIGN KEY (customer_id) REFERENCES customers(customer_id) ON DELETE CASCADE,
    FOREIGN KEY (vehicle_id) REFERENCES vehicles(vehicle_id) ON DELETE CASCADE,
    FOREIGN KEY (mechanic_id) REFERENCES mechanics(mechanic_id) ON DELETE SET NULL
);

CREATE TABLE bills (
    bill_id INT PRIMARY KEY AUTO_INCREMENT,
    service_id INT NOT NULL,
    customer_id INT NOT NULL,
    amount DECIMAL(10,2) NOT NULL,
    payment_status VARCHAR(30) DEFAULT 'Unpaid',
    bill_date DATE NOT NULL,
    FOREIGN KEY (service_id) REFERENCES services(service_id) ON DELETE CASCADE,
    FOREIGN KEY (customer_id) REFERENCES customers(customer_id) ON DELETE CASCADE
);

INSERT INTO admin(username,password) VALUES
('admin','admin123');

INSERT INTO customers(name,phone,email,password) VALUES
('Arun Kumar','9876543210','arun@gmail.com','1234'),
('Meena Joseph','9876501234','meena@gmail.com','1234'),
('Rahul Das','9123456780','rahul@gmail.com','1234');

INSERT INTO vehicles(customer_id,vehicle_number,brand,model,year) VALUES
(1,'TN-75-AB-1234','Honda','City',2022),
(1,'TN-75-CD-5678','Royal Enfield','Classic 350',2021),
(2,'KL-01-EF-2222','Hyundai','i20',2023),
(3,'TN-74-GH-7777','Toyota','Innova',2020);

INSERT INTO mechanics(name,phone,specialization,availability) VALUES
('Suresh Kumar','9000000001','Engine & General Service','Available'),
('Vijay Raj','9000000002','Electrical & AC','Available'),
('Anil Joseph','9000000003','Brake & Suspension','Available');

INSERT INTO services(customer_id,vehicle_id,mechanic_id,service_type,status,service_date) VALUES
(1,1,1,'General Service','In Progress',CURRENT_DATE),
(2,3,NULL,'Oil Change','Pending',CURRENT_DATE);

INSERT INTO bills(service_id,customer_id,amount,payment_status,bill_date) VALUES
(1,1,4500.00,'Unpaid',CURRENT_DATE);
