package OnlineExamSwing.ui;

import OnlineExamSwing.dao.ExamDao;
import OnlineExamSwing.model.Exam;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ExamManagerFrame extends JFrame {
    private JTextField titleField;
    private JTextField durationField;
    private JButton saveButton;
    private JButton closeButton;

    public ExamManagerFrame() {
        setTitle("Manage Exams - Add New Exam");
        setSize(400, 250);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE); // Only closes this window, not the whole app
        setLocationRelativeTo(null);
        setLayout(new GridLayout(4, 1, 10, 10));

        // UI Components
        JPanel titlePanel = new JPanel();
        titlePanel.add(new JLabel("Exam Title:"));
        titleField = new JTextField(20);
        titlePanel.add(titleField);

        JPanel durationPanel = new JPanel();
        durationPanel.add(new JLabel("Duration (Minutes):"));
        durationField = new JTextField(10);
        durationPanel.add(durationField);

        JPanel buttonPanel = new JPanel();
        saveButton = new JButton("Save Exam");
        closeButton = new JButton("Close");
        buttonPanel.add(saveButton);
        buttonPanel.add(closeButton);

        // Add to Frame
        add(new JLabel("Create a New Exam", SwingConstants.CENTER));
        add(titlePanel);
        add(durationPanel);
        add(buttonPanel);

        // Save Button Action
        saveButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                saveExamToDatabase();
            }
        });

        // Close Button Action
        closeButton.addActionListener(e -> dispose());
    }

    private void saveExamToDatabase() {
        String title = titleField.getText();
        String durationStr = durationField.getText();

        if (title.isEmpty() || durationStr.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill all fields!");
            return;
        }

        try {
            int duration = Integer.parseInt(durationStr);
            
            // Create Exam object
            Exam newExam = new Exam(0, title, duration);
            
            // Send to DAO
            ExamDao dao = new ExamDao();
            boolean success = dao.addExam(newExam);

            if (success) {
                JOptionPane.showMessageDialog(this, "Exam Added Successfully!");
                titleField.setText("");
                durationField.setText("");
            } else {
                JOptionPane.showMessageDialog(this, "Failed to add exam.");
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Duration must be a valid number!");
        }
    }
}