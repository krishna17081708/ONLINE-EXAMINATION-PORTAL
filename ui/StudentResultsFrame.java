package OnlineExamSwing.ui;

import OnlineExamSwing.dao.ResultDao;
import OnlineExamSwing.model.Result;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class StudentResultsFrame extends JFrame {
    
    // We pass the username into the window when we open it
    public StudentResultsFrame(String username) {
        setTitle("My Exam Results - " + username);
        setSize(500, 300);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // A nice header at the top
        JLabel headerLabel = new JLabel("Performance Report for: " + username, SwingConstants.CENTER);
        headerLabel.setFont(new Font("Arial", Font.BOLD, 16));
        headerLabel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        add(headerLabel, BorderLayout.NORTH);

        // Table setup (We don't need the Student ID column here since it's just them)
        String[] columns = {"Exam ID", "Your Score", "Total Marks Possible"};
        DefaultTableModel model = new DefaultTableModel(columns, 0);
        
        // Fetch ONLY the results for this specific student from the DAO
        List<Result> results = new ResultDao().getResults(username);
        
        // If they haven't taken any exams yet, let them know!
        if (results.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No results found. Go take an exam first!");
        } else {
            // Loop through their results and add them to the table
            for (Result r : results) {
                model.addRow(new Object[]{r.getExamId(), r.getScore(), r.getTotalMarks()});
            }
        }

        // Create the visual table and add it to a scroll pane
        JTable table = new JTable(model);
        table.setEnabled(false); // Prevents the student from editing the text inside the table
        
        add(new JScrollPane(table), BorderLayout.CENTER);
    }
}