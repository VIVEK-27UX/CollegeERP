package collegeapplication.admin;

import javax.swing.*;
import java.awt.*;
import java.sql.*;
import collegeapplication.common.DataBaseConnection;

public class AddStudentDialog extends JDialog {
    private JTextField tfRoll, tfFirst, tfLast, tfEmail, tfCourse, tfSem;
    private JButton btnSave, btnCancel;

    public AddStudentDialog(Frame owner) {
        super(owner, "Add New Student", true);
        setLayout(new GridLayout(7, 2, 10, 10));
        getContentPane().setBackground(Color.WHITE);
        ((JPanel)getContentPane()).setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Form Fields
        add(new JLabel("Roll Number (BigInt):"));
        tfRoll = new JTextField(); add(tfRoll);

        add(new JLabel("First Name:"));
        tfFirst = new JTextField(); add(tfFirst);

        add(new JLabel("Last Name:"));
        tfLast = new JTextField(); add(tfLast);

        add(new JLabel("Email ID:"));
        tfEmail = new JTextField(); add(tfEmail);

        add(new JLabel("Course Code (e.g. BTECH):"));
        tfCourse = new JTextField(); add(tfCourse);

        add(new JLabel("Semester/Year (INT):"));
        tfSem = new JTextField(); add(tfSem);

        // --- BUTTONS WITH VISIBILITY FIX ---
        btnSave = new JButton("SAVE");
        btnSave.setBackground(new Color(46, 204, 113));
        btnSave.setForeground(Color.WHITE);
        btnSave.setOpaque(true);
        btnSave.setBorderPainted(false);
        btnSave.addActionListener(e -> saveToDatabase());
        add(btnSave);

        btnCancel = new JButton("CANCEL");
        btnCancel.setBackground(new Color(231, 76, 60));
        btnCancel.setForeground(Color.WHITE);
        btnCancel.setOpaque(true);
        btnCancel.setBorderPainted(false);
        btnCancel.addActionListener(e -> dispose());
        add(btnCancel);

        setSize(400, 450);
        setLocationRelativeTo(owner);
    }

    private void saveToDatabase() {
        try {
            Connection con = DataBaseConnection.getConnection();
            // Matching your DESC students structure exactly
            String query = "INSERT INTO students (rollnumber, firstname, lastname, emailid, Courcecode, semoryear, password) VALUES (?, ?, ?, ?, ?, ?, ?)";

            PreparedStatement pst = con.prepareStatement(query);
            pst.setLong(1, Long.parseLong(tfRoll.getText().trim()));
            pst.setString(2, tfFirst.getText().trim());
            pst.setString(3, tfLast.getText().trim());
            pst.setString(4, tfEmail.getText().trim());
            pst.setString(5, tfCourse.getText().trim());
            pst.setInt(6, Integer.parseInt(tfSem.getText().trim()));
            String roll  = tfRoll.getText().trim();
            pst.setString(7, roll); // Default password for new students

            pst.executeUpdate();
            JOptionPane.showMessageDialog(this, "Student Added Successfully!");
            dispose();

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: Check Roll No (BigInt) and Semester (Int)");
            ex.printStackTrace();
        }
    }
}