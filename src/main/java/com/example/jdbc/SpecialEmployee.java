package com.example.jdbc;

public class SpecialEmployee extends Employee {
    public SpecialEmployee(int id, String name, double salary) {
        super(id, name, salary);
    }

    @Override
    public void display() {
        System.out.println("Special Employee: " + name + " | Salary: " + salary);
    }
}
