package collegeapplication.student;

import javax.swing.*;
import java.awt.*;
import java.sql.*;
import collegeapplication.common.DataBaseConnection;
import net.proteanit.sql.DbUtils;

public class ResultPanel extends JPanel {
    private JTable table;
    private long rollNo;

    public ResultPanel(long rollNo) {
        this.rollNo = rollNo;
        setLayout(new BorderLayout());
        setBackground(Color.WHITE);

        // Header
        JPanel header = new JPanel();
        header.setBackground(new Color(39, 174, 96)); // Green Theme for Results
        JLabel title = new JLabel("MY ACADEMIC RESULTS");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Tahoma", Font.BOLD, 18));
        header.add(title);
        add(header, BorderLayout.NORTH);

        // Table to show marks
        table = new JTable();
        table.setRowHeight(30);
        JScrollPane scrollPane = new JScrollPane(table);
        add(scrollPane, BorderLayout.CENTER);

        loadMarks();
    }

    public void loadMarks() {
        try {
            Connection con = DataBaseConnection.getConnection();
            // We only select marks for THIS specific student
            String query = "SELECT subject_name, theory_marks, practical_marks, total_marks FROM marks WHERE rollnumber = ?";
            PreparedStatement pst = con.prepareStatement(query);
            pst.setLong(1, rollNo);
            ResultSet rs = pst.executeQuery();

            table.setModel(DbUtils.resultSetToTableModel(rs));

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}