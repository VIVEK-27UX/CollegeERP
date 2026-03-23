CREATE DATABASE IF NOT EXISTS college;
USE college;

-- 1. Students Table
CREATE TABLE IF NOT EXISTS students (
                                        rollnumber BIGINT PRIMARY KEY,
                                        firstname VARCHAR(50),
    lastname VARCHAR(50),
    emailid VARCHAR(100),
    Courcecode VARCHAR(20),
    semoryear INT,
    password VARCHAR(50)
    );

-- 2. Faculties Table
CREATE TABLE IF NOT EXISTS faculties (
                                         facultyid VARCHAR(20) PRIMARY KEY,
    firstname VARCHAR(50),
    lastname VARCHAR(50),
    emailid VARCHAR(100),
    department VARCHAR(50),
    password VARCHAR(50)
    );

-- 3. Attendance Table
CREATE TABLE IF NOT EXISTS attendance (
                                          attendance_id INT AUTO_INCREMENT PRIMARY KEY,
                                          rollnumber BIGINT,
                                          attendance_date DATE,
                                          status VARCHAR(10),
    FOREIGN KEY (rollnumber) REFERENCES students(rollnumber) ON DELETE CASCADE
    );

-- 4. Marks Table
CREATE TABLE IF NOT EXISTS marks (
                                     marks_id INT AUTO_INCREMENT PRIMARY KEY,
                                     rollnumber BIGINT,
                                     theory_marks INT,
                                     practical_marks INT,
                                     total_marks INT,
                                     FOREIGN KEY (rollnumber) REFERENCES students(rollnumber) ON DELETE CASCADE
    );