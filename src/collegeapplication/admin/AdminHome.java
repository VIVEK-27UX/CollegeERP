package collegeapplication.admin;

import javax.swing.*;
import java.awt.*;
import java.sql.*;
import collegeapplication.common.DataBaseConnection;

public class AdminHome extends JPanel {
    private JLabel lblStudentCount, lblFacultyCount;

    public AdminHome() {
        setLayout(new GridBagLayout());
        setBackground(new Color(245, 245, 245));

        JPanel container = new JPanel(new GridLayout(1, 2, 40, 0));
        container.setOpaque(false);

        lblStudentCount = createCountCard("TOTAL STUDENTS", new Color(52, 152, 219));
        lblFacultyCount = createCountCard("TOTAL FACULTIES", new Color(155, 89, 182));

        container.add(lblStudentCount);
        container.add(lblFacultyCount);
        add(container);

        refreshCounts();
    }

    private JLabel createCountCard(String title, Color color) {
        JLabel label = new JLabel("<html><center>" + title + "<br><font size='20'>0</font></center></html>", SwingConstants.CENTER);
        label.setPreferredSize(new Dimension(250, 150));
        label.setOpaque(true);
        label.setBackground(color);
        label.setForeground(Color.WHITE);
        label.setFont(new Font("Tahoma", Font.BOLD, 16));
        return label;
    }

    public void refreshCounts() {
        try {
            Connection con = DataBaseConnection.getConnection();

            ResultSet rs1 = con.createStatement().executeQuery("SELECT COUNT(*) FROM students");
            if (rs1.next()) lblStudentCount.setText("<html><center>TOTAL STUDENTS<br><font size='20'>" + rs1.getInt(1) + "</font></center></html>");

            ResultSet rs2 = con.createStatement().executeQuery("SELECT COUNT(*) FROM faculties");
            if (rs2.next()) lblFacultyCount.setText("<html><center>TOTAL FACULTIES<br><font size='20'>" + rs2.getInt(1) + "</font></center></html>");

        } catch (Exception e) { e.printStackTrace(); }
    }
}