package collegeapplication.faculty;

import javax.swing.*;
import java.awt.*;
import java.sql.*;
import collegeapplication.common.DataBaseConnection;

public class EnterMarksDialog extends JDialog {
    private JTextField tfRoll, tfSubject, tfTheory, tfPractical;
    private JButton btnSave, btnCancel;

    public EnterMarksDialog(Frame owner) {
        super(owner, "Upload Student Marks", true);
        setLayout(new GridLayout(6, 2, 15, 15));
        getContentPane().setBackground(Color.WHITE);
        ((JPanel)getContentPane()).setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Form Fields
        add(new JLabel("Student Roll No:"));
        tfRoll = new JTextField(); add(tfRoll);

        add(new JLabel("Subject Name:"));
        tfSubject = new JTextField(); add(tfSubject);

        add(new JLabel("Theory Marks:"));
        tfTheory = new JTextField(); add(tfTheory);

        add(new JLabel("Practical Marks:"));
        tfPractical = new JTextField(); add(tfPractical);

        // Submit Button
        btnSave = new JButton("SUBMIT");
        btnSave.setBackground(new Color(46, 204, 113)); // Green
        btnSave.setForeground(Color.WHITE);
        btnSave.setFont(new Font("Tahoma", Font.BOLD, 12));
        btnSave.setOpaque(true);
        btnSave.setBorderPainted(false);
        btnSave.setFocusPainted(false);
        add(btnSave);

        // Cancel Button
        btnCancel = new JButton("CANCEL");
        btnCancel.setBackground(new Color(231, 76, 60)); // Red
        btnCancel.setForeground(Color.WHITE);
        btnCancel.setFont(new Font("Tahoma", Font.BOLD, 12));
        btnCancel.setOpaque(true);
        btnCancel.setBorderPainted(false);
        btnCancel.setFocusPainted(false);
        add(btnCancel);

        // Button Actions
        btnSave.addActionListener(e -> saveMarks());
        btnCancel.addActionListener(e -> dispose());

        setSize(400, 450);
        setLocationRelativeTo(owner);
    }

    private void saveMarks() {
        // Validation check
        if (tfRoll.getText().isEmpty() || tfSubject.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Roll No and Subject are required!");
            return;
        }

        try {
            // Data conversion for bigint and int
            long roll = Long.parseLong(tfRoll.getText().trim());
            String subject = tfSubject.getText().trim();
            int theory = Integer.parseInt(tfTheory.getText().trim());
            int practical = Integer.parseInt(tfPractical.getText().trim());
            int total = theory + practical;

            Connection con = DataBaseConnection.getConnection();
            // Explicitly naming columns to avoid errors
            String query = "INSERT INTO marks (rollnumber, subject_name, theory_marks, practical_marks, total_marks) VALUES (?, ?, ?, ?, ?)";

            PreparedStatement pst = con.prepareStatement(query);
            pst.setLong(1, roll);      // Matches bigint in MySQL
            pst.setString(2, subject);
            pst.setInt(3, theory);
            pst.setInt(4, practical);
            pst.setInt(5, total);

            int result = pst.executeUpdate();
            if (result > 0) {
                JOptionPane.showMessageDialog(this, "Marks for " + roll + " uploaded successfully!");
                dispose();
            }

        } catch (NumberFormatException nfe) {
            JOptionPane.showMessageDialog(this, "Error: Roll No and Marks must be numeric!");
        } catch (SQLException se) {
            JOptionPane.showMessageDialog(this, "Database Error: " + se.getMessage());
            se.printStackTrace();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "An unexpected error occurred.");
            ex.printStackTrace();
        }
    }
}