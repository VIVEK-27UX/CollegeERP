package collegeapplication.admin;

import javax.swing.*;
import java.awt.*;
import collegeapplication.login.LoginPage;

public class AdminMain extends JFrame {
    private JPanel cardPanel;
    private CardLayout cardLayout;
    private AdminHome homePanel; // Store reference to refresh counts

    public AdminMain() {
        setTitle("Admin Dashboard - Graphic Era University");
        setExtendedState(MAXIMIZED_BOTH);
        setLayout(new BorderLayout());

        // 1. Sidebar Navigation
        JPanel sidebar = new JPanel(new GridLayout(10, 1, 10, 15));
        sidebar.setBackground(new Color(44, 62, 80));
        sidebar.setPreferredSize(new Dimension(260, 0));
        sidebar.setBorder(BorderFactory.createEmptyBorder(20, 10, 20, 10));

        JLabel logo = new JLabel("GEU ADMIN", SwingConstants.CENTER);
        logo.setForeground(Color.WHITE);
        logo.setFont(new Font("Tahoma", Font.BOLD, 22));
        sidebar.add(logo);

        // Sidebar Buttons
        JButton btnHome = createNavButton("Dashboard"); // THE TOTALS VIEW
        JButton btnStudents = createNavButton("Manage Students");
        JButton btnFaculties = createNavButton("Manage Faculties");
        JButton btnLogout = createNavButton("Logout System");

        sidebar.add(btnHome);
        sidebar.add(btnStudents);
        sidebar.add(btnFaculties);
        sidebar.add(btnLogout);
        add(sidebar, BorderLayout.WEST);

        // 2. Main Content Area (CardLayout)
        cardLayout = new CardLayout();
        cardPanel = new JPanel(cardLayout);

        // Initialize Panels
        homePanel = new AdminHome();
        cardPanel.add(homePanel, "Home");
        cardPanel.add(new StudentPanel(), "Students");
        cardPanel.add(new FacultyPanel(), "Faculties");

        add(cardPanel, BorderLayout.CENTER);

        // 3. Button Actions
        btnHome.addActionListener(e -> {
            homePanel.refreshCounts(); // Refresh numbers every time you click Home
            cardLayout.show(cardPanel, "Home");
        });

        btnStudents.addActionListener(e -> cardLayout.show(cardPanel, "Students"));
        btnFaculties.addActionListener(e -> cardLayout.show(cardPanel, "Faculties"));

        btnLogout.addActionListener(e -> {
            int confirm = JOptionPane.showConfirmDialog(this, "Logout?", "Confirm", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                new LoginPage();
                this.dispose();
            }
        });

        // SET DEFAULT VIEW TO HOME (TOTALS)
        cardLayout.show(cardPanel, "Home");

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
        return btn;
    }
}