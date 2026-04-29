package OnlineExamSwing.ui;

import OnlineExamSwing.dao.DatabaseConnection;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;

public class ViewExamsFrame extends JFrame {
    public ViewExamsFrame() {
        setTitle("All Exams Summary");
        setSize(500, 300);
        setLocationRelativeTo(null);

        String[] columns = {"Exam ID", "Title", "Duration", "Total Questions"};
        DefaultTableModel model = new DefaultTableModel(columns, 0);
        JTable table = new JTable(model);

        // Fetch Exam data joining with Question counts
        String query = "SELECT e.id, e.title, e.duration_minutes, COUNT(q.id) as q_count " +
                       "FROM exams e LEFT JOIN questions q ON e.id = q.exam_id GROUP BY e.id";
        
        try (Connection conn = DatabaseConnection.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(query)) {
            while (rs.next()) {
                model.addRow(new Object[]{rs.getInt("id"), rs.getString("title"), 
                             rs.getInt("duration_minutes"), rs.getInt("q_count")});
            }
        } catch (SQLException e) { e.printStackTrace(); }

        add(new JScrollPane(table), BorderLayout.CENTER);
    }
}
