package collegeapplication.faculty;

import javax.swing.*;
import java.awt.*;
import java.sql.*;
import collegeapplication.common.DataBaseConnection;
import collegeapplication.login.LoginPage;

public class FacultyMain extends JFrame {
    private String facultyId;
    private JLabel nameLabel, emailLabel, deptLabel;

    public FacultyMain(String facultyId) {
        this.facultyId = facultyId;
        setTitle("Faculty Portal - Graphic Era University");
        setSize(800, 600);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        getContentPane().setBackground(new Color(245, 245, 245));

        // 1. Header Section
        JPanel header = new JPanel();
        header.setBackground(new Color(44, 62, 80));
        header.setPreferredSize(new Dimension(0, 70));
        JLabel title = new JLabel("FACULTY CONTROL PANEL");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Tahoma", Font.BOLD, 24));
        header.add(title);
        add(header, BorderLayout.NORTH);

        // 2. Center Content - Profile & Actions
        JPanel mainContent = new JPanel(new GridBagLayout());
        mainContent.setOpaque(false);

        // Info Card
        JPanel infoCard = new JPanel(new GridLayout(7, 1, 10, 15));
        infoCard.setBackground(Color.WHITE);
        infoCard.setPreferredSize(new Dimension(400, 450));
        infoCard.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createTitledBorder("My Profile & Quick Actions"),
                BorderFactory.createEmptyBorder(20, 30, 20, 30)
        ));

        nameLabel = new JLabel("Name: Loading...");
        emailLabel = new JLabel("Email: Loading...");
        deptLabel = new JLabel("Department: Loading...");

        infoCard.add(new JLabel("Faculty ID: " + facultyId));
        infoCard.add(nameLabel);
        infoCard.add(emailLabel);
        infoCard.add(deptLabel);

        // --- ACTION BUTTONS ---

        // 1. Attendance Button
        JButton btnAttendance = createStyledButton("Mark Daily Attendance", new Color(155, 89, 182)); // Purple
        btnAttendance.addActionListener(e -> new MarkAttendanceDialog(this).setVisible(true));
        infoCard.add(btnAttendance);

        // 2. Marks Button
        JButton btnEnterMarks = createStyledButton("Upload Student Marks", new Color(52, 152, 219)); // Blue
        btnEnterMarks.addActionListener(e -> new EnterMarksDialog(this).setVisible(true));
        infoCard.add(btnEnterMarks);

        // 3. Logout Button
        JButton btnLogout = createStyledButton("Logout", new Color(192, 57, 43)); // Red
        btnLogout.addActionListener(e -> {
            new LoginPage();
            this.dispose();
        });
        infoCard.add(btnLogout);

        mainContent.add(infoCard);
        add(mainContent, BorderLayout.CENTER);

        loadFacultyData();
        setVisible(true);
    }

    // Helper method for consistent button styling
    private JButton createStyledButton(String text, Color bg) {
        JButton btn = new JButton(text);
        btn.setBackground(bg);
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Tahoma", Font.BOLD, 13));
        btn.setOpaque(true);
        btn.setBorderPainted(false);
        btn.setFocusPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return btn;
    }

    private void loadFacultyData() {
        try {
            Connection con = DataBaseConnection.getConnection();
            String query = "SELECT firstname, lastname, emailid, department FROM faculties WHERE facultyid=?";
            PreparedStatement pst = con.prepareStatement(query);
            pst.setString(1, facultyId);
            ResultSet rs = pst.executeQuery();
            if (rs.next()) {
                nameLabel.setText("Name: " + rs.getString("firstname") + " " + rs.getString("lastname"));
                emailLabel.setText("Email: " + rs.getString("emailid"));
                deptLabel.setText("Department: " + rs.getString("department"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}