CREATE DATABASE IF NOT EXISTS employee_db;
USE employee_db;

CREATE TABLE employee (
    id INT PRIMARY KEY,
    name VARCHAR(50),
    salary DOUBLE,
    type VARCHAR(20)
);

INSERT INTO employee VALUES
(1, 'Rahul', 45000, 'normal'),
(2, 'Amit', 52000, 'special'),
(3, 'Sneha', 60000, 'normal'),
(4, 'Vikas', 75000, 'special');
