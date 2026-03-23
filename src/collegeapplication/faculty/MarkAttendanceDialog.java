package collegeapplication.faculty;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;
import java.time.LocalDate;
import collegeapplication.common.DataBaseConnection;

public class MarkAttendanceDialog extends JDialog {
    private JTable table;
    private DefaultTableModel model;
    private JButton btnSubmit;

    public MarkAttendanceDialog(Frame owner) {
        super(owner, "Mark Daily Attendance", true);
        setLayout(new BorderLayout());

        // Header with Current Date
        JPanel header = new JPanel();
        header.setBackground(new Color(52, 152, 219));
        JLabel lblDate = new JLabel("Attendance Date: " + LocalDate.now());
        lblDate.setForeground(Color.WHITE);
        lblDate.setFont(new Font("Tahoma", Font.BOLD, 14));
        header.add(lblDate);
        add(header, BorderLayout.NORTH);

        // Table with Checkbox (Boolean class makes it a checkbox)
        String[] columns = {"Roll Number", "Name", "Present"};
        model = new DefaultTableModel(columns, 0) {
            @Override
            public Class<?> getColumnClass(int columnIndex) {
                return columnIndex == 2 ? Boolean.class : String.class;
            }
        };
        table = new JTable(model);
        table.setRowHeight(30);
        add(new JScrollPane(table), BorderLayout.CENTER);

        // Footer
        btnSubmit = new JButton("SAVE ATTENDANCE");
        btnSubmit.setBackground(new Color(46, 204, 113));
        btnSubmit.setForeground(Color.WHITE);
        btnSubmit.setOpaque(true);
        btnSubmit.setBorderPainted(false);
        btnSubmit.addActionListener(e -> saveAttendance());
        add(btnSubmit, BorderLayout.SOUTH);

        loadStudents();
        setSize(500, 600);
        setLocationRelativeTo(owner);
    }

    private void loadStudents() {
        try {
            Connection con = DataBaseConnection.getConnection();
            ResultSet rs = con.createStatement().executeQuery("SELECT rollnumber, firstname FROM students");
            while (rs.next()) {
                model.addRow(new Object[]{rs.getLong("rollnumber"), rs.getString("firstname"), false});
            }
        } catch (Exception e) { e.printStackTrace(); }
    }

    private void saveAttendance() {
        try {
            Connection con = DataBaseConnection.getConnection();
            String query = "INSERT INTO attendance (rollnumber, attendance_date, status) VALUES (?, ?, ?)";
            PreparedStatement pst = con.prepareStatement(query);

            Date today = Date.valueOf(LocalDate.now());

            for (int i = 0; i < model.getRowCount(); i++) {
                long roll = (long) model.getValueAt(i, 0);
                boolean isPresent = (boolean) model.getValueAt(i, 2);
                String status = isPresent ? "Present" : "Absent";

                pst.setLong(1, roll);
                pst.setDate(2, today);
                pst.setString(3, status);
                pst.addBatch(); // Batch processing is faster for many students
            }

            pst.executeBatch();
            JOptionPane.showMessageDialog(this, "Attendance Saved for Today!");
            dispose();
        } catch (Exception e) { e.printStackTrace(); }
    }
}