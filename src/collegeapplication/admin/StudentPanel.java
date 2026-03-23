package collegeapplication.admin;

import javax.swing.*;
import javax.swing.event.DocumentListener;
import javax.swing.event.DocumentEvent;
import java.awt.*;
import java.sql.*;
import collegeapplication.common.DataBaseConnection;
import net.proteanit.sql.DbUtils;

public class StudentPanel extends JPanel {
    private JTable table;
    private JTextField tfSearch;
    private JButton btnAdd, btnDelete, btnRefresh;

    public StudentPanel() {
        setLayout(new BorderLayout());
        setBackground(Color.WHITE);

        // 1. Header with Search
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBackground(new Color(128, 0, 0)); // GEU Maroon

        JLabel title = new JLabel("  STUDENT MANAGEMENT SYSTEM", SwingConstants.LEFT);
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Tahoma", Font.BOLD, 18));
        topPanel.add(title, BorderLayout.WEST);

        JPanel searchBox = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        searchBox.setOpaque(false);
        JLabel lblSearch = new JLabel("Search (Roll/Name): ");
        lblSearch.setForeground(Color.WHITE);
        tfSearch = new JTextField(15);

        // Search Listener
        tfSearch.getDocument().addDocumentListener(new DocumentListener() {
            public void insertUpdate(DocumentEvent e) { searchData(); }
            public void removeUpdate(DocumentEvent e) { searchData(); }
            public void changedUpdate(DocumentEvent e) { searchData(); }
        });

        searchBox.add(lblSearch);
        searchBox.add(tfSearch);
        topPanel.add(searchBox, BorderLayout.EAST);
        add(topPanel, BorderLayout.NORTH);

        // 2. Table
        table = new JTable();
        table.setRowHeight(30);
        add(new JScrollPane(table), BorderLayout.CENTER);

        // 3. Footer
        JPanel footer = new JPanel(new FlowLayout(FlowLayout.RIGHT, 15, 10));
        btnAdd = createBtn("Add Student", new Color(46, 204, 113));
        btnDelete = createBtn("Delete", new Color(231, 76, 60));
        btnRefresh = createBtn("Refresh", new Color(52, 152, 219));

        footer.add(btnAdd); footer.add(btnDelete); footer.add(btnRefresh);
        add(footer, BorderLayout.SOUTH);

        btnAdd.addActionListener(e -> new AddStudentDialog((Frame)SwingUtilities.getWindowAncestor(this)).setVisible(true));
        btnRefresh.addActionListener(e -> { tfSearch.setText(""); loadData(); });
        btnDelete.addActionListener(e -> deleteStudent());

        loadData();
    }

    private JButton createBtn(String text, Color bg) {
        JButton b = new JButton(text);
        b.setBackground(bg); b.setForeground(Color.WHITE);
        b.setOpaque(true); b.setBorderPainted(false);
        b.setFont(new Font("Tahoma", Font.BOLD, 12));
        return b;
    }

    public void loadData() {
        try {
            Connection con = DataBaseConnection.getConnection();
            ResultSet rs = con.createStatement().executeQuery("SELECT rollnumber, firstname, lastname, emailid FROM students");
            table.setModel(DbUtils.resultSetToTableModel(rs));
        } catch (Exception e) { e.printStackTrace(); }
    }

    private void searchData() {
        String data = tfSearch.getText().trim();
        try {
            Connection con = DataBaseConnection.getConnection();
            // Search by Roll OR Firstname OR Lastname
            String query = "SELECT rollnumber, firstname, lastname, emailid FROM students WHERE rollnumber LIKE ? OR firstname LIKE ? OR lastname LIKE ?";
            PreparedStatement pst = con.prepareStatement(query);
            pst.setString(1, "%" + data + "%");
            pst.setString(2, "%" + data + "%");
            pst.setString(3, "%" + data + "%");
            ResultSet rs = pst.executeQuery();
            table.setModel(DbUtils.resultSetToTableModel(rs));
        } catch (Exception e) { e.printStackTrace(); }
    }

    private void deleteStudent() {
        int row = table.getSelectedRow();
        if (row != -1) {
            String roll = table.getValueAt(row, 0).toString();
            try {
                Connection con = DataBaseConnection.getConnection();
                PreparedStatement pst = con.prepareStatement("DELETE FROM students WHERE rollnumber = ?");
                pst.setString(1, roll);
                pst.executeUpdate();
                loadData();
            } catch (Exception e) { e.printStackTrace(); }
        }
    }
}