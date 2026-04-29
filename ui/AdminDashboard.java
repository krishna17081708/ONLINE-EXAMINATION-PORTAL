package OnlineExamSwing.ui;

import OnlineExamSwing.dao.ExamDao;
import javax.swing.*;
import java.awt.*;

public class AdminDashboard extends JFrame {
    private JButton manageExamsBtn, deleteExamBtn, manageQuestionsBtn, viewExamsBtn, viewResultsBtn, logoutBtn;

    public AdminDashboard() {
        setTitle("Admin Dashboard - Smart CBT");
        setSize(450, 400); // Made taller to fit the new button
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        
        // 7 rows now!
        setLayout(new GridLayout(7, 1, 10, 10));

        JLabel welcomeLabel = new JLabel("Welcome Admin", SwingConstants.CENTER);
        welcomeLabel.setFont(new Font("Arial", Font.BOLD, 18));
        add(welcomeLabel);

        // Initialize Buttons
        manageExamsBtn = new JButton("1. Create New Exam");
        deleteExamBtn = new JButton("2. Delete an Exam"); // NEW BUTTON
        manageQuestionsBtn = new JButton("3. Manage Questions (Create/Update/Delete)");
        viewExamsBtn = new JButton("4. View All Exams Summary");
        viewResultsBtn = new JButton("5. View Student Results");
        logoutBtn = new JButton("Logout");

        // Add Buttons to Frame
        add(manageExamsBtn);
        add(deleteExamBtn);
        add(manageQuestionsBtn);
        add(viewExamsBtn);
        add(viewResultsBtn);
        add(logoutBtn);

        // --- BUTTON ACTIONS ---

        manageExamsBtn.addActionListener(e -> new ExamManagerFrame().setVisible(true));
        
        // NEW: Delete Exam Action
        deleteExamBtn.addActionListener(e -> {
            String idStr = JOptionPane.showInputDialog(this, "Enter the Exam ID you want to completely delete:");
            if (idStr != null && !idStr.trim().isEmpty()) {
                try {
                    int examId = Integer.parseInt(idStr);
                    int confirm = JOptionPane.showConfirmDialog(this, "Are you sure? This will also delete all questions linked to Exam ID " + examId, "Confirm Delete", JOptionPane.YES_NO_OPTION);
                    
                    if (confirm == JOptionPane.YES_OPTION) {
                        if (new ExamDao().deleteExam(examId)) {
                            JOptionPane.showMessageDialog(this, "Exam and all associated questions deleted successfully!");
                        } else {
                            JOptionPane.showMessageDialog(this, "Delete failed. Exam ID not found.");
                        }
                    }
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(this, "Error: Exam ID must be a number!");
                }
            }
        });

        manageQuestionsBtn.addActionListener(e -> new QuestionManagerFrame().setVisible(true));
        viewExamsBtn.addActionListener(e -> new ViewExamsFrame().setVisible(true));
        viewResultsBtn.addActionListener(e -> new AdminResultsFrame().setVisible(true));
        
        logoutBtn.addActionListener(e -> {
            new LoginFrame().setVisible(true); 
            this.dispose(); 
        });
    }
}