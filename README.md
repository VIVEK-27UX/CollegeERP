# CollegeERP

A Java Swing desktop application for managing student records, attendance and results at Graphic Era University. It uses JDBC to store records in MySQL.

| Role | Workflow |
| --- | --- |
| Administrator | View student and faculty counts and manage records. |
| Faculty | Mark attendance by date and enter internal marks. |
| Student | View a profile, check results and identify subjects below 75% attendance. |

## Run locally

Use IntelliJ IDEA with a JDK and a local MySQL installation.

1. Clone the project and open the CollegeERP folder in IntelliJ.

   ```sh
   git clone https://github.com/VIVEK-27UX/CollegeERP.git
   cd CollegeERP
   ```

2. Review [database/setup.sql](database/setup.sql) and run it in MySQL Workbench on a fresh development instance.
3. Under **Project Structure → Modules → Dependencies**, add the [bundled libraries](lib) if needed. The project uses MySQL Connector/J and rs2xml.
4. Check the JDBC URL and configure your local credentials in [DataBaseConnection.java](src/collegeapplication/common/DataBaseConnection.java). Keep local credentials out of commits.
5. Run [LoginPage.java](src/collegeapplication/login/LoginPage.java) to open the sign-in window.

## Explore the code

Start with [faculty attendance entry](src/collegeapplication/faculty/MarkAttendanceDialog.java), then follow the student experience through the [attendance panel](src/collegeapplication/student/AttendancePanel.java) and [analysis panel](src/collegeapplication/student/AnalysisPanel.java).

## Planned features

- PDF report cards
- Attendance alerts by email
- Grade history across semesters
