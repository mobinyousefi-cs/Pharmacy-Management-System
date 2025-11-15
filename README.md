# Pharmacy Management System
A complete desktop-style **Pharmacy Management System** built using **Java (Swing + AWT + JDBC + MySQL)**. This project enables pharmacy operators to manage medicines, doctors, customers, and orders from a clean and professional interface.

Author: **Mobin Yousefi**  
GitHub: https://github.com/mobinyousefi-cs

---

## 📌 Project Overview
This system is a functional, CRUD‑based Java application designed for pharmacy operations. It includes:

- Medicine inventory management
- Doctor list and specialization records
- Customer management
- Order placement & order tracking
- Automatic stock updates
- Admin login

The whole system is implemented using:
- **Java 17**
- **Swing/AWT** for the GUI
- **JDBC** for database interaction
- **MySQL** as the database engine
- **Maven** for project structure and dependency management

---

## 📂 Project Structure
```
pharmacy-management-system/
│   pom.xml
│   README.md
│
├── src/main/java/com/mobinyousefi/pharmacy/
│   ├── App.java
│   ├── db/DatabaseConnection.java
│   ├── model/
│   │   ├── Medicine.java
│   │   ├── Doctor.java
│   │   ├── Customer.java
│   │   ├── Order.java
│   │   └── OrderStatus.java
│   ├── dao/
│   │   ├── BaseDao.java
│   │   ├── MedicineDao.java
│   │   ├── DoctorDao.java
│   │   ├── CustomerDao.java
│   │   └── OrderDao.java
│   └── ui/
│       ├── LoginFrame.java
│       ├── MainFrame.java
│       ├── MedicinePanel.java
│       ├── DoctorPanel.java
│       ├── CustomerPanel.java
│       └── OrderPanel.java
│
└── src/main/resources/schema.sql
```

---

## 🛠 Requirements
- **JDK 17 or higher**
- **Maven 3.8+**
- **MySQL Server 5.7+ / 8.0+**
- IntelliJ IDEA / Eclipse / VS Code (recommended)

---

## 🗄 Database Setup
1. Open MySQL Workbench or terminal
2. Run the SQL script located at:
```
src/main/resources/schema.sql
```
3. Adjust your MySQL username/password in:
```
src/main/java/com/mobinyousefi/pharmacy/db/DatabaseConnection.java
```
Example:
```java
private static final String USER = "root";
private static final String PASSWORD = "mypassword";
```

---

## ▶️ Running the Application
### Option 1: Run via Maven
```
mvn clean install
mvn exec:java -Dexec.mainClass="com.mobinyousefi.pharmacy.App"
```

### Option 2: Run via IDE
- Open the project folder in IntelliJ / Eclipse
- Run `App.java`

### Login Credentials
For demo mode:
```
Username: admin
Password: admin
```

---

## ✨ Features
### ✔ Medicine Management
- Add, update, delete medicines
- Price, manufacturer, stock control
- Auto-stock deduction when order is placed

### ✔ Doctor Registry
- Add/remove doctors
- Track specialization and contact information

### ✔ Customer Records
- Add/remove customers
- Patient-style record handling

### ✔ Order Management
- Place orders
- Automatic price calculation
- Track order lifecycle
- Mark orders as *Dispensed*

### ✔ UI/UX
- Clean Java Swing interface
- Tab-based dashboard
- Forms and validation included

---

## 🧪 Testing
JUnit (v5+) is included for DAO-level testing.  
To run:
```
mvn test
```

---

## 📦 Packaging into a JAR
```
mvn clean package
```
Output will appear in:
```
target/pharmacy-management-system-1.0.0-SNAPSHOT.jar
```
Run it:
```
java -jar target/pharmacy-management-system-1.0.0-SNAPSHOT.jar
```

---

## 📘 Future Improvements
- Authentication with database users
- Role-based access (admin, operator)
- Pagination for large tables
- Advanced search filters
- Export reports (PDF/Excel)
- REST API backend (Spring Boot)
- Web version with React or Angular

---

## 📝 License
This project is licensed under the **MIT License**.

---

## 💬 Contact
For collaboration or suggestions:
**Mobin Yousefi**  
GitHub: https://github.com/mobinyousefi-cs

---

Enjoy building and expanding your **Pharmacy Management System** 🚀

