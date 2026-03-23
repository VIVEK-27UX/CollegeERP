package collegeapplication.admin;

import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import java.awt.*;
import java.sql.*;
import collegeapplication.common.DataBaseConnection;
import net.proteanit.sql.DbUtils;

public class FacultyPanel extends JPanel {
    private JTable table;
    private JTextField tfSearch;
    private JButton btnAdd, btnDelete, btnRefresh;

    public FacultyPanel() {
        setLayout(new BorderLayout());
        setBackground(Color.WHITE);

        // 1. Top Panel: Title + Search Bar
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBackground(new Color(44, 62, 80));

        JLabel title = new JLabel("  FACULTY MANAGEMENT SYSTEM", SwingConstants.LEFT);
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Tahoma", Font.BOLD, 18));
        topPanel.add(title, BorderLayout.WEST);

        // Search Section
        JPanel searchBox = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        searchBox.setOpaque(false);
        JLabel lblSearch = new JLabel("Search by Dept: ");
        lblSearch.setForeground(Color.WHITE);
        tfSearch = new JTextField(15);

        // Real-time Search Listener
        tfSearch.getDocument().addDocumentListener(new DocumentListener() {
            public void insertUpdate(DocumentEvent e) { searchData(); }
            public void removeUpdate(DocumentEvent e) { searchData(); }
            public void changedUpdate(DocumentEvent e) { searchData(); }
        });

        searchBox.add(lblSearch);
        searchBox.add(tfSearch);
        topPanel.add(searchBox, BorderLayout.EAST);
        add(topPanel, BorderLayout.NORTH);

        // 2. Table Section
        table = new JTable();
        table.setRowHeight(30);
        add(new JScrollPane(table), BorderLayout.CENTER);

        // 3. Footer Buttons
        JPanel footer = new JPanel(new FlowLayout(FlowLayout.RIGHT, 15, 10));
        btnAdd = createBtn("Add Faculty", new Color(46, 204, 113));
        btnDelete = createBtn("Remove Faculty", new Color(231, 76, 60));
        btnRefresh = createBtn("Refresh All", new Color(52, 152, 219));

        footer.add(btnAdd); footer.add(btnDelete); footer.add(btnRefresh);
        add(footer, BorderLayout.SOUTH);

        // Actions
        btnAdd.addActionListener(e -> new AddFacultyDialog((Frame)SwingUtilities.getWindowAncestor(this)).setVisible(true));
        btnRefresh.addActionListener(e -> { tfSearch.setText(""); loadData(); });
        btnDelete.addActionListener(e -> deleteFaculty());

        loadData();
    }

    private JButton createBtn(String text, Color bg) {
        JButton b = new JButton(text);
        b.setBackground(bg); b.setForeground(Color.WHITE);
        b.setOpaque(true); b.setBorderPainted(false);
        b.setFocusPainted(false);
        b.setFont(new Font("Tahoma", Font.BOLD, 12));
        return b;
    }

    public void loadData() {
        try {
            Connection con = DataBaseConnection.getConnection();
            String query = "SELECT facultyid, firstname, lastname, emailid, department FROM faculties";
            ResultSet rs = con.createStatement().executeQuery(query);
            table.setModel(DbUtils.resultSetToTableModel(rs));
        } catch (Exception e) { e.printStackTrace(); }
    }

    private void searchData() {
        String dept = tfSearch.getText().trim();
        try {
            Connection con = DataBaseConnection.getConnection();
            // Using LIKE for partial matches (e.g., typing 'C' shows 'CSE')
            String query = "SELECT facultyid, firstname, lastname, emailid, department FROM faculties WHERE department LIKE ?";
            PreparedStatement pst = con.prepareStatement(query);
            pst.setString(1, "%" + dept + "%");
            ResultSet rs = pst.executeQuery();
            table.setModel(DbUtils.resultSetToTableModel(rs));
        } catch (Exception e) { e.printStackTrace(); }
    }

    private void deleteFaculty() {
        int row = table.getSelectedRow();
        if (row != -1) {
            String id = table.getValueAt(row, 0).toString();
            int confirm = JOptionPane.showConfirmDialog(this, "Delete Faculty ID: " + id + "?", "Confirm", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                try {
                    Connection con = DataBaseConnection.getConnection();
                    PreparedStatement pst = con.prepareStatement("DELETE FROM faculties WHERE facultyid = ?");
                    pst.setString(1, id);
                    pst.executeUpdate();
                    loadData();
                } catch (Exception e) { e.printStackTrace(); }
            }
        }
    }
}