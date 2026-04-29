package OnlineExamSwing.ui;

import javax.swing.*;
import java.awt.*;

public class StudentDashboard extends JFrame {
    private JTextField examIdField;
    private JButton startExamBtn;
    private JButton viewResultsBtn;
    private JButton logoutBtn; // NEW: Logout button

    public StudentDashboard() {
        setTitle("Student Dashboard - Smart CBT");
        setSize(400, 300); // Increased height to fit the new row
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(5, 1, 10, 10)); // Changed to 5 rows

        // Row 1: Welcome Label
        JLabel welcomeLabel = new JLabel("Welcome Student! Enter Exam ID to begin.", SwingConstants.CENTER);
        welcomeLabel.setFont(new Font("Arial", Font.BOLD, 14));
        add(welcomeLabel);

        // Row 2: Exam ID Input Panel
        JPanel inputPanel = new JPanel();
        inputPanel.add(new JLabel("Exam ID:"));
        examIdField = new JTextField(10);
        inputPanel.add(examIdField);
        add(inputPanel);

        // Row 3: Start Exam Button Panel
        JPanel startBtnPanel = new JPanel();
        startExamBtn = new JButton("Start Exam");
        startBtnPanel.add(startExamBtn);
        add(startBtnPanel);

        // Row 4: View Results Button Panel
        JPanel resultsBtnPanel = new JPanel();
        viewResultsBtn = new JButton("View My Results");
        resultsBtnPanel.add(viewResultsBtn);
        add(resultsBtnPanel);

        // Row 5: Logout Button Panel (NEW)
        JPanel logoutBtnPanel = new JPanel();
        logoutBtn = new JButton("Logout");
        logoutBtnPanel.add(logoutBtn);
        add(logoutBtnPanel);

        // --- BUTTON ACTIONS ---

        // 1. Action to Start the Exam
        startExamBtn.addActionListener(e -> {
            String examIdStr = examIdField.getText();
            if (examIdStr.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter an Exam ID!");
                return;
            }
            
            try {
                int examId = Integer.parseInt(examIdStr);
                // Opens the Exam Engine
                new TakeExamFrame(examId).setVisible(true); 
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Error: Exam ID must be a number!");
            }
        });

        // 2. Action to View Results
        viewResultsBtn.addActionListener(e -> {
            new StudentResultsFrame("student1").setVisible(true); 
        });

        // 3. Action to Logout (NEW)
        logoutBtn.addActionListener(e -> {
            new LoginFrame().setVisible(true); // Re-open login window
            this.dispose(); // Close student dashboard
        });
    }
}