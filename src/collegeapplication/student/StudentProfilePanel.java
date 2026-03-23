package collegeapplication.student;

import javax.swing.*;
import java.awt.*;
import java.sql.*;
import collegeapplication.common.DataBaseConnection;

public class StudentProfilePanel extends JPanel {
    private long rollNo;
    private JLabel nameLabel, emailLabel, rollLabel, courseLabel;

    public StudentProfilePanel(long rollNo) {
        this.rollNo = rollNo;
        setLayout(new GridBagLayout()); // Centers the profile card
        setBackground(Color.WHITE);

        // Profile Card
        JPanel card = new JPanel(new GridLayout(5, 1, 10, 20));
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createTitledBorder("My Profile Details"),
                BorderFactory.createEmptyBorder(20, 30, 20, 30)
        ));

        rollLabel = new JLabel("Roll Number: " + rollNo);
        nameLabel = new JLabel("Name: Loading...");
        emailLabel = new JLabel("Email: Loading...");
        courseLabel = new JLabel("Course: Loading...");

        // Font styling
        Font labelFont = new Font("Tahoma", Font.BOLD, 14);
        rollLabel.setFont(labelFont);
        nameLabel.setFont(labelFont);
        emailLabel.setFont(labelFont);
        courseLabel.setFont(labelFont);

        card.add(rollLabel);
        card.add(nameLabel);
        card.add(emailLabel);
        card.add(courseLabel);

        add(card);
        loadData();
    }

    private void loadData() {
        try {
            Connection con = DataBaseConnection.getConnection();
            // Matching your DESC students structure
            String query = "SELECT firstname, lastname, emailid, Courcecode FROM students WHERE rollnumber = ?";
            PreparedStatement pst = con.prepareStatement(query);
            pst.setLong(1, rollNo);
            ResultSet rs = pst.executeQuery();

            if (rs.next()) {
                nameLabel.setText("Name: " + rs.getString("firstname") + " " + rs.getString("lastname"));
                emailLabel.setText("Email: " + rs.getString("emailid"));
                courseLabel.setText("Course: " + rs.getString("Courcecode"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}