package OnlineExamSwing.ui;

import OnlineExamSwing.dao.ResultDao;
import OnlineExamSwing.model.Result;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class AdminResultsFrame extends JFrame {
    public AdminResultsFrame() {
        setTitle("Student Results Archive");
        setSize(500, 300);
        setLocationRelativeTo(null);

        String[] columns = {"Student ID", "Exam ID", "Score", "Total Marks"};
        DefaultTableModel model = new DefaultTableModel(columns, 0);
        
        // Pass null to fetch ALL results
        List<Result> results = new ResultDao().getResults(null);
        for (Result r : results) {
            model.addRow(new Object[]{r.getUsername(), r.getExamId(), r.getScore(), r.getTotalMarks()});
        }

        add(new JScrollPane(new JTable(model)), BorderLayout.CENTER);
    }
}