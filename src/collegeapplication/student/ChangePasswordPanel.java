package collegeapplication.student;

import javax.swing.*;
import java.awt.*;
import java.sql.*;
import collegeapplication.common.DataBaseConnection;

public class ChangePasswordPanel extends JPanel {
    private long rollNo;
    private JPasswordField pfOld, pfNew, pfConfirm;
    private JButton btnUpdate;

    public ChangePasswordPanel(long rollNo) {
        this.rollNo = rollNo;
        setLayout(new GridBagLayout());
        setBackground(Color.WHITE);

        JPanel form = new JPanel(new GridLayout(4, 2, 10, 20));
        form.setBackground(Color.WHITE);
        form.setBorder(BorderFactory.createTitledBorder("Security Settings"));

        form.add(new JLabel("Current Password:"));
        pfOld = new JPasswordField(); form.add(pfOld);

        form.add(new JLabel("New Password:"));
        pfNew = new JPasswordField(); form.add(pfNew);

        form.add(new JLabel("Confirm New Password:"));
        pfConfirm = new JPasswordField(); form.add(pfConfirm);

        btnUpdate = new JButton("UPDATE PASSWORD");
        btnUpdate.setBackground(new Color(52, 152, 219));
        btnUpdate.setForeground(Color.WHITE);
        btnUpdate.setOpaque(true);
        btnUpdate.setBorderPainted(false);
        btnUpdate.addActionListener(e -> updatePassword());

        add(form);
        add(btnUpdate);
    }

    private void updatePassword() {
        String oldPass = new String(pfOld.getPassword());
        String newPass = new String(pfNew.getPassword());
        String confirmPass = new String(pfConfirm.getPassword());

        if (!newPass.equals(confirmPass)) {
            JOptionPane.showMessageDialog(this, "New passwords do not match!");
            return;
        }

        try {
            Connection con = DataBaseConnection.getConnection();
            // 1. Check if old password is correct
            PreparedStatement checkPst = con.prepareStatement("SELECT password FROM students WHERE rollnumber = ?");
            checkPst.setLong(1, rollNo);
            ResultSet rs = checkPst.executeQuery();

            if (rs.next() && rs.getString("password").equals(oldPass)) {
                // 2. Update to new password
                PreparedStatement updatePst = con.prepareStatement("UPDATE students SET password = ? WHERE rollnumber = ?");
                updatePst.setString(1, newPass);
                updatePst.setLong(2, rollNo);
                updatePst.executeUpdate();
                JOptionPane.showMessageDialog(this, "Password updated successfully!");
                pfOld.setText(""); pfNew.setText(""); pfConfirm.setText("");
            } else {
                JOptionPane.showMessageDialog(this, "Incorrect current password!");
            }
        } catch (Exception ex) { ex.printStackTrace(); }
    }
}