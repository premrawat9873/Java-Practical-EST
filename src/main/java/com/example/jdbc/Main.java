package com.example.jdbc;

import java.sql.*;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/employee_db";
        String user = "root";
        String pass = "password";

        List<Employee> list = new ArrayList<>();

        try {
            Connection con = DriverManager.getConnection(url, user, pass);
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT id, name, salary, type FROM employee");

            while (rs.next()) {
                int id = rs.getInt("id");
                String name = rs.getString("name");
                double sal = rs.getDouble("salary");
                String type = rs.getString("type");

                Employee emp = type.equalsIgnoreCase("special")
                        ? new SpecialEmployee(id, name, sal)
                        : new Employee(id, name, sal);

                list.add(emp);
            }

            con.close();
        } catch (Exception ex) {
            ex.printStackTrace();
        }

        for (Employee e : list) e.display();
    }
}
