package collegeapplication.login;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import collegeapplication.common.DataBaseConnection;
import collegeapplication.admin.AdminMain;
import collegeapplication.student.StudentMain;
import collegeapplication.faculty.FacultyMain;

public class LoginPage extends JFrame implements ActionListener {
    private JTextField userText;
    private JPasswordField passText;
    private JComboBox<String> userType;
    private JButton loginButton, exitButton;

    public LoginPage() {
        setTitle("GEU ERP - Portal Login");
        getContentPane().setBackground(Color.WHITE);
        setLayout(null);

        JLabel titleLabel = new JLabel("COLLEGE ERP SYSTEM", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Tahoma", Font.BOLD, 22));
        titleLabel.setForeground(new Color(128, 0, 0));
        titleLabel.setBounds(50, 20, 300, 40);
        add(titleLabel);

        JLabel roleLabel = new JLabel("Login As:");
        roleLabel.setBounds(50, 80, 100, 30);
        add(roleLabel);

        userType = new JComboBox<>(new String[]{"Admin", "Faculty", "Student"});
        userType.setBounds(150, 80, 150, 30);
        add(userType);

        JLabel userLabel = new JLabel("User ID / Roll No:");
        userLabel.setBounds(50, 130, 120, 30);
        add(userLabel);

        userText = new JTextField();
        userText.setBounds(150, 130, 180, 30);
        add(userText);

        JLabel passLabel = new JLabel("Password:");
        passLabel.setBounds(50, 180, 100, 30);
        add(passLabel);

        passText = new JPasswordField();
        passText.setBounds(150, 180, 180, 30);
        add(passText);

        // --- VISIBILITY FIX FOR BUTTONS ---
        loginButton = new JButton("LOGIN");
        loginButton.setBounds(80, 260, 100, 35);
        loginButton.setBackground(new Color(46, 204, 113));
        loginButton.setForeground(Color.WHITE);
        loginButton.setFont(new Font("Tahoma", Font.BOLD, 12));
        loginButton.setOpaque(true);
        loginButton.setBorderPainted(false);
        loginButton.setFocusPainted(false);
        loginButton.addActionListener(this);
        add(loginButton);

        exitButton = new JButton("EXIT");
        exitButton.setBounds(210, 260, 100, 35);
        exitButton.setBackground(new Color(231, 76, 60));
        exitButton.setForeground(Color.WHITE);
        exitButton.setFont(new Font("Tahoma", Font.BOLD, 12));
        exitButton.setOpaque(true);
        exitButton.setBorderPainted(false);
        exitButton.setFocusPainted(false);
        exitButton.addActionListener(e -> System.exit(0));
        add(exitButton);

        setSize(400, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String id = userText.getText();
        String pass = new String(passText.getPassword());
        String role = (String) userType.getSelectedItem();

        try {
            Connection con = DataBaseConnection.getConnection();
            String query = "";
            if (role.equals("Admin")) query = "SELECT * FROM admin WHERE emailid=? AND password=?";
            else if (role.equals("Student")) query = "SELECT * FROM students WHERE rollnumber=? AND password=?";
            else query = "SELECT * FROM faculties WHERE facultyid=? AND password=?";

            PreparedStatement pst = con.prepareStatement(query);
            pst.setString(1, id);
            pst.setString(2, pass);
            ResultSet rs = pst.executeQuery();

            if (rs.next()) {
                if (role.equals("Admin")) new AdminMain();
                else if (role.equals("Student")) new StudentMain(id);
                else new FacultyMain(id);
                this.dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Invalid Credentials");
            }
        } catch (Exception ex) { ex.printStackTrace(); }
    }

    public static void main(String[] args) {
        try { UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName()); } catch (Exception ignored) {}
        new LoginPage();
    }
}