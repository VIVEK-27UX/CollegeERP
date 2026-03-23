package collegeapplication.student;

import javax.swing.*;
import java.awt.*;
import java.sql.*;
import collegeapplication.common.DataBaseConnection;

public class AnalysisPanel extends JPanel {
    private long rollNo;
    private JLabel lblMarksAvg, lblAttendancePer, lblStatus;

    public AnalysisPanel(long rollNo) {
        this.rollNo = rollNo;
        setLayout(new GridBagLayout());
        setBackground(new Color(240, 242, 245));

        JPanel mainCard = new JPanel(new GridLayout(4, 1, 10, 20));
        mainCard.setBackground(Color.WHITE);
        mainCard.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createTitledBorder("Academic Performance Analysis"),
                BorderFactory.createEmptyBorder(30, 40, 30, 40)
        ));

        lblMarksAvg = new JLabel("Average Marks: Loading...");
        lblAttendancePer = new JLabel("Attendance: Loading...");
        lblStatus = new JLabel("Overall Status: Checking...");

        Font labelFont = new Font("Tahoma", Font.BOLD, 16);
        lblMarksAvg.setFont(labelFont);
        lblAttendancePer.setFont(labelFont);
        lblStatus.setFont(new Font("Tahoma", Font.BOLD, 18));

        mainCard.add(lblMarksAvg);
        mainCard.add(lblAttendancePer);
        mainCard.add(new JSeparator());
        mainCard.add(lblStatus);

        add(mainCard);
        performAnalysis();
    }

    private void performAnalysis() {
        try {
            Connection con = DataBaseConnection.getConnection();

            // 1. Calculate Average Marks
            double avgMarks = 0;
            PreparedStatement pstMarks = con.prepareStatement("SELECT AVG(total_marks) FROM marks WHERE rollnumber = ?");
            pstMarks.setLong(1, rollNo);
            ResultSet rsMarks = pstMarks.executeQuery();
            if (rsMarks.next()) avgMarks = rsMarks.getDouble(1);

            // 2. Calculate Attendance Percentage
            double attPercent = 0;
            PreparedStatement pstAtt = con.prepareStatement(
                    "SELECT (SUM(CASE WHEN status='Present' THEN 1 ELSE 0 END) * 100.0 / COUNT(*)) FROM attendance WHERE rollnumber = ?"
            );
            pstAtt.setLong(1, rollNo);
            ResultSet rsAtt = pstAtt.executeQuery();
            if (rsAtt.next()) attPercent = rsAtt.getDouble(1);

            // 3. UI Update
            lblMarksAvg.setText(String.format("Average Academic Score: %.2f / 100", avgMarks));
            lblAttendancePer.setText(String.format("Overall Attendance: %.2f%%", attPercent));

            // 4. Logic for Status
            if (attPercent < 75) {
                lblStatus.setText("Status: ATTENDANCE SHORTAGE");
                lblStatus.setForeground(Color.RED);
            } else if (avgMarks >= 80) {
                lblStatus.setText("Status: EXCELLENT PERFORMANCE");
                lblStatus.setForeground(new Color(39, 174, 96)); // Green
            } else if (avgMarks >= 50) {
                lblStatus.setText("Status: GOOD / AVERAGE");
                lblStatus.setForeground(new Color(243, 156, 18)); // Orange
            } else {
                lblStatus.setText("Status: ACADEMIC RISK");
                lblStatus.setForeground(Color.RED);
            }

        } catch (Exception e) {
            e.printStackTrace();
            lblStatus.setText("Status: Data Unavailable");
        }
    }
}