package com.example.jdbc;

public class Employee {
    protected int id;
    protected String name;
    protected double salary;

    public Employee(int id, String name, double salary) {
        this.id=id;
        this.name=name;
        this.salary=salary;
    }

    public void display() {
        System.out.println("Employee: " + name + " | Salary: " + salary);
    }
}
