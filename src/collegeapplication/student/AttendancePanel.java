package collegeapplication.student;

import javax.swing.*;
import java.awt.*;
import java.sql.*;
import collegeapplication.common.DataBaseConnection;
import net.proteanit.sql.DbUtils;

public class AttendancePanel extends JPanel {
    private long rollNo;
    private JTable table;
    private JProgressBar progressBar;
    private JLabel lblStatus;

    public AttendancePanel(long rollNo) {
        this.rollNo = rollNo;
        setLayout(new BorderLayout());
        setBackground(Color.WHITE);

        // --- Header Section with Progress Bar ---
        JPanel header = new JPanel(new GridLayout(2, 1, 10, 10));
        header.setBackground(new Color(245, 245, 245));
        header.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));

        JLabel title = new JLabel("ATTENDANCE TRACKER", SwingConstants.LEFT);
        title.setFont(new Font("Tahoma", Font.BOLD, 18));
        header.add(title);

        // Progress Bar Settings
        progressBar = new JProgressBar(0, 100);
        progressBar.setStringPainted(true); // Shows % inside the bar
        progressBar.setFont(new Font("Tahoma", Font.BOLD, 14));
        progressBar.setPreferredSize(new Dimension(0, 30));
        progressBar.setForeground(new Color(46, 204, 113)); // Default Green
        header.add(progressBar);

        add(header, BorderLayout.NORTH);

        // --- Table Section ---
        table = new JTable();
        table.setRowHeight(30);
        table.setSelectionBackground(new Color(52, 152, 219));
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Daily Log"));
        add(scrollPane, BorderLayout.CENTER);

        // --- Bottom Status ---
        lblStatus = new JLabel("Status: Checking criteria...", SwingConstants.CENTER);
        lblStatus.setFont(new Font("Tahoma", Font.ITALIC, 12));
        add(lblStatus, BorderLayout.SOUTH);

        loadAttendance();
    }

    private void loadAttendance() {
        try {
            Connection con = DataBaseConnection.getConnection();

            // 1. Fetch Log
            String query = "SELECT attendance_date as 'Date', status as 'Status' FROM attendance WHERE rollnumber = ? ORDER BY attendance_date DESC";
            PreparedStatement pst = con.prepareStatement(query);
            pst.setLong(1, rollNo);
            ResultSet rs = pst.executeQuery();
            table.setModel(DbUtils.resultSetToTableModel(rs));

            // 2. Calculate Visual Percentage
            updateVisuals(con);

        } catch (Exception e) { e.printStackTrace(); }
    }

    private void updateVisuals(Connection con) throws SQLException {
        String countQuery = "SELECT COUNT(*) as total, SUM(CASE WHEN status = 'Present' THEN 1 ELSE 0 END) as present FROM attendance WHERE rollnumber = ?";
        PreparedStatement pst = con.prepareStatement(countQuery);
        pst.setLong(1, rollNo);
        ResultSet rs = pst.executeQuery();

        if (rs.next()) {
            int total = rs.getInt("total");
            int present = rs.getInt("present");

            if (total > 0) {
                int percent = (present * 100) / total;
                progressBar.setValue(percent);
                progressBar.setString(percent + "% Attendance");

                // Color Logic
                if (percent < 75) {
                    progressBar.setForeground(new Color(231, 76, 60)); // Danger Red
                    lblStatus.setText("Warning: You are below the 75% GEU criteria!");
                    lblStatus.setForeground(Color.RED);
                } else {
                    progressBar.setForeground(new Color(46, 204, 113)); // Safe Green
                    lblStatus.setText("Great job! You are eligible for exams.");
                    lblStatus.setForeground(new Color(39, 174, 96));
                }
            } else {
                progressBar.setValue(0);
                progressBar.setString("No Attendance Marked Yet");
            }
        }
    }
}