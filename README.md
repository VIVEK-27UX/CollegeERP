# 🎓 College ERP System - Java & MySQL

A professional-grade University Management System designed for **Graphic Era University**. This desktop application handles the complete lifecycle of students and faculty, providing real-time analytics and academic tracking.

## 🚀 Key Modules
- **Admin Dashboard:** High-level overview with live student/faculty counts and record management.
- **Faculty Portal:** Date-based attendance marking and internal marks entry.
- **Student Portal:** Personal profile, result viewing, and a visual **Attendance Tracker** (JProgressBar).
- **Academic Analysis:** Automated performance calculation and "Shortage" alerts for attendance < 75%.

## 🛠️ Tech Stack
- **Language:** Java (Swing GUI)
- **Database:** MySQL 8.0/9.0
- **Libraries:** JDBC (MySQL Connector), rs2xml.jar
- **IDEs:** IntelliJ IDEA

## 📂 Project Structure
- `src/`: Source code organized by module (admin, faculty, student).
- `lib/`: Required `.jar` files for database connectivity and UI tables.
- `db/`: Contains `setup.sql` to recreate the database schema.

## ⚙️ Setup & Installation
1. **Clone the repo:** `git clone https://github.com/YOUR_USERNAME/CollegeERP.git`
2. **Database:** Import the `db/setup.sql` file into your MySQL Workbench.
3. **Libraries:** Add `mysql-connector` and `rs2xml` from the `/lib` folder to your Project Dependencies.
4. **Connection:** Update `DataBaseConnection.java` with your MySQL credentials.
5. **Run:** Launch `LoginPage.java` to start the application.

## 📊 Future Scope
- PDF Result Generation (Report Cards).
- Email notifications for attendance shortage.
- Multi-semester grade history tracking.