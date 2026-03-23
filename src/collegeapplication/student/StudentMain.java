package collegeapplication.student;

import javax.swing.*;
import java.awt.*;
import collegeapplication.login.LoginPage;

public class StudentMain extends JFrame {
    private long rollNo;
    private JPanel cardPanel;
    private CardLayout cardLayout;

    public StudentMain(String rollNoStr) {
        try {
            this.rollNo = Long.parseLong(rollNoStr);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Critical Error: Invalid Roll Number Format!");
        }

        setTitle("Student Portal - Graphic Era University");
        setExtendedState(MAXIMIZED_BOTH);
        setLayout(new BorderLayout());

        // 1. Sidebar Navigation
        JPanel sidebar = new JPanel(new GridLayout(12, 1, 10, 10)); // Increased rows for more buttons
        sidebar.setBackground(new Color(44, 62, 80));
        sidebar.setPreferredSize(new Dimension(260, 0));
        sidebar.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JLabel logo = new JLabel("GEU STUDENT", SwingConstants.CENTER);
        logo.setForeground(Color.WHITE);
        logo.setFont(new Font("Tahoma", Font.BOLD, 20));
        logo.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));
        sidebar.add(logo);

        // --- NAVIGATION BUTTONS ---
        JButton btnProfile = createNavButton("My Profile");
        JButton btnResults = createNavButton("View Marks");
        JButton btnAtten = createNavButton("My Attendance");
        JButton btnAnalysis = createNavButton("Performance Analysis"); // NEW FEATURE
        JButton btnSecurity = createNavButton("Change Password");
        JButton btnLogout = createNavButton("Logout");

        sidebar.add(btnProfile);
        sidebar.add(btnResults);
        sidebar.add(btnAtten);
        sidebar.add(btnAnalysis); // Add to sidebar
        sidebar.add(new JSeparator()); // Visual separator
        sidebar.add(btnSecurity);
        sidebar.add(btnLogout);
        add(sidebar, BorderLayout.WEST);

        // 2. Main Content Area (CardLayout)
        cardLayout = new CardLayout();
        cardPanel = new JPanel(cardLayout);

        // Add the sub-panels (Ensure all these classes are created in your package)
        cardPanel.add(new StudentProfilePanel(rollNo), "Profile");
        cardPanel.add(new ResultPanel(rollNo), "Results");
        cardPanel.add(new AttendancePanel(rollNo), "Attendance");
        cardPanel.add(new AnalysisPanel(rollNo), "Analysis"); // Add to CardLayout
        cardPanel.add(new ChangePasswordPanel(rollNo), "Security");

        add(cardPanel, BorderLayout.CENTER);

        // 3. Navigation Actions
        btnProfile.addActionListener(e -> cardLayout.show(cardPanel, "Profile"));
        btnResults.addActionListener(e -> cardLayout.show(cardPanel, "Results"));
        btnAtten.addActionListener(e -> cardLayout.show(cardPanel, "Attendance"));
        btnAnalysis.addActionListener(e -> cardLayout.show(cardPanel, "Analysis")); // Switch to Analysis
        btnSecurity.addActionListener(e -> cardLayout.show(cardPanel, "Security"));

        btnLogout.addActionListener(e -> {
            if (JOptionPane.showConfirmDialog(this, "Are you sure you want to logout?", "Confirm", JOptionPane.YES_NO_OPTION) == 0) {
                new LoginPage();
                this.dispose();
            }
        });

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setVisible(true);
    }

    private JButton createNavButton(String text) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("Arial", Font.BOLD, 14));
        btn.setForeground(Color.WHITE);
        btn.setBackground(new Color(52, 73, 94));
        btn.setOpaque(true);
        btn.setBorderPainted(false);
        btn.setFocusPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));

        // Hover effect for a modern feel
        btn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btn.setBackground(new Color(41, 128, 185));
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                btn.setBackground(new Color(52, 73, 94));
            }
        });

        return btn;
    }
}