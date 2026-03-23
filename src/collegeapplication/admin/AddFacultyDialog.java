package collegeapplication.admin;

import javax.swing.*;
import java.awt.*;
import java.sql.*;
import collegeapplication.common.DataBaseConnection;

public class AddFacultyDialog extends JDialog {
    private JTextField tfId, tfFirst, tfLast, tfEmail, tfDept;
    private JButton btnSave, btnCancel;

    public AddFacultyDialog(Frame owner) {
        super(owner, "Register New Faculty", true);
        setLayout(new GridLayout(6, 2, 10, 10));
        getContentPane().setBackground(Color.WHITE);
        ((JPanel)getContentPane()).setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        add(new JLabel("Faculty ID:"));
        tfId = new JTextField(); add(tfId);

        add(new JLabel("First Name:"));
        tfFirst = new JTextField(); add(tfFirst);

        add(new JLabel("Last Name:"));
        tfLast = new JTextField(); add(tfLast);

        add(new JLabel("Email ID:"));
        tfEmail = new JTextField(); add(tfEmail);

        add(new JLabel("Department:"));
        tfDept = new JTextField(); add(tfDept);

        // Buttons with Visibility Fix
        btnSave = new JButton("SAVE");
        btnSave.setBackground(new Color(46, 204, 113));
        btnSave.setForeground(Color.WHITE);
        btnSave.setOpaque(true);
        btnSave.setBorderPainted(false);
        btnSave.addActionListener(e -> saveFaculty());
        add(btnSave);

        btnCancel = new JButton("CANCEL");
        btnCancel.setBackground(new Color(231, 76, 60));
        btnCancel.setForeground(Color.WHITE);
        btnCancel.setOpaque(true);
        btnCancel.setBorderPainted(false);
        btnCancel.addActionListener(e -> dispose());
        add(btnCancel);

        setSize(400, 400);
        setLocationRelativeTo(owner);
    }

    private void saveFaculty() {
        try {
            Connection con = DataBaseConnection.getConnection();
            // Default password is set to the Faculty ID here
            String query = "INSERT INTO faculties (facultyid, firstname, lastname, emailid, department, password) VALUES (?, ?, ?, ?, ?, ?)";
            PreparedStatement pst = con.prepareStatement(query);

            String id = tfId.getText().trim();
            pst.setString(1, id);
            pst.setString(2, tfFirst.getText().trim());
            pst.setString(3, tfLast.getText().trim());
            pst.setString(4, tfEmail.getText().trim());
            pst.setString(5, tfDept.getText().trim());
            pst.setString(6, id); // Default Password = ID

            pst.executeUpdate();
            JOptionPane.showMessageDialog(this, "Faculty Registered Successfully!");
            dispose();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }
}