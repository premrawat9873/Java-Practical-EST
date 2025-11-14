# JDBC Employee Project (Runtime Polymorphism)

## 📌 Features
- Fetch employees from MySQL database using JDBC  
- Uses **runtime polymorphism** (`Employee` & `SpecialEmployee`)
- GitHub‑ready Java Maven project  
- Includes SQL file for database creation  

---

## 🚀 How to Run

### 1. Import Database
Run this in MySQL:
```
SOURCE database.sql;
```

### 2. Update MySQL Credentials
Edit inside `Main.java`:
```java
String url = "jdbc:mysql://localhost:3306/employee_db";
String user = "root";
String pass = "password";
```

### 3. Compile & Run
```
mvn clean install
mvn exec:java -Dexec.mainClass="com.example.jdbc.Main"
```

---

## 📁 Project Structure
```
jdbc-project/
 ├── src/main/java/com/example/jdbc/
 │     ├── Employee.java
 │     ├── SpecialEmployee.java
 │     └── Main.java
 ├── database.sql
 ├── README.md
 └── pom.xml
```
